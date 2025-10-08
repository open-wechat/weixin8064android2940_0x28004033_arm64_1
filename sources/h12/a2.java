package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d2 f257975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(d2 d2Var) {
        super(1);
        this.f257975d = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int iB = i12.b.f266201d.b(it, R.id.e76);
        d2 d2Var = this.f257975d;
        if (iB > 0) {
            String string = d2Var.getContext().getString(R.string.er2, Integer.valueOf(iB));
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = d2Var.getContext().getString(R.string.cni);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}
