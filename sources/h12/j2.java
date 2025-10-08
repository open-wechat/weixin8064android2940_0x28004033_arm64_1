package h12;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l2 f258006d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(l2 l2Var) {
        super(1);
        this.f258006d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e5k);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e75);
        CharSequence charSequenceC4 = aVar.c(it, R.id.e77);
        CharSequence charSequenceC5 = aVar.c(it, R.id.e7f);
        boolean zJ0 = x8.J0(charSequenceC4);
        l2 l2Var = this.f258006d;
        if (zJ0 || x8.J0(charSequenceC5)) {
            string = x8.J0(charSequenceC2) ? l2Var.getContext().getString(R.string.ep7, charSequenceC, charSequenceC3) : l2Var.getContext().getString(R.string.ep6, charSequenceC, charSequenceC3, charSequenceC2);
            kotlin.jvm.internal.o.d(string);
        } else {
            string = x8.J0(charSequenceC2) ? l2Var.getContext().getString(R.string.ep5, charSequenceC, charSequenceC3, charSequenceC5, charSequenceC4) : l2Var.getContext().getString(R.string.ep4, charSequenceC, charSequenceC3, charSequenceC2, charSequenceC5, charSequenceC4);
            kotlin.jvm.internal.o.d(string);
        }
        return string;
    }
}
