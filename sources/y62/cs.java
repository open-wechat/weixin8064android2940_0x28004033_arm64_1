package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.jn1;
import wq4.kn1;

/* loaded from: classes.dex */
public final class cs extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public d72.c0 f430396m;

    /* renamed from: n, reason: collision with root package name */
    public kotlinx.coroutines.q2 f430397n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static final View N3(cs csVar) {
        ViewGroup viewGroupQ3 = csVar.Q3();
        if (viewGroupQ3 != null) {
            return viewGroupQ3.findViewById(R.id.rc8);
        }
        return null;
    }

    public static final View O3(cs csVar) {
        ViewGroup viewGroupQ3 = csVar.Q3();
        if (viewGroupQ3 != null) {
            return viewGroupQ3.findViewById(R.id.fjj);
        }
        return null;
    }

    public static final TextView P3(cs csVar) {
        ViewGroup viewGroupQ3 = csVar.Q3();
        if (viewGroupQ3 != null) {
            return (TextView) viewGroupQ3.findViewById(R.id.f41340fl2);
        }
        return null;
    }

    public final ViewGroup Q3() {
        return (ViewGroup) G3(R.id.f41342fl4, R.id.f41341fl3);
    }

    public final void R3() {
        d72.c0 c0Var = this.f430396m;
        if (c0Var != null) {
            c0Var.c(8);
        }
        ViewGroup viewGroupQ3 = Q3();
        if (viewGroupQ3 != null) {
            viewGroupQ3.setOnClickListener(tr.f431845d);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        jn1 jn1Var = new jn1();
        jn1Var.set(0, Long.valueOf(((zd2.x0) business(zd2.x0.class)).f444313m));
        jn1Var.set(1, np2.c.e(B3()));
        qb2.nc.f334695h.e(24, jn1Var, new bs(this, kn1.class), false);
        ViewGroup viewGroupQ3 = Q3();
        if (viewGroupQ3 != null) {
            d72.c0 c0Var = new d72.c0(viewGroupQ3, new ur());
            this.f208505i = new vr(c0Var);
            this.f430396m = c0Var;
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        R3();
        kotlinx.coroutines.q2 q2Var = this.f430397n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        qb2.nc.f334695h.f(24);
        this.f430396m = null;
    }
}
