package a53;

import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.i1;
import qo4.w1;
import tw4.h4;
import tw4.s4;

/* loaded from: classes3.dex */
public final class c implements s4 {

    /* renamed from: a */
    public final /* synthetic */ w1 f1228a;

    /* renamed from: b */
    public final /* synthetic */ k f1229b;

    public c(w1 w1Var, k kVar) {
        this.f1228a = w1Var;
        this.f1229b = kVar;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        if (menuItem instanceof h4) {
            i1 i1Var = this.f1229b.f1241d;
            kotlin.jvm.internal.o.d(i1Var);
            ((com.tencent.mm.pluginsdk.forward.m) this.f1228a).Ia(i1Var, (h4) menuItem);
        }
    }
}
