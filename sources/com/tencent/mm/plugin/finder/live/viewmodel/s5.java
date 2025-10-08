package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.MMActivity;
import dz0.na;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;
import pp2.qa;
import wq4.hu1;
import wq4.oj1;

/* loaded from: classes.dex */
public final class s5 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f110944m;

    /* renamed from: n, reason: collision with root package name */
    public View f110945n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f110946o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f110947p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f110944m = "FinderLivePostGroupVisibilityUIC";
        this.f110947p = true;
    }

    public static final void N3(s5 s5Var, int i16) {
        s5Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 63L, jSONObject.toString(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void P3(com.tencent.mm.plugin.finder.live.viewmodel.s5 r11, zd2.q6 r12, wq4.hu1 r13, int r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.s5.P3(com.tencent.mm.plugin.finder.live.viewmodel.s5, zd2.q6, wq4.hu1, int, java.lang.Object):void");
    }

    public static void Q3(s5 s5Var, zd2.q6 q6Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            q6Var = (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) s5Var.business(zd2.z0.class)).f444372s).getValue();
        }
        s5Var.getClass();
        P3(s5Var, q6Var, null, 2, null);
    }

    public final void O3(hu1 hu1Var) {
        oj1 oj1Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "visibilityGroup click, firstShow:" + this.f110947p + '!', null);
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null) {
            na naVar = (na) bv4.n0.c(na.class);
            Intent intent = new Intent();
            intent.putExtra("KEY_PARAMS_FIRST_ENTER_WHITE_LIST", this.f110947p);
            boolean z16 = this.f110947p;
            if (z16) {
                this.f110947p = !z16;
            }
            zd2.q6 q6Var = (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444372s).getValue();
            if (q6Var != null) {
                q6Var.c(intent);
            }
            intent.putExtra("KEY_PARAMS_WHITE_LIST_CHATROOM_ID", ((zd2.v0) business(zd2.v0.class)).f444243w5);
            intent.putExtra("KEY_PARAMS_MAX_ROOM_COUNT", ((zd2.x0) business(zd2.x0.class)).M3() ? ((zd2.g2) business(zd2.g2.class)).f443788g : ((zd2.v0) business(zd2.v0.class)).f444164i4);
            intent.putExtra("KEY_PARAMS_MAX_USER_COUNT", ((zd2.x0) business(zd2.x0.class)).M3() ? ((zd2.g2) business(zd2.g2.class)).f443790i : ((zd2.v0) business(zd2.v0.class)).f444169j4);
            zd2.q6 q6Var2 = (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444372s).getValue();
            boolean z17 = false;
            intent.putExtra("KEY_PARAMS_IS_NOTICE_PAY_LIVE", q6Var2 != null ? q6Var2.f444041n : false);
            tb2.e liveRoomData = getStore().getLiveRoomData();
            if (liveRoomData != null && (oj1Var = ((zd2.f2) liveRoomData.a(zd2.f2.class)).f443767g) != null) {
                z17 = oj1Var.getBoolean(10);
            }
            intent.putExtra("KEY_PARAMS_IS_SUPER_FANS_CLUB", z17);
            zd2.q6 q6Var3 = (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444372s).getValue();
            intent.putExtra("KEY_PARAMS_FREE_OF_CHARGE_FLAG", q6Var3 != null ? Integer.valueOf(q6Var3.f444039l) : null);
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.T1(hu1Var) || k4Var.Y1(hu1Var)) {
                intent.putExtra("KEY_PARAMS_LIVE_CHARGE_HIDE", true);
            }
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
            intent.setClass(mMActivityA3, (Class) ((oh5.n) zp2.v0.f446731l).getValue());
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1001);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(mMActivityA3, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveVisitorWhiteListUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
    }

    public final void R3(zd2.q6 whiteSlice, TextView descTv) throws Resources.NotFoundException {
        String string;
        kotlin.jvm.internal.o.g(whiteSlice, "whiteSlice");
        kotlin.jvm.internal.o.g(descTv, "descTv");
        if (whiteSlice.d()) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d3d);
            kotlin.jvm.internal.o.d(string);
        } else {
            if (whiteSlice.f444033f == 1) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ea7);
                kotlin.jvm.internal.o.d(string);
            } else if (whiteSlice.e()) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eh6);
                kotlin.jvm.internal.o.d(string);
            } else if (ah0.v.y(whiteSlice.f444032e, 7)) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ehc);
                kotlin.jvm.internal.o.d(string);
            } else if (whiteSlice.f444033f == 1) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ea7);
                kotlin.jvm.internal.o.d(string);
            } else {
                int i16 = whiteSlice.f444032e;
                if (i16 == 8) {
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f47752eh4);
                    kotlin.jvm.internal.o.d(string);
                } else {
                    if (i16 == 16) {
                        string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lvo);
                        kotlin.jvm.internal.o.d(string);
                    } else {
                        if (ah0.v.y(i16, 8) && ah0.v.y(whiteSlice.f444032e, 16)) {
                            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lvv);
                            kotlin.jvm.internal.o.d(string);
                        } else {
                            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eha);
                            kotlin.jvm.internal.o.d(string);
                        }
                    }
                }
            }
        }
        descTv.setText(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a0  */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.util.ArrayList] */
    @Override // d72.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r23, int r24, android.content.Intent r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.s5.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new m5(this, null), 3, null);
        ld2.u.p(this, null, null, new o5(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f110945n = null;
        this.f110946o = null;
    }
}
