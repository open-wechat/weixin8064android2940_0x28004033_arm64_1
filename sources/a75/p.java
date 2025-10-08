package a75;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.x6;
import com.tencent.mm.feature.emoji.qa;
import com.tencent.mm.view.popview.AbstractPopView;
import dq.a1;

/* loaded from: classes10.dex */
public final class p extends b {

    /* renamed from: d, reason: collision with root package name */
    public final Context f1519d;

    /* renamed from: e, reason: collision with root package name */
    public final WindowManager f1520e;

    /* renamed from: f, reason: collision with root package name */
    public View f1521f;

    /* renamed from: g, reason: collision with root package name */
    public AbstractPopView f1522g;

    public p(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f1519d = context;
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f1520e = (WindowManager) systemService;
    }

    @Override // a75.b
    public boolean a(View anchor, Object obj) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!(obj instanceof a1) || !anchor.isEnabled()) {
            return false;
        }
        this.f1521f = anchor;
        d(anchor, obj);
        return true;
    }

    @Override // a75.b
    public void b(View anchor, Object obj) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (kotlin.jvm.internal.o.b(this.f1521f, anchor)) {
            return;
        }
        this.f1521f = anchor;
        d(anchor, obj);
    }

    @Override // a75.b
    public void c() {
        this.f1521f = null;
        AbstractPopView abstractPopView = this.f1522g;
        if (abstractPopView != null) {
            this.f1520e.removeView(abstractPopView);
        }
        this.f1522g = null;
    }

    public final void d(View view, Object obj) {
        if (!(obj instanceof a1) || !view.isEnabled()) {
            AbstractPopView abstractPopView = this.f1522g;
            if (abstractPopView == null) {
                return;
            }
            abstractPopView.setVisibility(8);
            return;
        }
        AbstractPopView abstractPopView2 = this.f1522g;
        WindowManager windowManager = this.f1520e;
        if (abstractPopView2 == null) {
            ((qa) ((x6) n0.c(x6.class))).getClass();
            AbstractPopView abstractPopViewA = l.a(this.f1519d, obj);
            this.f1522g = abstractPopViewA;
            windowManager.addView(abstractPopViewA, abstractPopViewA.getF200345n());
        }
        AbstractPopView abstractPopView3 = this.f1522g;
        if (abstractPopView3 != null) {
            abstractPopView3.setVisibility(0);
        }
        x6 x6Var = (x6) n0.c(x6.class);
        AbstractPopView abstractPopView4 = this.f1522g;
        ((qa) x6Var).getClass();
        l.b(abstractPopView4, obj);
        AbstractPopView abstractPopView5 = this.f1522g;
        if (abstractPopView5 != null) {
            abstractPopView5.d(view);
        }
        AbstractPopView abstractPopView6 = this.f1522g;
        windowManager.updateViewLayout(abstractPopView6, abstractPopView6 != null ? abstractPopView6.getF200345n() : null);
    }
}
