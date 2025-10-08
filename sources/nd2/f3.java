package nd2;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import tw4.g4;
import tw4.h4;
import tw4.o4;
import wq4.th1;

/* loaded from: classes.dex */
public final class f3 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f310153d;

    public f3(g3 g3Var) {
        this.f310153d = g3Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            MenuItem menuItemF = g4Var.f(1, "\u65b0\u80cc\u5305\u793c\u7269");
            g3 g3Var = this.f310153d;
            ((h4) menuItemF).f367669y = new y2(g3Var);
            ((h4) g4Var.f(2, "\u80cc\u5305\u793c\u7269\u5feb\u5931\u6548")).f367669y = new z2(g3Var);
            ((h4) g4Var.f(3, "\u4e00\u952e\u9001\u793c\u6c14\u6ce1")).f367669y = new a3(g3Var);
            th1 th1Var = new th1();
            FinderContact finderContact = new FinderContact();
            finderContact.setNickname("\u6d4b\u8bd5");
            th1Var.set(0, finderContact);
            ((h4) g4Var.f(4, "\u8d5e\u76f4\u64ad\u6d88\u606f")).f367669y = new b3(g3Var, th1Var);
            ((h4) g4Var.f(5, "\u5173\u6ce8\u76f4\u64ad\u6d88\u606f")).f367669y = new c3(g3Var, th1Var);
            ((h4) g4Var.f(6, "\u5206\u4eab\u76f4\u64ad\u6d88\u606f")).f367669y = new d3(g3Var, th1Var);
            ((h4) g4Var.f(7, "\u9884\u7ea6\u76f4\u64ad\u6d88\u606f")).f367669y = new e3(g3Var, th1Var);
        }
    }
}
