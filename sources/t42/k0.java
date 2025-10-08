package t42;

import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ long f361036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f361037e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361038f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.b f361039g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(f1 f1Var, c75.s0 s0Var, sf2.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f361037e = f1Var;
        this.f361038f = s0Var;
        this.f361039g = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.f361037e, this.f361038f, this.f361039g, continuation);
        k0Var.f361036d = ((Number) obj).longValue();
        return k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k0 k0Var = (k0) create(Long.valueOf(((Number) obj).longValue()), (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long j16 = this.f361036d;
        TextView textView = this.f361037e.f360892J;
        if (textView != null) {
            textView.setText(this.f361038f.f20431e.getString(R.string.ndm, new Long(j16)));
        }
        sf2.b bVar = this.f361039g;
        if (bVar != null) {
            bVar.f355267e = new Long(j16 * 1000);
        }
        return oh5.f0.f319900a;
    }
}
