package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import wd1.g2;

/* loaded from: classes8.dex */
public final class t implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ p5 f429037a;

    /* renamed from: b */
    public final /* synthetic */ wd1.g1 f429038b;

    public t(p5 p5Var, wd1.g1 g1Var) {
        this.f429037a = p5Var;
        this.f429038b = g1Var;
    }

    @Override // e65.e
    public final void a(Object obj) {
        g2 dialogContainer;
        p5 p5Var = this.f429037a;
        if (p5Var == null || (dialogContainer = p5Var.getDialogContainer()) == null) {
            return;
        }
        dialogContainer.c(this.f429038b);
    }
}
