package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class fa implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga f188916d;

    public fa(ga gaVar) {
        this.f188916d = gaVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        ga gaVar = this.f188916d;
        n0 n0Var = gaVar.f188952b;
        n0Var.f189142g.f188711z.c(n0Var.w(), 7);
        gaVar.f188952b.f189142g.f188711z.f175781i = 4;
        com.tencent.mm.sdk.platformtools.x3.h(new da(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ed  */
    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onError(int r23, int r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.fa.onError(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4 A[PHI: r0 r4
  0x00e4: PHI (r0v23 boolean) = (r0v22 boolean), (r0v45 boolean) binds: [B:45:0x00e2, B:37:0x00d1] A[DONT_GENERATE, DONT_INLINE]
  0x00e4: PHI (r4v6 android.database.Cursor) = (r4v5 android.database.Cursor), (r4v48 android.database.Cursor) binds: [B:45:0x00e2, B:37:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0213  */
    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPrepared() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.fa.onPrepared():void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        Integer numValueOf = Integer.valueOf(i16);
        ga gaVar = this.f188916d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryViewHolder", "dkvideo onplaytime:%d total:%d,%d size:%d cnt:%d user:%s", numValueOf, Integer.valueOf(gaVar.F), Integer.valueOf(i17), Integer.valueOf(gaVar.G), Integer.valueOf(gaVar.H), gaVar.I);
        rg0.j1.e().j(new ea(this, i17, i16));
        return 0;
    }
}
