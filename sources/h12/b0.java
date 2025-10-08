package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f257977d = new b0();

    public b0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e5o);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e5p);
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) charSequenceC);
        sb6.append((Object) charSequenceC2);
        sb6.append((Object) charSequenceC3);
        return sb6.toString();
    }
}
