package rq0;

import android.widget.TextView;
import com.tencent.mm.mj_publisher.finder.widgets.MCReferenceLineView;

/* loaded from: classes6.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f347825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(c5 c5Var) {
        super(0);
        this.f347825d = c5Var;
    }

    @Override // di5.a
    public Object invoke() {
        c5 c5Var = this.f347825d;
        MCReferenceLineView mCReferenceLineView = new MCReferenceLineView(c5Var.getContext(), null, 0, 6, null);
        TextView textView = (TextView) ((oh5.n) c5Var.V).getValue();
        kotlin.jvm.internal.o.f(textView, "access$getMcReferenceTipTextView(...)");
        jq0.n nVar = new jq0.n(mCReferenceLineView, textView);
        nVar.b(jq0.q.f282082d);
        nVar.b(jq0.q.f282083e);
        return nVar;
    }
}
