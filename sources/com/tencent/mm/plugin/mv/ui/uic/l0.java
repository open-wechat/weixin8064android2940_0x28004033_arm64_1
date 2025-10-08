package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes9.dex */
public final class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n0 f142449d;

    /* renamed from: e */
    public final /* synthetic */ String f142450e;

    public l0(n0 n0Var, String str) {
        this.f142449d = n0Var;
        this.f142450e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.b8 b8VarDa = ((x50.m0) ((y50.q0) bv4.n0.c(y50.q0.class))).da(this.f142449d.getActivity());
        if (b8VarDa != null) {
            String str = this.f142450e;
            y50.p0 p0Var = (y50.p0) bv4.n0.c(y50.p0.class);
            String str2 = b8VarDa.field_musicId;
            String str3 = b8VarDa.field_songAlbum;
            String str4 = b8VarDa.field_songHAlbumUrl;
            ((x50.k0) p0Var).getClass();
            da3.o2.da().d1(str2, str3, str4, str, false, false);
        }
    }
}
