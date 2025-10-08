package ba2;

import i72.u1;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k0 f13763d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var) {
        super(0);
        this.f13763d = k0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.i iVarA;
        u1 u1Var;
        qa2.s.f334078a.a(yc2.h1.f433922e);
        k0 k0Var = this.f13763d;
        n92.c cVar = k0Var.f13787h;
        if (cVar != null && (iVarA = cVar.a()) != null && (u1Var = (u1) iVarA.T0(u1.class)) != null) {
            u1Var.U3(true, new h0(k0Var));
        }
        return oh5.f0.f319900a;
    }
}
