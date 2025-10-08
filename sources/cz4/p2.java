package cz4;

import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f207214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f207214d = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p2(this.f207214d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p2 p2Var = (p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        WeImageView weImageView = this.f207214d.f207263o;
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
