package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s1 f258019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(s1 s1Var) {
        super(1);
        this.f258019d = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e7k);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e5k);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e61);
        String string = this.f258019d.getContext().getString(R.string.ezx, charSequenceC, charSequenceC2, aVar.c(it, R.id.e7b), charSequenceC3);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
