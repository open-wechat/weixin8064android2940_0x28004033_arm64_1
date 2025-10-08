package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x1 f258035d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(x1 x1Var) {
        super(1);
        this.f258035d = x1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f258035d.getContext().getString(R.string.f2u, i12.b.f266201d.c(it, R.id.e5o));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
