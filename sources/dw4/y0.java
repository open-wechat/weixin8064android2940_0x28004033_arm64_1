package dw4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b1 f216920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(b1 b1Var) {
        super(1);
        this.f216920d = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f216920d.getContext().getString(R.string.gty);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
