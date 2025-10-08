package nd2;

import android.view.MenuItem;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class o implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f310205d;

    public o(p pVar) {
        this.f310205d = pVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            ((h4) g4Var.f(1, "\u5047\u4f17\u7b79\u5361\u7247\uff08\u770bui\u7528\uff09")).f367669y = j.f310182d;
            MenuItem menuItemF = g4Var.f(2, "\u5047\u63d2\u4f17\u7b79\u5b8c\u6210\u6d88\u606f");
            p pVar = this.f310205d;
            ((h4) menuItemF).f367669y = new k(pVar);
            ((h4) g4Var.f(3, "\u5047\u63d2\u4f17\u7b79\u5f00\u59cb\u8bc4\u8bba\u533a\u6d88\u606f")).f367669y = new l(pVar);
            ((h4) g4Var.f(4, "\u5047\u63d2\u4f17\u7b79\u672a\u9001\u6ee1\u8bc4\u8bba\u533a\u6d88\u606f")).f367669y = new m(pVar);
            ((h4) g4Var.f(5, "\u5047\u63d2\u4f17\u7b79\u5df2\u9001\u6ee1\u8bc4\u8bba\u533a\u6d88\u606f")).f367669y = new n(pVar);
        }
    }
}
