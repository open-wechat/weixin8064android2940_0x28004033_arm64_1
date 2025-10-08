package um;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f374168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f374169e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f374170f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f374171g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var, x25.m mVar, String str, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f374168d = f0Var;
        this.f374169e = mVar;
        this.f374170f = str;
        this.f374171g = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f374168d, this.f374169e, this.f374170f, this.f374171g, continuation);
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
        f0 f0Var = this.f374168d;
        AppCompatActivity activity = f0Var.getActivity();
        x25.m mVar = this.f374169e;
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.c5m, (ViewGroup) mVar.f419623c, false);
        ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(this.f374170f);
        viewInflate.setOnClickListener(new b0(f0Var, this.f374171g));
        di5.l lVar = mVar.f419622b;
        kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
        lVar.invoke(viewInflate);
        return oh5.f0.f319900a;
    }
}
