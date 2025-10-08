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
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f266879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f266880f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(i0 i0Var, x25.m mVar, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f266878d = i0Var;
        this.f266879e = mVar;
        this.f266880f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f266878d, this.f266879e, this.f266880f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i0 i0Var = this.f266878d;
        LayoutInflater layoutInflaterB = ad.b(i0Var.getActivity());
        x25.m mVar = this.f266879e;
        View viewInflate = layoutInflaterB.inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(i0Var.getString(R.string.mdu));
        viewInflate.setOnClickListener(new b0(i0Var, this.f266880f));
        mVar.f419622b.invoke(viewInflate);
        return oh5.f0.f319900a;
    }
}
