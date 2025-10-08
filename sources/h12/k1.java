package h12;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s1 f258009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(s1 s1Var) {
        super(1);
        this.f258009d = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e6r);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e6_);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e6p);
        boolean zIsEmpty = TextUtils.isEmpty(charSequenceC2);
        s1 s1Var = this.f258009d;
        if (zIsEmpty) {
            String string = s1Var.getContext().getString(R.string.e00, charSequenceC, charSequenceC3);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = s1Var.getContext().getString(R.string.e0h, charSequenceC, charSequenceC2, charSequenceC3);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}
