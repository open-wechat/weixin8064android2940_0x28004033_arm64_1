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
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f266895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f266896f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f266897g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var, x25.m mVar, String str, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f266894d = i0Var;
        this.f266895e = mVar;
        this.f266896f = str;
        this.f266897g = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f266894d, this.f266895e, this.f266896f, this.f266897g, continuation);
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
        i0 i0Var = this.f266894d;
        LayoutInflater layoutInflaterB = ad.b(i0Var.getActivity());
        x25.m mVar = this.f266895e;
        View viewInflate = layoutInflaterB.inflate(R.layout.bik, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(i0Var.getActivity().getString(R.string.f46323sk) + this.f266896f);
        viewInflate.setOnClickListener(new e0(i0Var, this.f266897g));
        mVar.f419622b.invoke(viewInflate);
        return oh5.f0.f319900a;
    }
}
