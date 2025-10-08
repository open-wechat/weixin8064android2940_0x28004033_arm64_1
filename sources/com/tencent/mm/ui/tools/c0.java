package com.tencent.mm.ui.tools;

/* loaded from: classes9.dex */
public class c0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ AddFavoriteUI f197054a;

    public c0(AddFavoriteUI addFavoriteUI) {
        this.f197054a = addFavoriteUI;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0023, code lost:
    
        if (com.tencent.mm.sdk.platformtools.y1.f(r0) == false) goto L53;
     */
    @Override // com.tencent.mm.sdk.platformtools.q3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleMessage(android.os.Message r6) {
        /*
            r5 = this;
            int r6 = com.tencent.mm.ui.tools.AddFavoriteUI.f196753q
            com.tencent.mm.ui.tools.AddFavoriteUI r6 = r5.f197054a
            r6.O6()
            java.lang.String r0 = r6.f196757h
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r1 = 0
            java.lang.String r2 = "MicroMsg.AddFavoriteUI"
            if (r0 != 0) goto Laa
            java.lang.String r0 = r6.f196757h
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.H0(r0)
            if (r0 == 0) goto L27
            java.lang.String r0 = r6.f196757h
            r6.getClass()
            boolean r0 = com.tencent.mm.sdk.platformtools.y1.f(r0)
            if (r0 != 0) goto L27
            goto Laa
        L27:
            java.lang.String r0 = r6.f196757h
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "filepath:[%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r0)
            android.content.Intent r0 = r6.getIntent()
            java.lang.String r0 = r0.resolveType(r6)
            int r0 = r6.P6(r0)
            r3 = -1
            if (r0 != r3) goto L4a
            java.lang.String r0 = "launch, msgType is invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
            r6.finish()
            goto La9
        L4a:
            java.lang.String r3 = r6.f196757h
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            java.lang.String r4 = "filepath:[%s] dealWithSimpleItem msgType is %d"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r3)
            java.lang.String r2 = r6.f196757h
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L68
            java.lang.String r2 = r6.f196757h
            r3 = 1
            r6.N6(r0, r2, r1, r3)
            goto La9
        L68:
            android.content.Intent r0 = r6.getIntent()
            java.lang.String r1 = "Intro_Switch"
            r2 = 0
            boolean r0 = com.tencent.mm.sdk.platformtools.c2.c(r0, r1, r2)
            if (r0 != 0) goto La3
            boolean r0 = nt0.n8.h()
            if (r0 == 0) goto La3
            boolean r0 = rg0.m.s()
            if (r0 != 0) goto La3
            com.tencent.mm.autogen.events.DoFavoriteEvent r0 = new com.tencent.mm.autogen.events.DoFavoriteEvent
            r0.<init>()
            r1 = 13
            java.lang.String r2 = r6.f196757h
            com.tencent.mm.pluginsdk.model.x1.g(r0, r1, r2)
            dl.d4 r1 = r0.f51437g
            r1.f212565i = r6
            com.tencent.mm.ui.tools.f0 r2 = new com.tencent.mm.ui.tools.f0
            r2.<init>(r6)
            r1.f212571o = r2
            com.tencent.mm.ui.tools.r r2 = new com.tencent.mm.ui.tools.r
            r2.<init>(r6)
            r1.f212572p = r2
            r0.e()
            goto La9
        La3:
            r6.finish()
            r6.R6()
        La9:
            return
        Laa:
            java.lang.String r0 = "launch : fail, filePath is null or file is not a valid img."
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
            r6.L6()
            r6.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.c0.handleMessage(android.os.Message):void");
    }
}
