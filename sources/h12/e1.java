package h12;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g1 f257990d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(g1 g1Var) {
        super(1);
        this.f257990d = g1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f257990d.getContext().getString(R.string.dfp, ((TextView) it.findViewById(R.id.i_e)).getText().toString());
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
