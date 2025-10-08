package dw4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b1 f216874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b1 b1Var) {
        super(1);
        this.f216874d = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f216874d.getContext().getString(R.string.gtz);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
