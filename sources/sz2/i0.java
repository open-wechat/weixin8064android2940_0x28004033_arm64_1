package sz2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f359885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f359886e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(o0 o0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f359885d = o0Var;
        this.f359886e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f359885d, this.f359886e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i0 i0Var = (i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o0 o0Var = this.f359885d;
        LayoutInflater layoutInflaterB = ad.b(o0Var.getActivity());
        x25.m mVar = this.f359886e;
        View viewInflate = layoutInflaterB.inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(o0Var.getString(R.string.f48152mb2));
        viewInflate.setOnClickListener(new h0(o0Var));
        mVar.f419622b.invoke(viewInflate);
        return oh5.f0.f319900a;
    }
}
