package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s1 f258013d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(s1 s1Var) {
        super(1);
        this.f258013d = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e61);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e5o);
        boolean zA = aVar.a(it, R.id.e60);
        boolean zA2 = aVar.a(it, R.id.e5z);
        int iB = aVar.b(it, R.id.e73);
        s1 s1Var = this.f258013d;
        String string = iB != 2 ? iB != 4 ? iB != 9 ? "" : s1Var.getContext().getString(R.string.eld) : s1Var.getContext().getString(R.string.ele) : s1Var.getContext().getString(R.string.elb);
        kotlin.jvm.internal.o.d(string);
        if (zA) {
            string = s1Var.getContext().getString(R.string.f8k) + string;
        }
        String string2 = s1Var.getContext().getString(zA2 ? R.string.ci7 : R.string.ci6);
        kotlin.jvm.internal.o.d(string2);
        String string3 = s1Var.getContext().getString(R.string.ez8, string, string2, charSequenceC, charSequenceC2);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        return string3;
    }
}
