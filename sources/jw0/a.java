package jw0;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import java.util.LinkedList;
import wq4.oh5;
import wq4.re5;
import wq4.se5;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f284384d;

    /* renamed from: e, reason: collision with root package name */
    public final o f284385e;

    /* renamed from: f, reason: collision with root package name */
    public final re5 f284386f;

    public a(int i16, LinkedList linkedList, oh5 oh5Var, oh5 oh5Var2) {
        l lVar = new l();
        lVar.f66574a = new re5();
        lVar.f66575b = new se5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/reportvoiceresult";
        lVar.f66577d = la.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f284385e = oVarA;
        re5 re5Var = (re5) oVarA.f66620a.f66594a;
        this.f284386f = re5Var;
        re5Var.f408994d = i16;
        re5Var.f408995e = linkedList;
        re5Var.f408996f = oh5Var;
        re5Var.f408997g = oh5Var2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f284384d = u0Var;
        return dispatch(sVar, this.f284385e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return la.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f284384d.onSceneEnd(i17, i18, str, this);
    }
}
