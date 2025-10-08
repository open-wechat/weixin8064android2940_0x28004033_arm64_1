package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258033d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context) {
        super(1);
        this.f258033d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        int iB = aVar.b(it, R.id.e5i);
        int iB2 = aVar.b(it, R.id.e5t);
        Context context = this.f258033d;
        if (iB == 1) {
            str = "," + context.getString(R.string.clw);
        } else if (iB != 2) {
            str = "";
        } else {
            str = "," + context.getString(R.string.clt);
        }
        String string = context.getString(R.string.f9n, charSequenceC, str, Integer.valueOf(iB2));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
