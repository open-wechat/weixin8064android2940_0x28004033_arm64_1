package i45;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f266953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(i0 i0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f266952d = i0Var;
        this.f266953e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f266952d, this.f266953e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = (w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        LayoutInflater layoutInflaterB = ad.b(this.f266952d.getActivity());
        x25.m mVar = this.f266953e;
        View viewInflate = layoutInflaterB.inflate(R.layout.c08, (ViewGroup) mVar.f419623c, false);
        kotlin.jvm.internal.o.d(viewInflate);
        mVar.f419622b.invoke(viewInflate);
        return oh5.f0.f319900a;
    }
}
