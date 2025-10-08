package nd2;

import android.view.MenuItem;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes.dex */
public final class u implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f310236d;

    public u(v vVar) {
        this.f310236d = vVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            MenuItem menuItemF = g4Var.f(1, "\u9996\u6b21\u6210\u4e3a\u6700\u5927\u52a9\u529b\u534a\u5c4f");
            v vVar = this.f310236d;
            ((h4) menuItemF).f367669y = new q(vVar);
            ((h4) g4Var.f(2, "\u6700\u5f3a\u52a9\u529b")).f367669y = new r(vVar);
            ((h4) g4Var.f(3, "\u70b9\u4eae\u793c\u7269")).f367669y = new s(vVar);
            ((h4) g4Var.f(4, "\u70b9\u4eae\u6574\u4e2a\u793c\u7269\u5899")).f367669y = new t(vVar);
        }
    }
}
