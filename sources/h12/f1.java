package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g1 f257993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(g1 g1Var) {
        super(1);
        this.f257993d = g1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        String string = this.f257993d.getContext().getString(R.string.dic, aVar.c(it, R.id.e6b), aVar.c(it, R.id.e6c));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
