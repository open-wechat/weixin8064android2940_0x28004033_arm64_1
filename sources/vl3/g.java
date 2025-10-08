package vl3;

import nt0.w1;
import yq4.n0;

/* loaded from: classes9.dex */
public final class g implements f {

    /* renamed from: d, reason: collision with root package name */
    public final n0 f384325d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f384326e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f384327f;

    /* renamed from: g, reason: collision with root package name */
    public String f384328g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f384329h;

    public g(n0 ringtoneInfo) {
        kotlin.jvm.internal.o.g(ringtoneInfo, "ringtoneInfo");
        this.f384325d = ringtoneInfo;
        this.f384328g = "";
    }

    @Override // c75.c
    public long getItemId() {
        yq4.e0 e0Var;
        int iG;
        yq4.f fVar;
        n0 n0Var = this.f384325d;
        int i16 = n0Var.f438784d;
        if (i16 == 1) {
            yq4.f0 f0Var = n0Var.f438785e;
            if (f0Var == null || (e0Var = f0Var.f438720d) == null) {
                return 0L;
            }
            iG = e0Var.f438716d;
        } else {
            if (i16 == 2) {
                yq4.g gVar = n0Var.f438786f;
                if (gVar == null || (fVar = gVar.f438729d) == null) {
                    return 0L;
                }
                return fVar.f438718d;
            }
            if (i16 != 3) {
                return 0L;
            }
            iG = w1.g();
        }
        return iG;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
