package ba2;

import android.os.Bundle;
import org.json.JSONException;
import yc2.m2;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k0 f13768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var) {
        super(0);
        this.f13768d = k0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        qa2.s.b(qa2.s.f334078a, m2.E, null, null, 0, 0, 30, null);
        k0 k0Var = this.f13768d;
        aj0.c cVarL = k0Var.f13787h.l();
        aj0.b bVar = aj0.b.f3843y3;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SELF_EXIT_PK", true);
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_NEED_TOAST_MIC", true);
        cVarL.statusChange(bVar, bundle);
        k0Var.a();
        return oh5.f0.f319900a;
    }
}
