package aw0;

import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class a1 implements ap4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f9676a;

    public a1(u0 u0Var) {
        this.f9676a = u0Var;
    }

    @Override // ap4.f
    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideo", "onUploadFailure, errCode:%s, uploadID:%s", Integer.valueOf(i16), str);
        u0 u0Var = this.f9676a;
        b3.H(u0Var.f9992f);
        u0Var.f9990d.onSceneEnd(3, i16, "", u0Var);
    }

    @Override // ap4.f
    public void b(float f16, long j16) {
    }

    @Override // ap4.f
    public void c(ap4.k kVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "upload success, field_aesKey:%s, fileId:%s, fileLen:%s", kVar.f8669b, kVar.f8668a, Long.valueOf(kVar.f8671d));
        dm.g gVar = new dm.g();
        gVar.field_aesKey = kVar.f8669b;
        gVar.field_fileId = kVar.f8668a;
        gVar.field_filemd5 = kVar.f8670c;
        gVar.field_fileLength = kVar.f8671d;
        String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, this.f9676a.f9992f, false);
        gVar.field_thumbimgLength = (int) w6.l(this.f9676a.N(strLb));
        gVar.field_toUser = this.f9676a.f9997n.h();
        ((rd5.t0) rd5.t0.f344539d).g(new x0(this, strLb));
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        u0 u0Var = this.f9676a;
        s1VarD.g(new s1(u0Var.f9992f, u0Var.L(), gVar, new z0(this)));
    }
}
