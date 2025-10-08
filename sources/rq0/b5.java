package rq0;

import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b5 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f347800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f347801e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(c5 c5Var, int i16, Continuation continuation) {
        super(1, continuation);
        this.f347800d = c5Var;
        this.f347801e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new b5(this.f347800d, this.f347801e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b5 b5Var = (b5) create((Continuation) obj);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        uq0.k kVar = this.f347800d.f347828p0.f357926c;
        if (kVar.isShowing() && kVar.b().isEnabled()) {
            ProgressBar progressBar = (ProgressBar) ((oh5.n) kVar.f374766g).getValue();
            int i16 = this.f347801e;
            progressBar.setProgress(i16);
            TextView textView = (TextView) ((oh5.n) kVar.f374767h).getValue();
            String strR = is4.a.r(kVar.getContext(), R.string.nz6);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
            String str = String.format(strR, Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            textView.setText(str);
        }
        return oh5.f0.f319900a;
    }
}
