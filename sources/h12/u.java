package h12;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public final String a(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(view, R.id.f40975e61);
        String string = aVar.a(view, R.id.e5w) == z16 ? view.getContext().getString(R.string.mhu) : view.getContext().getString(R.string.mhv);
        kotlin.jvm.internal.o.d(string);
        return string + ", " + ((Object) charSequenceC);
    }

    public final String b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return "\u8bc4\u8bba" + ((Object) i12.b.f266201d.c(view, R.id.e5m));
    }

    public final String c(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return "\u8f6c\u53d1" + ((Object) i12.b.f266201d.c(view, R.id.e5u));
    }

    public final String d(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(view, R.id.e7i);
        boolean zA = aVar.a(view, R.id.rku);
        a20 a20Var = a20.f118939a;
        String string = ((Number) ((o32.g) ((oh5.n) a20.N7).getValue()).p()).intValue() == 1 ? zA == z16 ? view.getContext().getString(R.string.ms5) : view.getContext().getString(R.string.ms6) : zA == z16 ? view.getContext().getString(R.string.mh6) : view.getContext().getString(R.string.mh7);
        kotlin.jvm.internal.o.d(string);
        return string + ", " + ((Object) charSequenceC);
    }
}
