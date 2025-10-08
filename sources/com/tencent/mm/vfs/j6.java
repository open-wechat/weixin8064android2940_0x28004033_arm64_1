package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class j6 implements j65.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f199700d;

    /* renamed from: e, reason: collision with root package name */
    public final String f199701e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f199702f;

    public j6(int i16, String fsName, di5.p pVar) {
        kotlin.jvm.internal.o.g(fsName, "fsName");
        this.f199700d = i16;
        this.f199701e = fsName;
        this.f199702f = pVar;
    }

    @Override // j65.j
    public Object d(Object obj) {
        x1 x1Var = (x1) obj;
        if (x1Var == null) {
            return null;
        }
        int iIntValue = this.f199700d;
        di5.p pVar = this.f199702f;
        if (pVar != null) {
            iIntValue = ((Number) pVar.invoke(x1Var, Integer.valueOf(iIntValue))).intValue();
        }
        return new k6(iIntValue, this.f199701e, x1Var);
    }
}
