package ss3;

import android.media.MediaCodecInfo;
import android.util.Range;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.c0;
import pw3.d0;

/* loaded from: classes13.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f358796a = new p();

    /* renamed from: b, reason: collision with root package name */
    public static final List f358797b;

    static {
        Double dValueOf = Double.valueOf(2880.0d);
        Double dValueOf2 = Double.valueOf(1080.0d);
        f358797b = c0.i(new oh5.l(dValueOf, dValueOf2), new oh5.l(Double.valueOf(2160.0d), dValueOf2), new oh5.l(Double.valueOf(1920.0d), dValueOf2), new oh5.l(Double.valueOf(1920.0d), Double.valueOf(720.0d)), new oh5.l(Double.valueOf(1440.0d), Double.valueOf(720.0d)), new oh5.l(Double.valueOf(1280.0d), Double.valueOf(720.0d)), new oh5.l(Double.valueOf(1440.0d), Double.valueOf(2160.0d)), new oh5.l(Double.valueOf(1440.0d), Double.valueOf(1620.0d)), new oh5.l(Double.valueOf(1440.0d), Double.valueOf(1440.0d)), new oh5.l(Double.valueOf(960.0d), Double.valueOf(1440.0d)), new oh5.l(Double.valueOf(960.0d), dValueOf2), new oh5.l(Double.valueOf(960.0d), Double.valueOf(960.0d)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(p pVar, String str) {
        String name;
        String str2;
        Iterator it;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        MediaCodecInfo.CodecCapabilities capabilitiesForType2;
        SnsMethodCalculate.markStartTimeMs("access$reportVideoCap", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("reportVideoCap", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
        SnsMethodCalculate.markStartTimeMs("decoderCodecInfo$default", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
        List listB = pVar.b(str, true);
        SnsMethodCalculate.markEndTimeMs("decoderCodecInfo$default", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
        MediaCodecInfo.VideoCapabilities videoCapabilities = null;
        if (!(!((ArrayList) listB).isEmpty())) {
            listB = null;
        }
        MediaCodecInfo mediaCodecInfo = listB != null ? (MediaCodecInfo) listB.get(0) : null;
        MediaCodecInfo.VideoCapabilities videoCapabilities2 = (mediaCodecInfo == null || (capabilitiesForType2 = mediaCodecInfo.getCapabilitiesForType(str)) == null) ? null : capabilitiesForType2.getVideoCapabilities();
        if (videoCapabilities2 == null) {
            List listB2 = pVar.b(str, false);
            if (!(!((ArrayList) listB2).isEmpty())) {
                listB2 = null;
            }
            mediaCodecInfo = listB2 != null ? (MediaCodecInfo) listB2.get(0) : null;
            if (mediaCodecInfo != null && (capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str)) != null) {
                videoCapabilities = capabilitiesForType.getVideoCapabilities();
            }
            videoCapabilities2 = videoCapabilities;
        }
        if (videoCapabilities2 == null) {
            d0.a("report_video_capability_in_landing_page", str, 3, 0, "error in get codec!");
        } else {
            StringBuilder sb6 = new StringBuilder();
            if (mediaCodecInfo == null || (name = mediaCodecInfo.getName()) == null) {
                name = "null";
            }
            sb6.append(name.concat("|"));
            StringBuilder sb7 = new StringBuilder();
            p pVar2 = f358796a;
            Range<Integer> supportedWidths = videoCapabilities2.getSupportedWidths();
            kotlin.jvm.internal.o.f(supportedWidths, "getSupportedWidths(...)");
            sb7.append(pVar2.d(supportedWidths));
            sb7.append('|');
            sb6.append(sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            Range<Integer> supportedHeights = videoCapabilities2.getSupportedHeights();
            kotlin.jvm.internal.o.f(supportedHeights, "getSupportedHeights(...)");
            sb8.append(pVar2.d(supportedHeights));
            sb8.append('|');
            sb6.append(sb8.toString());
            StringBuilder sb9 = new StringBuilder();
            Range<Integer> supportedFrameRates = videoCapabilities2.getSupportedFrameRates();
            kotlin.jvm.internal.o.f(supportedFrameRates, "getSupportedFrameRates(...)");
            sb9.append(pVar2.d(supportedFrameRates));
            sb9.append('|');
            sb6.append(sb9.toString());
            StringBuilder sb10 = new StringBuilder();
            Range<Integer> bitrateRange = videoCapabilities2.getBitrateRange();
            kotlin.jvm.internal.o.f(bitrateRange, "getBitrateRange(...)");
            sb10.append(pVar2.d(bitrateRange));
            sb10.append('|');
            sb6.append(sb10.toString());
            String str3 = "";
            d0.a("report_video_capability_in_landing_page", str, 2, 0, "" + ((Object) sb6));
            SnsMethodCalculate.markStartTimeMs("reportPairs", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
            StringBuilder sb11 = new StringBuilder();
            Iterator it5 = f358797b.iterator();
            while (it5.hasNext()) {
                oh5.l lVar = (oh5.l) it5.next();
                double dDoubleValue = ((Number) lVar.f319907d).doubleValue();
                double dDoubleValue2 = ((Number) lVar.f319908e).doubleValue();
                int i16 = (int) dDoubleValue;
                int i17 = (int) dDoubleValue2;
                SnsMethodCalculate.markStartTimeMs("reportOnePair", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
                boolean zIsSizeSupported = videoCapabilities2.isSizeSupported(i16, i17);
                String string = "0";
                if (zIsSizeSupported) {
                    StringBuilder sb12 = new StringBuilder(str3);
                    str2 = str3;
                    SnsMethodCalculate.markStartTimeMs("getSupportedFrameRatesForNoError", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
                    try {
                        it = it5;
                        try {
                            String strValueOf = String.valueOf((int) ((Number) videoCapabilities2.getSupportedFrameRatesFor(i16, i17).getUpper()).doubleValue());
                            SnsMethodCalculate.markEndTimeMs("getSupportedFrameRatesForNoError", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
                            string = strValueOf;
                        } catch (Throwable unused) {
                            SnsMethodCalculate.markEndTimeMs("getSupportedFrameRatesForNoError", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
                            sb12.append(string);
                            string = sb12.toString();
                            Integer numValueOf = Integer.valueOf(zIsSizeSupported ? 1 : 0);
                            SnsMethodCalculate.markEndTimeMs("reportOnePair", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
                            sb11.append(numValueOf.intValue() + '|' + string + '|');
                            str3 = str2;
                            it5 = it;
                        }
                    } catch (Throwable unused2) {
                        it = it5;
                    }
                    sb12.append(string);
                    string = sb12.toString();
                } else {
                    str2 = str3;
                    it = it5;
                }
                Integer numValueOf2 = Integer.valueOf(zIsSizeSupported ? 1 : 0);
                SnsMethodCalculate.markEndTimeMs("reportOnePair", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
                sb11.append(numValueOf2.intValue() + '|' + string + '|');
                str3 = str2;
                it5 = it;
            }
            String string2 = sb11.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            SnsMethodCalculate.markEndTimeMs("reportPairs", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
            d0.a("report_video_capability_in_landing_page", str, 1, 0, string2);
        }
        SnsMethodCalculate.markEndTimeMs("reportVideoCap", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
        SnsMethodCalculate.markEndTimeMs("access$reportVideoCap", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List b(java.lang.String r12, boolean r13) {
        /*
            r11 = this;
            java.lang.String r0 = "decoderCodecInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = android.media.MediaCodecList.getCodecCount()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 0
            r5 = r4
        L12:
            if (r5 >= r2) goto L69
            android.media.MediaCodecInfo r6 = android.media.MediaCodecList.getCodecInfoAt(r5)
            boolean r7 = r6.isEncoder()
            if (r7 == 0) goto L1f
            goto L66
        L1f:
            if (r13 == 0) goto L4c
            java.lang.String r7 = "isSoftwareDecoder"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r1)
            java.lang.String r8 = r6.getName()
            if (r8 != 0) goto L2f
            java.lang.String r8 = ""
        L2f:
            java.lang.String r9 = "OMX.google."
            boolean r9 = wk5.i0.w(r8, r9, r4)
            if (r9 != 0) goto L45
            java.lang.String r9 = "c2.android."
            boolean r8 = wk5.i0.w(r8, r9, r4)
            if (r8 == 0) goto L40
            goto L45
        L40:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r1)
            r7 = r4
            goto L49
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r1)
            r7 = 1
        L49:
            if (r7 == 0) goto L4c
            goto L66
        L4c:
            java.lang.String[] r7 = r6.getSupportedTypes()
            kotlin.jvm.internal.o.d(r7)
            int r8 = r7.length
            r9 = r4
        L55:
            if (r9 >= r8) goto L66
            r10 = r7[r9]
            boolean r10 = kotlin.jvm.internal.o.b(r10, r12)
            if (r10 == 0) goto L63
            r3.add(r6)
            goto L66
        L63:
            int r9 = r9 + 1
            goto L55
        L66:
            int r5 = r5 + 1
            goto L12
        L69:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ss3.p.b(java.lang.String, boolean):java.util.List");
    }

    public final boolean c(int i16, int i17) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        MediaCodecInfo.CodecCapabilities capabilitiesForType2;
        SnsMethodCalculate.markStartTimeMs("isSupportVideoSize", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
        try {
            SnsMethodCalculate.markStartTimeMs("decoderCodecInfo$default", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
            List listB = b("video/avc", true);
            SnsMethodCalculate.markEndTimeMs("decoderCodecInfo$default", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
            MediaCodecInfo.VideoCapabilities videoCapabilities = null;
            if (!(!((ArrayList) listB).isEmpty())) {
                listB = null;
            }
            MediaCodecInfo mediaCodecInfo = listB != null ? (MediaCodecInfo) listB.get(0) : null;
            MediaCodecInfo.VideoCapabilities videoCapabilities2 = (mediaCodecInfo == null || (capabilitiesForType2 = mediaCodecInfo.getCapabilitiesForType("video/avc")) == null) ? null : capabilitiesForType2.getVideoCapabilities();
            if (videoCapabilities2 == null) {
                List listB2 = b("video/avc", false);
                if (!(true ^ ((ArrayList) listB2).isEmpty())) {
                    listB2 = null;
                }
                MediaCodecInfo mediaCodecInfo2 = listB2 != null ? (MediaCodecInfo) listB2.get(0) : null;
                if (mediaCodecInfo2 != null && (capabilitiesForType = mediaCodecInfo2.getCapabilitiesForType("video/avc")) != null) {
                    videoCapabilities = capabilitiesForType.getVideoCapabilities();
                }
                if (videoCapabilities != null && mediaCodecInfo2 != null) {
                    mediaCodecInfo2.getName();
                }
                videoCapabilities2 = videoCapabilities;
            }
            if (videoCapabilities2 == null) {
                SnsMethodCalculate.markEndTimeMs("isSupportVideoSize", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
                return false;
            }
            boolean zIsSizeSupported = videoCapabilities2.isSizeSupported(i16, i17);
            SnsMethodCalculate.markEndTimeMs("isSupportVideoSize", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
            return zIsSizeSupported;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("isSupportVideoSize", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
            return false;
        }
    }

    public final String d(Range range) {
        SnsMethodCalculate.markStartTimeMs("toReportString", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
        String str = "" + range.getLower() + '_' + range.getUpper();
        SnsMethodCalculate.markEndTimeMs("toReportString", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils");
        return str;
    }
}
