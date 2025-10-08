package ic2;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.y;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements y {

    /* renamed from: d */
    public final /* synthetic */ h f269253d;

    public c(h hVar) {
        this.f269253d = hVar;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        this.f269253d.w().a(i16);
        return true;
    }
}
