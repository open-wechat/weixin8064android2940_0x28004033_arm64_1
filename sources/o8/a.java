package o8;

import android.media.MediaCodecInfo;
import j9.d0;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f317255a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f317256b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f317257c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f317258d;

    /* renamed from: e, reason: collision with root package name */
    public final String f317259e;

    /* renamed from: f, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f317260f;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(java.lang.String r2, java.lang.String r3, android.media.MediaCodecInfo.CodecCapabilities r4, boolean r5, boolean r6) {
        /*
            r1 = this;
            r1.<init>()
            r2.getClass()
            r1.f317255a = r2
            r1.f317259e = r3
            r1.f317260f = r4
            r2 = 1
            r3 = 0
            if (r5 != 0) goto L27
            if (r4 == 0) goto L27
            int r5 = j9.d0.f278579a
            r0 = 19
            if (r5 < r0) goto L22
            java.lang.String r5 = "adaptive-playback"
            boolean r5 = r4.isFeatureSupported(r5)
            if (r5 == 0) goto L22
            r5 = r2
            goto L23
        L22:
            r5 = r3
        L23:
            if (r5 == 0) goto L27
            r5 = r2
            goto L28
        L27:
            r5 = r3
        L28:
            r1.f317256b = r5
            r5 = 21
            if (r4 == 0) goto L42
            int r0 = j9.d0.f278579a
            if (r0 < r5) goto L3d
            java.lang.String r0 = "tunneled-playback"
            boolean r0 = r4.isFeatureSupported(r0)
            if (r0 == 0) goto L3d
            r0 = r2
            goto L3e
        L3d:
            r0 = r3
        L3e:
            if (r0 == 0) goto L42
            r0 = r2
            goto L43
        L42:
            r0 = r3
        L43:
            r1.f317257c = r0
            if (r6 != 0) goto L5d
            if (r4 == 0) goto L5c
            int r6 = j9.d0.f278579a
            if (r6 < r5) goto L58
            java.lang.String r5 = "secure-playback"
            boolean r4 = r4.isFeatureSupported(r5)
            if (r4 == 0) goto L58
            r4 = r2
            goto L59
        L58:
            r4 = r3
        L59:
            if (r4 == 0) goto L5c
            goto L5d
        L5c:
            r2 = r3
        L5d:
            r1.f317258d = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.a.<init>(java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean):void");
    }

    public boolean a(int i16, int i17, double d16) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f317260f;
        if (codecCapabilities == null) {
            int i18 = d0.f278579a;
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            int i19 = d0.f278579a;
            return false;
        }
        if ((d16 == -1.0d || d16 <= 0.0d) ? videoCapabilities.isSizeSupported(i16, i17) : videoCapabilities.areSizeAndRateSupported(i16, i17, d16)) {
            return true;
        }
        if (i16 < i17) {
            if ((d16 == -1.0d || d16 <= 0.0d) ? videoCapabilities.isSizeSupported(i17, i16) : videoCapabilities.areSizeAndRateSupported(i17, i16, d16)) {
                int i26 = d0.f278579a;
                return true;
            }
        }
        int i27 = d0.f278579a;
        return false;
    }
}
