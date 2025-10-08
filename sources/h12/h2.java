package h12;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l2 f257998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(l2 l2Var) {
        super(1);
        this.f257998d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e7f);
        boolean zJ0 = x8.J0(charSequenceC2);
        l2 l2Var = this.f257998d;
        if (zJ0) {
            String string = l2Var.getContext().getString(R.string.epo, charSequenceC);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        String string2 = l2Var.getContext().getString(R.string.epn, charSequenceC, charSequenceC2);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }
}
