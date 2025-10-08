package e45;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f218562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f218563e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f218564f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f218565g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(b1 b1Var, x25.m mVar, String str, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f218562d = b1Var;
        this.f218563e = mVar;
        this.f218564f = str;
        this.f218565g = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f218562d, this.f218563e, this.f218564f, this.f218565g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y0 y0Var = (y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b1 b1Var = this.f218562d;
        LayoutInflater layoutInflaterB = ad.b(b1Var.getActivity());
        x25.m mVar = this.f218563e;
        View viewInflate = layoutInflaterB.inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(this.f218564f);
        viewInflate.setOnClickListener(new x0(b1Var, this.f218565g));
        mVar.f419622b.invoke(viewInflate);
        return oh5.f0.f319900a;
    }
}
