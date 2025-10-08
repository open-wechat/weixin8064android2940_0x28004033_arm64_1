package lb2;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.x;
import com.tencent.mm.ui.widget.dialog.i1;
import md2.k4;

/* loaded from: classes.dex */
public final class f implements x {

    /* renamed from: d */
    public final /* synthetic */ k f297354d;

    public f(k kVar) {
        this.f297354d = kVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (k4.f304092a.A1()) {
            k kVar = this.f297354d;
            kVar.f297367h = ((jb2.d) kVar.f297366g.get(i16)).f279032d;
            ((i1) ((oh5.n) kVar.f297369m).getValue()).u();
        }
    }
}
