package cc2;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import dz0.qa;

/* loaded from: classes.dex */
public final class l6 extends com.tencent.mm.ui.widget.dialog.i1 {

    /* renamed from: h2 */
    public com.tencent.mm.ui.widget.dialog.y0 f22416h2;

    /* renamed from: i2 */
    public Object f22417i2;

    public l6(Context context, int i16, boolean z16) {
        super(context, i16, z16);
        this.f198459g.setOnDismissListener(new j6(this));
    }

    @Override // com.tencent.mm.ui.widget.dialog.i1
    public void p(com.tencent.mm.ui.widget.dialog.y0 y0Var) {
        this.f22416h2 = y0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.i1
    public void u() {
        ViewTreeObserver viewTreeObserver;
        super.u();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMMBottomSheet", "start openPanel", null);
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).Ta(this);
        View view = this.Q;
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new k6(this));
    }
}
