package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s1 f258022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(s1 s1Var) {
        super(1);
        this.f258022d = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        String string = this.f258022d.getContext().getString(R.string.eyp, aVar.c(it, R.id.e7k), aVar.c(it, R.id.e5r));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
