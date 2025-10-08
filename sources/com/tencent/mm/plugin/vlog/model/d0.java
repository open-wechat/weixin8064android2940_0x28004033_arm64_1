package com.tencent.mm.plugin.vlog.model;

import android.app.Activity;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.Display;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPCodecUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f165505d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Activity activity) {
        super(0);
        this.f165505d = activity;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        boolean zIsHDRsupport;
        boolean zIsHDRsupport2;
        boolean zIsHDRsupport3;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        try {
            Display.HdrCapabilities hdrCapabilities = this.f165505d.getWindowManager().getDefaultDisplay().getHdrCapabilities();
            int[] supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            kotlin.jvm.internal.o.d(supportedHdrTypes);
            for (int i16 : supportedHdrTypes) {
                jSONArray.put(i16);
            }
            jSONObject.put("HDRTypes", jSONArray);
            jSONObject.put("MaxLuminance", Float.valueOf(hdrCapabilities.getDesiredMaxLuminance()));
            jSONObject.put("MinLuminance", Float.valueOf(hdrCapabilities.getDesiredMinLuminance()));
            jSONObject.put("AvgLuminance", Float.valueOf(hdrCapabilities.getDesiredMaxAverageLuminance()));
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            if (codecInfos != null) {
                zIsHDRsupport = false;
                zIsHDRsupport2 = false;
                zIsHDRsupport3 = false;
                for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                    try {
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType("video/hevc");
                        if (capabilitiesForType != null && (codecProfileLevelArr = capabilitiesForType.profileLevels) != null) {
                            int length = codecProfileLevelArr.length;
                            int i17 = 0;
                            while (i17 < length) {
                                MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i17];
                                try {
                                    MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2 = codecProfileLevelArr;
                                    zIsHDRsupport |= TPCodecUtils.isHDRsupport(2, codecProfileLevel.profile, codecProfileLevel.level);
                                    zIsHDRsupport2 |= TPCodecUtils.isHDRsupport(0, codecProfileLevel.profile, codecProfileLevel.level);
                                    zIsHDRsupport3 |= TPCodecUtils.isHDRsupport(1, codecProfileLevel.profile, codecProfileLevel.level);
                                    i17++;
                                    codecProfileLevelArr = codecProfileLevelArr2;
                                } catch (Exception e16) {
                                    e = e16;
                                    int i18 = uk.b.f373543a;
                                    m2.n("MicroMsg.HDRUtil", e, "", new Object[0]);
                                }
                            }
                        }
                    } catch (Exception e17) {
                        e = e17;
                    }
                }
            } else {
                zIsHDRsupport = false;
                zIsHDRsupport2 = false;
                zIsHDRsupport3 = false;
            }
            jSONObject.put("isSupportDolbyHDR", zIsHDRsupport);
            jSONObject.put("isSupportHDR10", zIsHDRsupport2);
            jSONObject.put("isSupportHDR10Plus", zIsHDRsupport3);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            e0.f165515b = wk5.i0.r(string, ",", ";", false);
        } catch (Exception e18) {
            int i19 = uk.b.f373543a;
            m2.n("MicroMsg.HDRUtil", e18, "", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
