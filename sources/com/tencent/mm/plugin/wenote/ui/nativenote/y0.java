package com.tencent.mm.plugin.wenote.ui.nativenote;

/* loaded from: classes13.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f178096d;

    public y0(a1 a1Var) {
        this.f178096d = a1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r19 = this;
            r1 = r19
            com.tencent.mm.plugin.wenote.ui.nativenote.a1 r2 = r1.f178096d
            com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI r0 = r2.f177976e
            ol4.s r3 = r0.D1
            androidx.appcompat.app.AppCompatActivity r4 = r0.getContext()
            android.graphics.Bitmap r5 = r2.f177975d
            com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI r0 = r2.f177976e
            boolean r6 = r0.f177951q1
            r3.getClass()
            java.lang.String r0 = "jpg"
            java.lang.String r0 = mt4.c.a(r0)
            r7 = 0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r9 = 1
            r10 = 14811(0x39db, float:2.0755E-41)
            r11 = 0
            java.lang.String r12 = ""
            java.lang.String r13 = "MicroMsg.WNNoteLongPic"
            if (r5 == 0) goto L51
            android.graphics.Bitmap$CompressFormat r14 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L32
            r15 = 100
            com.tencent.mm.sdk.platformtools.x.z0(r5, r15, r14, r0, r9)     // Catch: java.lang.Exception -> L32
            goto L69
        L32:
            r0 = move-exception
            java.lang.Object[] r14 = new java.lang.Object[r7]
            com.tencent.mm.sdk.platformtools.m2.n(r13, r0, r12, r14)
            java.lang.String r0 = "save image fail, saveBitmapToImage is null"
            com.tencent.mm.sdk.platformtools.m2.e(r13, r0, r11)
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r11 = 3
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r11 = new java.lang.Object[]{r8, r8, r8, r11, r13}
            r0.c(r10, r11)
            goto L68
        L51:
            java.lang.String r0 = "save image fail, bigBitmap is null"
            com.tencent.mm.sdk.platformtools.m2.e(r13, r0, r11)
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            java.lang.Integer r11 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r11 = new java.lang.Object[]{r8, r8, r8, r11, r13}
            r0.c(r10, r11)
        L68:
            r0 = r12
        L69:
            boolean r11 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r11 != 0) goto L72
            mt4.c.f(r0, r4)
        L72:
            com.tencent.mm.vfs.r6 r4 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r11 = com.tencent.mm.vfs.z7.a(r0)
            r4.<init>(r11)
            boolean r11 = r4.m()
            if (r11 == 0) goto Ld2
            long r11 = r4.z()
            r13 = 1024(0x400, double:5.06E-321)
            long r11 = r11 / r13
            if (r5 == 0) goto L96
            int r7 = r5.getWidth()
            int r4 = r5.getHeight()
            r5.recycle()
            goto L97
        L96:
            r4 = r7
        L97:
            wq4.pl0 r5 = new wq4.pl0
            r5.<init>()
            java.lang.String r0 = com.tencent.mm.vfs.w6.q(r0)
            r5.f407436d = r0
            ol4.e r0 = new ol4.e
            r14 = 0
            r15 = 2
            java.lang.String r3 = r3.f320588a
            r17 = 0
            r13 = r0
            r16 = r3
            r18 = r5
            r13.<init>(r14, r15, r16, r17, r18)
            com.tencent.mm.modelbase.s1 r3 = nt0.n8.e()
            r3.g(r0)
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Long r5 = java.lang.Long.valueOf(r11)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r8, r6}
            r0.c(r10, r3)
        Ld2:
            com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI r0 = r2.f177976e
            androidx.appcompat.app.AppCompatActivity r0 = r0.getContext()
            com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI r2 = r2.f177976e
            androidx.appcompat.app.AppCompatActivity r2 = r2.getContext()
            java.lang.String r3 = mt4.c.e()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 2131759740(0x7f10127c, float:1.915048E38)
            java.lang.String r2 = r2.getString(r4, r3)
            android.widget.Toast r0 = co.a.makeText(r0, r2, r9)
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wenote.ui.nativenote.y0.run():void");
    }
}
