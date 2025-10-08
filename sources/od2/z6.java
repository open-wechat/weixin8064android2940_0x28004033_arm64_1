package od2;

import android.widget.TextView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.button.WeButton;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class z6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d7 f318763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y6 f318764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x4 f318765f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(d7 d7Var, y6 y6Var, x4 x4Var, Continuation continuation) {
        super(2, continuation);
        this.f318763d = d7Var;
        this.f318764e = y6Var;
        this.f318765f = x4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z6(this.f318763d, this.f318764e, this.f318765f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z6 z6Var = (z6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y6 y6Var = this.f318764e;
        MMProcessBar mMProcessBar = y6Var.f318729i;
        kotlin.jvm.internal.o.f(mMProcessBar, "<get-btnProgress>(...)");
        d7 d7Var = this.f318763d;
        d7Var.G(mMProcessBar, false);
        WeButton weButton = y6Var.f318728h;
        kotlin.jvm.internal.o.f(weButton, "<get-btnRequestSong>(...)");
        x4 x4Var = this.f318765f;
        d7Var.G(weButton, !x4Var.a());
        TextView textView = y6Var.f318730m;
        kotlin.jvm.internal.o.f(textView, "<get-tvHasReqeusted>(...)");
        d7Var.G(textView, x4Var.a());
        return oh5.f0.f319900a;
    }
}
