package h12;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s1 f258005d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(s1 s1Var) {
        super(1);
        this.f258005d = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        int iB = aVar.b(it, R.id.e5i);
        CharSequence charSequenceC = aVar.c(it, R.id.e5j);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e5h);
        s1 s1Var = this.f258005d;
        if (iB == 1) {
            String string = TextUtils.isEmpty(charSequenceC2) ? s1Var.getContext().getString(R.string.cly, charSequenceC) : s1Var.getContext().getString(R.string.clz, charSequenceC, charSequenceC2);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (iB == 2) {
            String string2 = s1Var.getContext().getString(R.string.clv, charSequenceC);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        if (iB != 100) {
            return "";
        }
        String string3 = s1Var.getContext().getString(R.string.cm0);
        kotlin.jvm.internal.o.d(string3);
        return string3;
    }
}
