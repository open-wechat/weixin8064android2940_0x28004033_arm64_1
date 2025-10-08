package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d2 f258047d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(d2 d2Var) {
        super(1);
        this.f258047d = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int iB = i12.b.f266201d.b(it, R.id.e76);
        d2 d2Var = this.f258047d;
        if (iB > 0) {
            String string = d2Var.getContext().getString(R.string.er2, Integer.valueOf(iB));
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = d2Var.getContext().getString(R.string.ep_);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}
