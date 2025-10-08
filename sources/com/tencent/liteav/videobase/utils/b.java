package com.tencent.liteav.videobase.utils;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f28323a;

    /* renamed from: b, reason: collision with root package name */
    public int f28324b;

    /* renamed from: c, reason: collision with root package name */
    public String f28325c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f28326d;

    /* renamed from: e, reason: collision with root package name */
    private a f28327e;

    /* renamed from: f, reason: collision with root package name */
    private MediaFormat f28328f;

    /* renamed from: g, reason: collision with root package name */
    private JSONArray f28329g;

    /* renamed from: com.tencent.liteav.videobase.utils.b$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28330a;

        static {
            int[] iArr = new int[a.values().length];
            f28330a = iArr;
            try {
                iArr[a.kQcom.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28330a[a.kHisi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28330a[a.kExynos.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28330a[a.kAmlogic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum a {
        kUnKnown,
        kQcom,
        kHisi,
        kExynos,
        kAmlogic
    }

    public b() {
        a aVar = a.kUnKnown;
        this.f28327e = aVar;
        a aVarB = b();
        if (aVarB == aVar) {
            String lowerCase = LiteavSystemInfo.getHardware().toLowerCase();
            if (lowerCase.contains("qcom")) {
                aVar = a.kQcom;
            } else if (lowerCase.contains("kirin")) {
                aVar = a.kHisi;
            } else if (lowerCase.contains("exynos")) {
                aVar = a.kExynos;
            }
            aVarB = aVar;
        }
        this.f28327e = aVarB;
        LiteavLog.i("HardwareDecoderMediaFormatBuilder", "hardware name:" + LiteavSystemInfo.getHardware().toLowerCase() + " chip brand:" + this.f28327e);
    }

    private static a b() {
        int i16;
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21) {
            return a.kUnKnown;
        }
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            int length = codecInfos.length;
            while (i16 < length) {
                String lowerCase = codecInfos[i16].getName().toLowerCase();
                if (lowerCase.contains("hisi")) {
                    return a.kHisi;
                }
                if (lowerCase.contains("amlogic")) {
                    return a.kAmlogic;
                }
                i16 = (lowerCase.contains("qcom") || lowerCase.contains("qti")) ? 0 : i16 + 1;
                return a.kQcom;
            }
        } catch (Throwable th6) {
            LiteavLog.e("HardwareDecoderMediaFormatBuilder", "get mediacode info error:" + th6.getMessage());
        }
        return a.kUnKnown;
    }

    public final MediaFormat a() throws JSONException {
        MediaFormat mediaFormatCreateVideoFormat = this.f28328f;
        if (mediaFormatCreateVideoFormat == null) {
            mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.f28325c, this.f28323a, this.f28324b);
        }
        if (this.f28326d) {
            int systemOSVersionInt = LiteavSystemInfo.getSystemOSVersionInt();
            if (systemOSVersionInt >= 30 && this.f28327e != a.kHisi) {
                mediaFormatCreateVideoFormat.setInteger("low-latency", 1);
            }
            if (systemOSVersionInt > 23 || !LiteavSystemInfo.getManufacturer().toLowerCase().contains("xiaomi")) {
                mediaFormatCreateVideoFormat.setInteger("vdec-lowlatency", 1);
            }
            if (systemOSVersionInt >= 26) {
                int i16 = AnonymousClass1.f28330a[this.f28327e.ordinal()];
                if (i16 == 1) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-dec-picture-order.enable", 1);
                } else if (i16 == 2) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
                    mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
                } else if (i16 == 3) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.rtc-ext-dec-low-latency.enable", 1);
                } else if (i16 == 4) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.low-latency.enable", 1);
                }
            }
        }
        JSONArray jSONArray = this.f28329g;
        if (jSONArray != null) {
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i17);
                    mediaFormatCreateVideoFormat.setInteger(jSONObject.optString("key"), jSONObject.optInt("value"));
                } catch (JSONException e16) {
                    LiteavLog.e("HardwareDecoderMediaFormatBuilder", "set MediaCodec device related params failed.", e16);
                }
            }
        }
        return mediaFormatCreateVideoFormat;
    }
}
