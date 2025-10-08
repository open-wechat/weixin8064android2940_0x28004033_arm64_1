package lp3;

import com.tencent.mm.modelbase.n1;
import wq4.i90;
import wq4.j90;
import wq4.pi6;

/* loaded from: classes2.dex */
public class w extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299163d;

    /* renamed from: e, reason: collision with root package name */
    public final String f299164e;

    /* renamed from: f, reason: collision with root package name */
    public final int f299165f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f299166g;

    public w(String str, int i16) {
        this.f299164e = str;
        this.f299165f = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299163d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        i90 i90Var = new i90();
        i90Var.f401412d = this.f299164e;
        i90Var.f401413e = this.f299165f;
        i90Var.f401414f = this.f299166g;
        lVar.f66574a = i90Var;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/deluserauth";
        lVar.f66575b = new j90();
        lVar.f66577d = 1127;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        return dispatch(sVar, lVar.a(), this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1127;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        pi6 pi6Var = ((j90) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f402186d;
        if (pi6Var != null) {
            i18 = pi6Var.f407393d;
            str = pi6Var.f407394e;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f299163d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public w(String str, int i16, boolean z16) {
        this(str, i16);
        this.f299166g = z16;
    }
}
