package a12;

import com.tencent.mm.plugin.fav.ui.n7;
import com.tencent.mm.plugin.fav.ui.q7;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t6;

/* loaded from: classes3.dex */
public final class k0 implements t6 {

    /* renamed from: d */
    public final /* synthetic */ FavTopTagPanel f472d;

    public k0(FavTopTagPanel favTopTagPanel) {
        this.f472d = favTopTagPanel;
    }

    @Override // tw4.t6
    public void a(String str) {
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) {
    }

    @Override // tw4.t6
    public void f(String str) {
    }

    @Override // tw4.t6
    public void g(String str) {
        a0 a0Var;
        FavTopTagPanel favTopTagPanel = this.f472d;
        favTopTagPanel.f95879y0 = favTopTagPanel.f95878x0;
        favTopTagPanel.f95878x0 = str;
        favTopTagPanel.f95875l1 = 1;
        m2.j("MicroMsg.FavTopTagPanel", "[onTagEditTextChange] lastText = " + favTopTagPanel.f95879y0 + ", currText = " + favTopTagPanel.f95878x0 + ", curText = " + str, null);
        if (kotlin.jvm.internal.o.b(favTopTagPanel.f95879y0, str) || (a0Var = favTopTagPanel.S) == null) {
            return;
        }
        m2.j("MicroMsg.FavTopFilter", "[onContentChange] content = " + str, null);
        q7.a(((n7) a0Var).f95617a);
    }

    @Override // tw4.t6
    public void h(String str) {
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
    }
}
