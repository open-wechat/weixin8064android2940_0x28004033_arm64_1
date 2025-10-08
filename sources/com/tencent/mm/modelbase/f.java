package com.tencent.mm.modelbase;

/* loaded from: classes8.dex */
public class f {

    /* renamed from: a */
    public int f66520a;

    /* renamed from: b */
    public int f66521b;

    /* renamed from: c */
    public String f66522c;

    /* renamed from: d */
    public com.tencent.mm.protobuf.f f66523d;

    /* renamed from: e */
    public n1 f66524e;

    /* renamed from: f */
    public i f66525f;

    public static f a(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var, i iVar) {
        f fVar2 = new f();
        fVar2.f66520a = i16;
        fVar2.f66521b = i17;
        fVar2.f66522c = str;
        fVar2.f66523d = fVar;
        fVar2.f66524e = n1Var;
        fVar2.f66525f = iVar;
        if (iVar != null) {
            iVar.v(i16, i17, str, fVar, n1Var);
        }
        return fVar2;
    }

    public boolean b() {
        return this.f66520a == 0 && this.f66521b == 0;
    }

    public String toString() {
        return "CgiBack{errType=" + this.f66520a + ", errCode=" + this.f66521b + ", errMsg='" + this.f66522c + "', cgiFunId=" + this.f66525f.f66557f.f66620a.f66596c + ", cgiUri=" + this.f66525f.f66557f.f66622c + '}';
    }
}
