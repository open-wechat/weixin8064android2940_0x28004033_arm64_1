package nd2;

import android.view.MenuItem;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes.dex */
public final class d2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f310136d;

    public d2(e2 e2Var) {
        this.f310136d = e2Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            MenuItem menuItemF = g4Var.f(1, "\u592a\u597d\u542c\u4e86*1");
            e2 e2Var = this.f310136d;
            ((h4) menuItemF).f367669y = new t1(e2Var);
            ((h4) g4Var.f(2, "\u592a\u597d\u542c\u4e86\u592a\u597d\u542c\u4e86\u592a\u597d\u542c\u4e86*1")).f367669y = new u1(e2Var);
            ((h4) g4Var.f(3, "\u592a\u597d\u542c\u4e86*3")).f367669y = new v1(e2Var);
            ((h4) g4Var.f(4, "\u592a\u597d\u542c\u4e86(5->8)")).f367669y = new w1(e2Var);
            ((h4) g4Var.f(5, "\u592a\u597d\u542c\u4e86(85->94)")).f367669y = new x1(e2Var);
            ((h4) g4Var.f(6, "\u592a\u597d\u542c\u4e86(60->69)")).f367669y = new y1(e2Var);
            ((h4) g4Var.f(7, "\u592a\u597d\u542c\u4e86(100->130)")).f367669y = new z1(e2Var);
            ((h4) g4Var.f(8, "\u592a\u597d\u542c\u4e86(0->100)")).f367669y = new a2(e2Var);
            ((h4) g4Var.f(9, "\u592a\u597d\u542c\u4e86(0->100->130)")).f367669y = new c2(e2Var);
        }
    }
}
