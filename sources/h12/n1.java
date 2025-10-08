package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s1 f258016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(s1 s1Var) {
        super(1);
        this.f258016d = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        String string = this.f258016d.getContext().getString(R.string.ezc, aVar.c(it, R.id.e7k), aVar.c(it, R.id.e5k));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
