package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r f258026d = new r();

    public r() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.svk);
        CharSequence charSequenceC2 = aVar.c(it, R.id.svj);
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) charSequenceC);
        sb6.append((Object) charSequenceC2);
        return sb6.toString();
    }
}
