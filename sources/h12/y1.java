package h12;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f258044d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(d2 d2Var) {
        super(1);
        this.f258044d = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        int iB = aVar.b(it, R.id.e5t);
        int iB2 = aVar.b(it, R.id.e5i);
        d2 d2Var = this.f258044d;
        Activity context = d2Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        if (iB2 == 1) {
            string = context.getString(R.string.clx);
            kotlin.jvm.internal.o.d(string);
        } else if (iB2 != 2) {
            string = "";
        } else {
            string = context.getString(R.string.clu);
            kotlin.jvm.internal.o.d(string);
        }
        String string2 = d2Var.getContext().getString(R.string.ch9, charSequenceC, string, Integer.valueOf(iB));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }
}
