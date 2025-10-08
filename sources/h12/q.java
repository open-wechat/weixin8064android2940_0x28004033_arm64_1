package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f258023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(1);
        this.f258023d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        int iB = aVar.b(it, R.id.e61);
        boolean zA = aVar.a(it, R.id.e5w);
        String string = this.f258023d.getContext().getString(R.string.cpr, Integer.valueOf(iB));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return zA ? string.concat("\u5df2\u8d5e") : string.concat("\u672a\u8d5e");
    }
}
