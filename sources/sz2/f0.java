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
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ o0 f359853d;

    /* renamed from: e */
    public final /* synthetic */ x25.m f359854e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(o0 o0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f359853d = o0Var;
        this.f359854e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f359853d, this.f359854e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o0 o0Var = this.f359853d;
        LayoutInflater layoutInflaterB = ad.b(o0Var.getActivity());
        x25.m mVar = this.f359854e;
        View viewInflate = layoutInflaterB.inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.ci2)).setText(o0Var.getString(R.string.mb1));
        viewInflate.setOnClickListener(new e0(o0Var));
        mVar.f419622b.invoke(viewInflate);
        return oh5.f0.f319900a;
    }
}
