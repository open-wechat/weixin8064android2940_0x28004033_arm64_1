package nd2;

import android.view.MenuItem;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes.dex */
public final class w2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f310250d;

    public w2(x2 x2Var) {
        this.f310250d = x2Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            MenuItem menuItemF = g4Var.f(1, "\u793c\u7269\u5916\u9732\u663e\u793a");
            x2 x2Var = this.f310250d;
            ((h4) menuItemF).f367669y = new n2(x2Var);
            ((h4) g4Var.f(2, "\u793c\u7269\u5916\u9732\u6d88\u5931")).f367669y = new o2(x2Var);
            ((h4) g4Var.f(3, "\u5047\u968f\u673a\u8fde\u9ea6\u6c14\u6ce1")).f367669y = new p2(x2Var);
            ((h4) g4Var.f(4, "\u5047\u63d2\u5f15\u5bfc\u521b\u5efa\u4e0b\u4e00\u4e2a\u9884\u544a\u6c14\u6ce1")).f367669y = new q2(x2Var);
            ((h4) g4Var.f(5, "\u9080\u8bf7\u89c2\u4f17\u4e0a\u9ea6\u5047\u6c14\u6ce1")).f367669y = new r2(x2Var);
            ((h4) g4Var.f(6, "\u76f4\u64ad\u70b9\u8d5e\u6559\u80b2\u534a\u5c4f-\u6e90\u81ea\u6c14\u6ce1")).f367669y = s2.f310232d;
            ((h4) g4Var.f(7, "\u76f4\u64ad\u70b9\u8d5e\u6559\u80b2\u534a\u5c4f-\u6e90\u81ea\u83dc\u5355")).f367669y = t2.f310235d;
            ((h4) g4Var.f(8, "\u76f4\u64ad\u70b9\u8d5e\u5f15\u5bfc\u6c14\u6ce1")).f367669y = u2.f310241d;
            ((h4) g4Var.f(9, "\u76f4\u64ad\u9884\u544a\u5f15\u5bfc\u6c14\u6ce1")).f367669y = v2.f310246d;
            ((h4) g4Var.f(10, "\u5047\u63d2\u70b9\u8d5e\u6d88\u606f")).f367669y = h2.f310164d;
            ((h4) g4Var.f(11, "\u5047\u63d2\u9996\u6b21\u4ec5\u81ea\u5df1\u53ef\u89c1\u8fdb\u573a")).f367669y = i2.f310180d;
            ((h4) g4Var.f(12, "\u793c\u7269\u6389\u843d\u6548\u679c\u6d4b\u8bd5\uff08\u4ec5\u4e3b\u64ad\u7aef\uff09")).f367669y = k2.f310192d;
            ((h4) g4Var.f(13, "\u5047\u63d2\u89c2\u4f17\u5206\u4eab\u5f15\u5bfc\u6c14\u6ce1")).f367669y = l2.f310196d;
            ((h4) g4Var.f(14, "ktv\u9001\u82b1\u663e\u793a")).f367669y = new m2(x2Var);
        }
    }
}
