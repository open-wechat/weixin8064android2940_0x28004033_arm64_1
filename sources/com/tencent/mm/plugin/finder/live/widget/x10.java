package com.tencent.mm.plugin.finder.live.widget;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import java.util.ArrayList;
import wq4.fv6;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class x10 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f113587d;

    public x10(k20 k20Var) {
        this.f113587d = k20Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        com.tencent.mm.protobuf.g byteString;
        ViewGroup viewGroup;
        View view2;
        com.tencent.mm.protobuf.g byteString2;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$resetBottomSheet$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k20 k20Var = this.f113587d;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = k20Var.f112264c;
        ok1 ok1Var = ((zd2.v0) iVar.P0(zd2.v0.class)).C2;
        if (ok1Var != null) {
            if (ok1Var.getInteger(10) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "teamup_gift_reddot is 0", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "gameTeamInfo?.reddot_id is %s", ok1Var.getString(12));
                if (!TextUtils.isEmpty(ok1Var.getString(12)) && (str = k20Var.M) != null && wk5.i0.o(str, ok1Var.getString(12), false, 2, null)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "reddot_id is removed", null);
                } else if (TextUtils.isEmpty(ok1Var.getString(12))) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "reddot_id is empty", null);
                } else {
                    k20Var.M = ok1Var.getString(12);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GAME_TEAM_GIFT_REDDOT_ID_STRING_SYNC, ok1Var.getString(12));
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "doFinderLiveGetTeamupGiftPrepare", null);
                    new g32.t3(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, ok1Var.getString(12)).j().K(c10.f111388a);
                }
            }
        }
        FrameLayout frameLayout = k20Var.f112280s;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ok1 ok1Var2 = ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).C2;
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).rd(k20Var.i(ok1Var2 != null ? ok1Var2.getInteger(10) : 0, 20));
        com.tencent.mm.plugin.finder.live.plugin.i iVar2 = k20Var.f112264c;
        ok1 ok1Var3 = ((zd2.v0) iVar2.P0(zd2.v0.class)).C2;
        if (ok1Var3 != null) {
            if (ok1Var3.getInteger(8) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "goMiniApp teamup_gift_status is 0", null);
            } else if (((fv6) ok1Var3.getCustom(11)) == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "goMiniApp teamup_gift_jump_info is null", null);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - k20Var.Q < 200) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "don't click again in 200ms", null);
                } else {
                    k20Var.Q = jCurrentTimeMillis;
                    String string3 = com.tencent.mm.sdk.platformtools.x8.r0().toString();
                    j11.w0 w0Var = new j11.w0();
                    fv6 fv6Var = (fv6) ok1Var3.getCustom(11);
                    String strI = "";
                    if (fv6Var == null || (string = fv6Var.getString(0)) == null) {
                        string = "";
                    }
                    w0Var.f275952b = string;
                    fv6 fv6Var2 = (fv6) ok1Var3.getCustom(11);
                    if (fv6Var2 == null || (string2 = fv6Var2.getString(1)) == null) {
                        string2 = "";
                    }
                    w0Var.f275960f = string2;
                    o00 o00Var = new o00();
                    fv6 fv6Var3 = (fv6) ok1Var3.getCustom(11);
                    if (fv6Var3 != null && (byteString2 = fv6Var3.getByteString(3)) != null) {
                        strI = byteString2.i();
                    }
                    o00Var.f112656d = strI;
                    w0Var.f275965i = o00Var;
                    w0Var.f275967k = 1177;
                    fv6 fv6Var4 = (fv6) ok1Var3.getCustom(11);
                    w0Var.f275954c = fv6Var4 != null ? fv6Var4.getInteger(2) : 0;
                    md2.k4 k4Var = md2.k4.f304092a;
                    if (k4Var.v0() != 0) {
                        w0Var.f275954c = k4Var.v0();
                    }
                    w0Var.f275968l = ":" + ((zd2.x0) iVar2.P0(zd2.x0.class)).f444317q.getLong(0) + ':' + ((zd2.v0) iVar2.P0(zd2.v0.class)).f444185n + "::" + ((zd2.v0) iVar2.P0(zd2.v0.class)).f444144f2 + ':' + string3 + ':' + ((zd2.v0) iVar2.P0(zd2.v0.class)).E3 + ':' + ((zd2.v0) iVar2.P0(zd2.v0.class)).T2;
                    com.tencent.mm.ui.widget.dialog.v1 v1Var = k20Var.f112276o;
                    int width = -1;
                    int height = (v1Var == null || (view2 = v1Var.f198618f) == null) ? -1 : view2.getHeight();
                    com.tencent.mm.ui.widget.dialog.v1 v1Var2 = k20Var.f112276o;
                    if (v1Var2 != null && (viewGroup = v1Var2.B) != null) {
                        width = viewGroup.getWidth();
                    }
                    int i16 = width;
                    h21.z1 z1Var = h21.z1.f258425e;
                    ViewGroup viewGroup2 = k20Var.f112262a;
                    w0Var.G = new HalfScreenConfig(true, height, z1Var, true, new HalfScreenConfig.BackgroundShapeConfig(is4.a.f(viewGroup2.getContext(), R.dimen.f36490c9), true, true, false, false, 24, null), false, new HalfScreenConfig.CloseWhenClickEmptyAreaConfig(viewGroup2.getContext().getClass().getName(), iVar2.v0() ? z1Var : h21.z1.f258424d), h21.a2.f258102f, false, false, null, h21.f2.f258170e, false, true, null, false, 0, null, 0, height, i16, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -9976800, 2047, null);
                    w0Var.K = new f10(k20Var);
                    StringBuilder sb6 = new StringBuilder("appId:");
                    fv6 fv6Var5 = (fv6) ok1Var3.getCustom(11);
                    sb6.append(fv6Var5 != null ? fv6Var5.getString(0) : null);
                    sb6.append(", path:");
                    fv6 fv6Var6 = (fv6) ok1Var3.getCustom(11);
                    sb6.append(fv6Var6 != null ? fv6Var6.getString(1) : null);
                    sb6.append(", extraData:");
                    fv6 fv6Var7 = (fv6) ok1Var3.getCustom(11);
                    sb6.append((fv6Var7 == null || (byteString = fv6Var7.getByteString(3)) == null) ? null : byteString.i());
                    sb6.append(", version:");
                    fv6 fv6Var8 = (fv6) ok1Var3.getCustom(11);
                    sb6.append(fv6Var8 != null ? Integer.valueOf(fv6Var8.getInteger(2)) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
                    Object[] objArr = new Object[1];
                    j11.p0 p0Var = w0Var.f275965i;
                    objArr[0] = p0Var != null ? p0Var.toString() : null;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "open half openHalfScreenMiniProgram nativeExtraData:%s", objArr);
                    ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(viewGroup2.getContext(), w0Var);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "open half openHalfScreenMiniProgram by launchCommon2", null);
                    k20Var.N = w0Var;
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$resetBottomSheet$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
