package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l2 f258010d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(l2 l2Var) {
        super(1);
        this.f258010d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f258010d.getContext().getString(R.string.epc, i12.b.f266201d.c(it, R.id.e79));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
