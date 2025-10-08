package com.tencent.live2.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.mm.plugin.appbrand.jsapi.contact.n0;

/* loaded from: classes14.dex */
public class V2TXLiveUtils {
    private static final String TAG = "V2TXLiveUtils";
    public static final String TRTC_ADDRESS1 = new String(Base64.decode("cm9vbTovL2Nsb3VkLnRlbmNlbnQuY29tL3J0Yw==", 0));
    public static final String TRTC_ADDRESS2 = new String(Base64.decode("cm9vbTovL3J0Yy50ZW5jZW50LmNvbQ==", 0));

    /* renamed from: com.tencent.live2.impl.V2TXLiveUtils$1 */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f28721a;

        static {
            int[] iArr = new int[V2TXLiveDef.V2TXLiveVideoResolution.values().length];
            f28721a = iArr;
            try {
                iArr[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution160x160.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution270x270.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution480x480.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution320x240.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution480x360.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution640x480.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution320x180.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution480x270.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution640x360.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution960x540.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution1280x720.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f28721a[V2TXLiveDef.V2TXLiveVideoResolution.V2TXLiveVideoResolution1920x1080.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static class a {

        /* renamed from: a */
        public int f28722a;

        /* renamed from: b */
        public int f28723b;

        public a(int i16, int i17) {
            this.f28722a = i16;
            this.f28723b = i17;
        }
    }

    public static a getBitrateByResolution(V2TXLiveDef.V2TXLiveVideoResolution v2TXLiveVideoResolution) {
        int i16 = 900;
        int i17 = 600;
        switch (AnonymousClass1.f28721a[v2TXLiveVideoResolution.ordinal()]) {
            case 1:
                i17 = 100;
                i16 = 150;
                break;
            case 2:
                i17 = 200;
                i16 = 300;
                break;
            case 3:
                i16 = 525;
                i17 = 350;
                break;
            case 4:
                i16 = 375;
                i17 = 250;
                break;
            case 5:
                i16 = 600;
                i17 = 400;
                break;
            case 6:
                break;
            case 7:
                i16 = 400;
                i17 = 250;
                break;
            case 8:
                i16 = n0.CTRL_INDEX;
                i17 = 350;
                break;
            case 9:
                i17 = 500;
                break;
            case 10:
            default:
                i17 = 800;
                i16 = 1500;
                break;
            case 11:
                i17 = 1000;
                i16 = 1800;
                break;
            case 12:
                i17 = 2500;
                i16 = 3000;
                break;
        }
        return new a(i17, i16);
    }

    public static V2TXLiveDef.V2TXLiveMode parseLiveMode(String str) {
        if (str.startsWith("trtc://") || str.startsWith(TRTC_ADDRESS1) || str.startsWith(TRTC_ADDRESS2)) {
            TXCLog.i(TAG, "parseLiveMode: rtc.");
            return V2TXLiveDef.V2TXLiveMode.TXLiveMode_RTC;
        }
        TXCLog.i(TAG, "parseLiveMode: rtmp.");
        return V2TXLiveDef.V2TXLiveMode.TXLiveMode_RTMP;
    }

    public static String removeURLSensitiveInfo(String str) {
        int iIndexOf;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            String[] strArr = {"roomsig", "privatemapkey", "usersig"};
            for (int i16 = 0; i16 < 3; i16++) {
                if (str.contains(strArr[i16]) && (iIndexOf = str.indexOf(strArr[i16])) != -1) {
                    int iIndexOf2 = str.indexOf("&", iIndexOf);
                    str = iIndexOf2 == -1 ? str.substring(0, iIndexOf) : str.substring(0, iIndexOf) + str.substring(iIndexOf2);
                }
            }
        } catch (Exception e16) {
            TXCLog.e(TAG, "remove url sensitive info failed.", e16);
        }
        return str;
    }
}
