package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258046d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context) {
        super(1);
        this.f258046d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e6l);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e6k);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e6j);
        int iB = aVar.b(it, R.id.e6m);
        StringBuilder sb6 = new StringBuilder();
        boolean zJ0 = x8.J0(charSequenceC);
        Context context = this.f258046d;
        if (!zJ0) {
            sb6.append(context.getString(R.string.dyp));
            sb6.append(charSequenceC);
            sb6.append(" ");
        }
        sb6.append(charSequenceC2);
        if (!x8.J0(charSequenceC3)) {
            sb6.append(" ");
            sb6.append(context.getString(R.string.dtr, charSequenceC3));
        }
        if (iB > 0) {
            sb6.append(" ");
            sb6.append(context.getString(R.string.dtt, Integer.valueOf(iB)));
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
