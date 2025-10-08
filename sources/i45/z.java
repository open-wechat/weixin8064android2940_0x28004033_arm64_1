package i45;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f266961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(i0 i0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f266960d = i0Var;
        this.f266961e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f266960d, this.f266961e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i0 i0Var = this.f266960d;
        LayoutInflater layoutInflaterB = ad.b(i0Var.getActivity());
        x25.m mVar = this.f266961e;
        View viewInflate = layoutInflaterB.inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(i0Var.getString(R.string.cfx));
        viewInflate.setOnClickListener(new y(i0Var));
        mVar.f419622b.invoke(viewInflate);
        return oh5.f0.f319900a;
    }
}
