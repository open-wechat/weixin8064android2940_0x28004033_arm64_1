package u04;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f368806d;

    public b0(c0 c0Var) {
        this.f368806d = c0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            r16 = this;
            java.lang.String r0 = "run"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCommitPc$commitInternal$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            long r2 = java.lang.System.currentTimeMillis()
            r4 = r16
            u04.c0 r5 = r4.f368806d
            u04.d1 r6 = r5.n()
            u04.z0 r7 = r5.m()
            v04.b r7 = r7.v()
            java.util.List r7 = r7.d()
            r6.getClass()
            java.lang.String r6 = "reportPhotoInfo"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r8)
            java.lang.String r9 = "paths"
            kotlin.jvm.internal.o.g(r7, r9)
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.util.Iterator r7 = r7.iterator()
        L37:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L99
            java.lang.Object r9 = r7.next()
            java.lang.String r9 = (java.lang.String) r9
            com.tencent.mm.compatible.util.Exif r10 = com.tencent.mm.compatible.util.Exif.fromFile(r9)
            double r11 = r10.latitude
            r13 = 0
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            r12 = 1
            if (r11 < 0) goto L5a
            r11 = r0
            r15 = r1
            double r0 = r10.longitude
            int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r0 < 0) goto L5c
            r0 = r12
            goto L5d
        L5a:
            r11 = r0
            r15 = r1
        L5c:
            r0 = 0
        L5d:
            java.lang.String r1 = r10.model
            int r13 = r10.imageWidth
            int r14 = r10.imageHeight
            if (r13 <= 0) goto L67
            if (r14 > 0) goto L76
        L67:
            android.graphics.BitmapFactory$Options r13 = new android.graphics.BitmapFactory$Options
            r13.<init>()
            r13.inJustDecodeBounds = r12
            com.tencent.mm.sdk.platformtools.x.F(r9, r13)
            int r9 = r13.outWidth
            int r14 = r13.outHeight
            r13 = r9
        L76:
            long r9 = r10.getUxtimeDatatimeOriginal()
            int r9 = (int) r9
            com.tencent.mm.plugin.report.service.g0 r10 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r12, r13, r9}
            r1 = 15523(0x3ca3, float:2.1752E-41)
            r10.c(r1, r0)
            r0 = r11
            r1 = r15
            goto L37
        L99:
            r11 = r0
            r15 = r1
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r8)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "report photo info cost "
            r0.<init>(r1)
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r2
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r5.f(r0)
            r0 = r15
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u04.b0.run():void");
    }
}
