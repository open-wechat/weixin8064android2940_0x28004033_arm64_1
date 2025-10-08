package t42;

import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class m0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.b f361078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f361079e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361080f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ mv0 f361081g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(sf2.b bVar, f1 f1Var, c75.s0 s0Var, mv0 mv0Var, Continuation continuation) {
        super(3, continuation);
        this.f361078d = bVar;
        this.f361079e = f1Var;
        this.f361080f = s0Var;
        this.f361081g = mv0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        m0 m0Var = new m0(this.f361078d, this.f361079e, this.f361080f, this.f361081g, (Continuation) obj3);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        sf2.b bVar = this.f361078d;
        if (bVar != null) {
            bVar.f355267e = new Long(0L);
        }
        f1 f1Var = this.f361079e;
        TextView textView = f1Var.f360892J;
        c75.s0 s0Var = this.f361080f;
        if (textView != null) {
            textView.setOnClickListener(new l0(f1Var, s0Var, this.f361081g));
        }
        TextView textView2 = f1Var.f360892J;
        if (textView2 != null) {
            textView2.setText(s0Var.f20431e.getString(R.string.ndl));
        }
        TextView textView3 = f1Var.f360892J;
        if (textView3 != null) {
            textView3.setTextColor(s0Var.f20431e.getColor(R.color.BW_100_Alpha_0_8));
        }
        return oh5.f0.f319900a;
    }
}
