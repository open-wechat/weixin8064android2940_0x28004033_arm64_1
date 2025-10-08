package j52;

import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ oh5.l f277121d;

    /* renamed from: e */
    public final /* synthetic */ TextView f277122e;

    /* renamed from: f */
    public final /* synthetic */ v1 f277123f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(oh5.l lVar, TextView textView, v1 v1Var, Continuation continuation) {
        super(2, continuation);
        this.f277121d = lVar;
        this.f277122e = textView;
        this.f277123f = v1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f277121d, this.f277122e, this.f277123f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n1 n1Var = (n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.l lVar = this.f277121d;
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        v1 v1Var = this.f277123f;
        if (zBooleanValue) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_NEED_SHOW_PKG_REDDOT_BOOLEAN_SYNC, Boolean.TRUE);
            TextView textView = this.f277122e;
            u7.i(textView.getContext(), textView.getContext().getString(R.string.dj2), R.raw.icons_outlined_done);
            ah0.v.T(1000L, new m1(v1Var));
        } else {
            u7.m(v1Var.getActivity(), v1Var.getActivity().getString(R.string.dj1));
            com.tencent.mm.sdk.platformtools.m2.j(v1Var.f277249d, "[finderPayFullWholeProcess] errCode:" + ((String) lVar.f319908e), null);
        }
        return oh5.f0.f319900a;
    }
}
