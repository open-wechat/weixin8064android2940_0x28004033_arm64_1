package ba2;

import android.os.Bundle;
import org.json.JSONException;
import yc2.m2;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f13732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var) {
        super(0);
        this.f13732d = c0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        qa2.s.b(qa2.s.f334078a, m2.E, null, null, 0, 0, 30, null);
        c0 c0Var = this.f13732d;
        aj0.c cVar = c0Var.f13736h.f106920g;
        aj0.b bVar = aj0.b.f3843y3;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SELF_EXIT_PK", true);
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_NEED_TOAST_MIC", true);
        cVar.statusChange(bVar, bundle);
        c0Var.a();
        return oh5.f0.f319900a;
    }
}
