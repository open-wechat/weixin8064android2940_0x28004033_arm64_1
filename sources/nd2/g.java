package nd2;

import android.view.MenuItem;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes.dex */
public final class g implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f310154d;

    public g(h hVar) {
        this.f310154d = hVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            MenuItem menuItemF = g4Var.f(1, "\u793c\u7269\u6761\u901a\u77e5");
            h hVar = this.f310154d;
            ((h4) menuItemF).f367669y = new e(hVar);
            ((h4) g4Var.f(2, "banner\u901a\u77e5")).f367669y = new f(hVar);
        }
    }
}
