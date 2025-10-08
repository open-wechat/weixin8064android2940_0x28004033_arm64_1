package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l0 f258008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var) {
        super(1);
        this.f258008d = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f258008d.getContext().getString(R.string.jzr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
