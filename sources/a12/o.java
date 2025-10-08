package a12;

import com.tencent.mm.plugin.fav.ui.FavSearchUI;
import com.tencent.mm.plugin.fav.ui.b5;
import com.tencent.mm.plugin.fav.ui.c5;
import com.tencent.mm.plugin.fav.ui.widget.FavSearchActionView;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class o implements x {

    /* renamed from: d */
    public final /* synthetic */ FavSearchActionView f486d;

    public o(FavSearchActionView favSearchActionView) {
        this.f486d = favSearchActionView;
    }

    @Override // tw4.t6
    public void a(String str) {
        FavSearchActionView favSearchActionView = this.f486d;
        favSearchActionView.c(favSearchActionView.f95866e.getEditText());
        ((LinkedList) favSearchActionView.f95868g).remove(str);
        favSearchActionView.b();
        q qVar = favSearchActionView.f95870i;
        if (qVar == null) {
            return;
        }
        ((c5) qVar).a(favSearchActionView.f95867f, favSearchActionView.f95869h, favSearchActionView.f95868g, true);
    }

    @Override // tw4.t6
    public void c() {
        q qVar = this.f486d.f95870i;
        if (qVar == null) {
            return;
        }
        c5 c5Var = (c5) qVar;
        c5Var.getClass();
        int i16 = FavSearchUI.P;
        FavSearchUI favSearchUI = c5Var.f94976a;
        if (favSearchUI.R6()) {
            return;
        }
        FavSearchUI.P6(favSearchUI);
    }

    @Override // tw4.t6
    public void d(String str) {
        int i16 = FavSearchActionView.f95864m;
        FavSearchActionView favSearchActionView = this.f486d;
        favSearchActionView.c(str);
        ((c5) favSearchActionView.f95870i).a(favSearchActionView.f95867f, favSearchActionView.f95869h, favSearchActionView.f95868g, false);
    }

    @Override // tw4.t6
    public void f(String str) {
        this.f486d.f95866e.p(str);
        a(str);
    }

    @Override // tw4.t6
    public void g(String str) {
        FavSearchActionView favSearchActionView = this.f486d;
        favSearchActionView.c(favSearchActionView.f95866e.getEditText());
        favSearchActionView.b();
        q qVar = favSearchActionView.f95870i;
        if (qVar == null) {
            return;
        }
        List list = favSearchActionView.f95867f;
        List list2 = favSearchActionView.f95869h;
        List list3 = favSearchActionView.f95868g;
        c5 c5Var = (c5) qVar;
        FavSearchUI favSearchUI = c5Var.f94976a;
        favSearchUI.f94857q.post(new b5(c5Var, list2, list3, list));
        if (str != null) {
            favSearchUI.I = str;
            favSearchUI.G.f440937g = z02.a.a();
            favSearchUI.G.f440941k = System.currentTimeMillis();
        } else {
            favSearchUI.I = "";
        }
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = favSearchUI.f94855o;
        if (cVar != null) {
            String str2 = favSearchUI.I;
            if (str2 != null) {
                cVar.E = str2;
            } else {
                cVar.E = "";
            }
        }
    }

    @Override // tw4.t6
    public void h(String str) {
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
    }
}
