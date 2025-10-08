package hk1;

import android.widget.TextView;
import c75.w0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f262348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f262349e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o oVar, w0 w0Var) {
        super(0);
        this.f262348d = oVar;
        this.f262349e = w0Var;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f262348d;
        jk1.e eVar = (jk1.e) n0.Y(oVar.C3().f143239o, this.f262349e.f20465d);
        TextView textView = oVar.f262381h;
        if (textView != null) {
            textView.setText(eVar != null ? eVar.f280499f : null);
        }
        return oh5.f0.f319900a;
    }
}
