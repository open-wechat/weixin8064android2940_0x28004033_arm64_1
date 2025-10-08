package y62;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.jx3;

/* loaded from: classes3.dex */
public final class te extends d72.b implements d72.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3() {
        String string;
        Object obj = this.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        Object context = view != null ? view.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            pp2.e7 e7Var = (pp2.e7) bv4.n0.c(pp2.e7.class);
            int iHashCode = hashCode();
            String strP3 = P3();
            jx3 jx3Var = ((zd2.x0) business(zd2.x0.class)).f444310g;
            if (jx3Var == null || (string = jx3Var.getString(3)) == null) {
                string = "";
            }
            Window window = activity.getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            ((f12.a2) e7Var).aa(iHashCode, strP3, string, activity, window, ((zd2.x0) business(zd2.x0.class)).f444313m, ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0));
        }
    }

    public final void O3() {
        String string;
        pp2.e7 e7Var = (pp2.e7) bv4.n0.c(pp2.e7.class);
        int iHashCode = hashCode();
        String strP3 = P3();
        jx3 jx3Var = ((zd2.x0) business(zd2.x0.class)).f444310g;
        if (jx3Var == null || (string = jx3Var.getString(3)) == null) {
            string = "";
        }
        ((f12.a2) e7Var).da(iHashCode, strP3, string);
    }

    public final String P3() {
        d72.y yVar = d72.y.f208552a;
        Object obj = this.f208501e;
        int iOrdinal = yVar.c(obj instanceof ViewGroup ? (ViewGroup) obj : null).ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? "UnknownLive" : "Visitor" : "Secondary" : "Anchor";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        N3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        O3();
    }

    @Override // d72.e
    public void pause() {
        O3();
    }

    @Override // d72.e
    public void resume() {
        N3();
    }
}
