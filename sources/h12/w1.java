package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x1 f258038d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x1 x1Var) {
        super(1);
        this.f258038d = x1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e61);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e5o);
        int iB = aVar.b(it, R.id.e5i);
        int iB2 = aVar.b(it, R.id.e73);
        f fVar = f.f257991a;
        x1 x1Var = this.f258038d;
        CharSequence charSequenceB = fVar.b(x1Var.getContext(), iB);
        CharSequence charSequenceE = fVar.e(x1Var.getContext(), iB2);
        if (((String) charSequenceE).length() == 0) {
            return "";
        }
        String string = x1Var.getContext().getString(R.string.ci6);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = x1Var.getContext().getString(R.string.f2e, charSequenceC, charSequenceE, charSequenceB, string, charSequenceC2, charSequenceC3);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }
}
