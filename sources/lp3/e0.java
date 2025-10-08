package lp3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.al5;
import wq4.bl5;
import wq4.pi6;
import yy0.j1;

/* loaded from: classes4.dex */
public class e0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299091d;

    /* renamed from: e, reason: collision with root package name */
    public final String f299092e;

    /* renamed from: f, reason: collision with root package name */
    public bl5 f299093f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f299094g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f299095h;

    public e0(String str, byte[] bArr, boolean z16) {
        this.f299092e = str;
        this.f299094g = bArr;
        this.f299095h = z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299091d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        al5 al5Var = new al5();
        al5Var.f394882d = this.f299092e;
        al5Var.f394884f = this.f299095h;
        byte[] bArr = this.f299094g;
        if (bArr != null) {
            al5Var.f394883e = j1.a(bArr).f405660f;
        }
        lVar.f66574a = al5Var;
        lVar.f66575b = new bl5();
        lVar.f66577d = i31.m.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/searchuserauth";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        return dispatch(sVar, lVar.a(), this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i31.m.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        bl5 bl5Var = (bl5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f299093f = bl5Var;
        if (bl5Var != null) {
            Object[] objArr = new Object[3];
            objArr[0] = bl5Var.f395697f;
            objArr[1] = Integer.valueOf(bl5Var.f395698g);
            LinkedList linkedList = this.f299093f.f395696e;
            objArr[2] = Integer.valueOf(linkedList != null ? linkedList.size() : 0);
            m2.j("MicroMsg.NetSceneSearchUserAuth", "searchUserAuth nextPageData: %s, flag: %s, size: %s", objArr);
        }
        pi6 pi6Var = this.f299093f.f395695d;
        if (pi6Var != null) {
            i18 = pi6Var.f407393d;
            str = pi6Var.f407394e;
        }
        this.f299091d.onSceneEnd(i17, i18, str, this);
    }
}
