package p64;

import android.view.View;

/* loaded from: classes4.dex */
public abstract class f1 {
    public static final String a() {
        String strK = rg0.j1.b().k();
        kotlin.jvm.internal.o.f(strK, "getUserName(...)");
        return strK;
    }

    public static void b(View view, long j16, View.OnClickListener onClickListener, di5.a aVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = 300;
        }
        long j17 = j16;
        View.OnClickListener onClickListener2 = (i16 & 2) != 0 ? null : onClickListener;
        di5.a aVar2 = (i16 & 4) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(view, "<this>");
        view.setOnClickListener(new e1(view, j17, onClickListener2, aVar2));
    }
}
