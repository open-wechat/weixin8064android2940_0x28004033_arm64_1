package aa2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b0 extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final n92.c H;
    public final di5.p I;

    /* renamed from: J, reason: collision with root package name */
    public c0 f2007J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, n92.c pluginAbility, di5.p notifyViewClick) {
        super(context, false, null, 0.6666667f, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(notifyViewClick, "notifyViewClick");
        this.H = pluginAbility;
        this.I = notifyViewClick;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f2007J = new c0(rootView, this.H, new a0(this));
        M(this.f111497e.getDrawable(R.drawable.clh));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        c0 c0Var = this.f2007J;
        if (c0Var == null) {
            kotlin.jvm.internal.o.o("micModeWidget");
            throw null;
        }
        c0Var.h();
        super.F();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() {
        c0 c0Var = this.f2007J;
        if (c0Var == null) {
            kotlin.jvm.internal.o.o("micModeWidget");
            throw null;
        }
        if (c0Var.i()) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
            c0 c0Var2 = this.f2007J;
            if (c0Var2 == null) {
                kotlin.jvm.internal.o.o("micModeWidget");
                throw null;
            }
            Boolean boolValueOf = Boolean.valueOf(c0Var2.f433042r.f197967x);
            c0 c0Var3 = this.f2007J;
            if (c0Var3 == null) {
                kotlin.jvm.internal.o.o("micModeWidget");
                throw null;
            }
            this.I.invoke(boolValueOf, c0Var3.f433045u);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        return l();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dry;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() throws Resources.NotFoundException {
        String string = this.f111497e.getResources().getString(R.string.f47555ml5);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
