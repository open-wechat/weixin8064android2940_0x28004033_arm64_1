package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import wq4.zg4;

/* loaded from: classes9.dex */
public final class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zg4 f142539e;

    public p2(AppCompatActivity appCompatActivity, zg4 zg4Var) {
        this.f142538d = appCompatActivity;
        this.f142539e = zg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.b8 b8VarDa = ((x50.m0) ((y50.q0) bv4.n0.c(y50.q0.class))).da(this.f142538d);
        if (b8VarDa != null) {
            y50.p0 p0Var = (y50.p0) bv4.n0.c(y50.p0.class);
            String str = b8VarDa.field_musicId;
            String str2 = b8VarDa.field_songAlbum;
            zg4 zg4Var = this.f142539e;
            String str3 = zg4Var.f416005f;
            String str4 = zg4Var.f416003d;
            ((x50.k0) p0Var).getClass();
            da3.o2.da().d1(str, str2, str3, str4, false, false);
        }
    }
}
