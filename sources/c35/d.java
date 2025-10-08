package c35;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigChatroomRecentAt;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f19382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f19383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f19384f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.m f19385g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(x25.l0 l0Var, kotlin.jvm.internal.h0 h0Var, n nVar, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f19382d = l0Var;
        this.f19383e = h0Var;
        this.f19384f = nVar;
        this.f19385g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f19382d, this.f19383e, this.f19384f, this.f19385g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinearLayout linearLayout;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x25.l0 l0Var = this.f19382d;
        boolean zE = l0Var.e();
        x25.m mVar = this.f19385g;
        kotlin.jvm.internal.h0 h0Var = this.f19383e;
        if (zE) {
            View view = (View) h0Var.f292782d;
            if (view != null) {
                mVar.f419622b.invoke(view);
            }
            h0Var.f292782d = null;
        } else {
            n nVar = this.f19384f;
            View viewInflate = ad.b(nVar.getActivity()).inflate(R.layout.f44250ip, (ViewGroup) mVar.f419623c, false);
            if ((qy1.d.g().c(new RepairerConfigChatroomRecentAt()) == 1) && (linearLayout = (LinearLayout) viewInflate.findViewById(R.id.f43061tu1)) != null) {
                linearLayout.setVisibility(0);
            }
            viewInflate.setOnClickListener(new c(nVar, l0Var));
            mVar.f419622b.invoke(viewInflate);
            h0Var.f292782d = viewInflate;
        }
        return oh5.f0.f319900a;
    }
}
