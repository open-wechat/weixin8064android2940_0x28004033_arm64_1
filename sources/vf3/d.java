package vf3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import wq4.nh5;
import wq4.ti3;
import wq4.ui3;

/* loaded from: classes4.dex */
public class d extends n1 implements l0 {

    /* renamed from: d */
    public u0 f381393d;

    /* renamed from: e */
    public final o f381394e;

    /* renamed from: f */
    public final String f381395f;

    public d(String str, String str2) {
        this.f381395f = str;
        l lVar = new l();
        lVar.f66574a = new ti3();
        lVar.f66575b = new ui3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getwburl";
        lVar.f66577d = 205;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f381394e = oVarA;
        ti3 ti3Var = (ti3) oVarA.f66620a.f66594a;
        ti3Var.f410785e = str2;
        String str3 = (String) n8.b().q().l(46, null);
        str3 = str3 == null ? "" : str3;
        nh5 nh5Var = new nh5();
        nh5Var.d(x8.h(str3));
        ti3Var.f410784d = nh5Var;
        String str4 = (String) n8.b().q().l(72, null);
        String str5 = str4 != null ? str4 : "";
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(x8.h(str5));
        ti3Var.f410788h = nh5Var2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f381393d = u0Var;
        return dispatch(sVar, this.f381394e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 205;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        String str2 = ((ui3) this.f381394e.f66621b.f66604a).f411646d;
        this.f381393d.onSceneEnd(i17, i18, str, this);
    }
}
