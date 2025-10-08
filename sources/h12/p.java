package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f258020d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar) {
        super(1);
        this.f258020d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e5n);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e5l);
        String string = this.f258020d.getContext().getString(R.string.cpq, charSequenceC, charSequenceC2, aVar.c(it, R.id.e7f), charSequenceC3);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
