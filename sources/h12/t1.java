package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u1 f258031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var) {
        super(1);
        this.f258031d = u1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f258031d.getContext().getString(R.string.f0v, i12.b.f266201d.c(it, R.id.e79));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
