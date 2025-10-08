package d35;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f207973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f207974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f207975f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.m f207976g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x25.l0 l0Var, kotlin.jvm.internal.h0 h0Var, a0 a0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f207973d = l0Var;
        this.f207974e = h0Var;
        this.f207975f = a0Var;
        this.f207976g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f207973d, this.f207974e, this.f207975f, this.f207976g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x25.l0 l0Var = this.f207973d;
        boolean zE = l0Var.e();
        x25.m mVar = this.f207976g;
        kotlin.jvm.internal.h0 h0Var = this.f207974e;
        if (zE) {
            View view = (View) h0Var.f292782d;
            if (view != null) {
                mVar.f419622b.invoke(view);
            }
            h0Var.f292782d = null;
        } else {
            a0 a0Var = this.f207975f;
            View viewInflate = ad.b(a0Var.getActivity()).inflate(R.layout.f44250ip, (ViewGroup) mVar.f419623c, false);
            viewInflate.setOnClickListener(new t(a0Var, l0Var));
            mVar.f419622b.invoke(viewInflate);
            h0Var.f292782d = viewInflate;
        }
        return oh5.f0.f319900a;
    }
}
