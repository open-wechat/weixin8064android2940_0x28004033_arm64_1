package t54;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f361653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f361654e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f361655f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(TextView textView, v vVar, CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.f361653d = textView;
        this.f361654e = vVar;
        this.f361655f = charSequence;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f361653d, this.f361654e, this.f361655f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        TextView textView = this.f361653d;
        if (textView.getTag().equals(this.f361654e.f361659d)) {
            textView.setText(this.f361655f);
        }
        return f0.f319900a;
    }
}
