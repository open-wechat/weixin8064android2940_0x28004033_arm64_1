package y62;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class dd implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ di5.l f430448d;

    /* renamed from: e */
    public final /* synthetic */ qb2.fd f430449e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.vf f430450f;

    /* renamed from: g */
    public final /* synthetic */ View f430451g;

    /* renamed from: h */
    public final /* synthetic */ LiveRoomControllerStore f430452h;

    /* renamed from: i */
    public final /* synthetic */ xd f430453i;

    /* renamed from: m */
    public final /* synthetic */ View f430454m;

    public dd(di5.l lVar, qb2.fd fdVar, com.tencent.mm.plugin.finder.live.plugin.vf vfVar, View view, LiveRoomControllerStore liveRoomControllerStore, xd xdVar, View view2) {
        this.f430448d = lVar;
        this.f430449e = fdVar;
        this.f430450f = vfVar;
        this.f430451g = view;
        this.f430452h = liveRoomControllerStore;
        this.f430453i = xdVar;
        this.f430454m = view2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        qb2.fd msg = this.f430449e;
        if (itemId != 163) {
            di5.l lVar = this.f430448d;
            if (itemId == 165) {
                lVar.invoke(Integer.valueOf(menuItem.getItemId()));
                int iA = zd2.b2.G.a(msg.o());
                String strC = msg.C();
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).mc(0, 3, iA, strC != null ? strC : "");
            } else if (itemId != 166) {
                com.tencent.mm.plugin.finder.view.op opVar = com.tencent.mm.plugin.finder.view.op.f124776a;
                Context context = this.f430451g.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                tb2.e liveRoomData = this.f430452h.getLiveRoomData();
                com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f430453i.f208501e;
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
                opVar.d(2, context, liveRoomData, k0Var != null ? k0Var.getViewScope() : null, this.f430454m, this.f430450f, menuItem, i16, this.f430449e);
            } else {
                lVar.invoke(Integer.valueOf(menuItem.getItemId()));
                int iA2 = zd2.b2.G.a(msg.o());
                String strC2 = msg.C();
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).mc(0, 7, iA2, strC2 != null ? strC2 : "");
            }
        } else {
            com.tencent.mm.plugin.finder.live.plugin.vf commentPlugin = this.f430450f;
            kotlin.jvm.internal.o.g(commentPlugin, "commentPlugin");
            kotlin.jvm.internal.o.g(msg, "msg");
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_MEMBERS_PROFILE_USERNAME", msg.a());
            bundle.putInt("PARAM_MEMBERS_PROFILE_SOURCE_TYPE", 2);
            bundle.putString("PARAM_MEMBERS_PROFILE_MESSAGE_ID", msg.t());
            bundle.putLong("PARAM_MEMBERS_PROFILE_MESSAGE_SEQ", msg.l());
            commentPlugin.f108687p.statusChange(aj0.b.f3794p1, bundle);
        }
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
    }
}
