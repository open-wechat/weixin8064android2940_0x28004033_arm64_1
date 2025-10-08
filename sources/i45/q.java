package i45;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f266930d;

    /* renamed from: e */
    public final /* synthetic */ t f266931e;

    /* renamed from: f */
    public final /* synthetic */ x25.m f266932f;

    /* renamed from: g */
    public final /* synthetic */ boolean f266933g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z16, t tVar, x25.m mVar, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f266930d = z16;
        this.f266931e = tVar;
        this.f266932f = mVar;
        this.f266933g = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f266930d, this.f266931e, this.f266932f, this.f266933g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f266930d;
        x25.m mVar = this.f266932f;
        t tVar = this.f266931e;
        if (z16) {
            View viewInflate = ad.b(tVar.getActivity()).inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
            ((TextView) viewInflate.findViewById(R.id.ci2)).setText(tVar.getString(R.string.f6));
            viewInflate.setOnClickListener(new o(tVar));
            mVar.f419622b.invoke(viewInflate);
        }
        if (this.f266933g) {
            View viewInflate2 = ad.b(tVar.getActivity()).inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
            ((TextView) viewInflate2.findViewById(R.id.ci2)).setText(tVar.getString(R.string.jbu));
            viewInflate2.setOnClickListener(new p(tVar));
            mVar.f419622b.invoke(viewInflate2);
        }
        return oh5.f0.f319900a;
    }
}
