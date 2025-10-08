package y62;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.controller.gamependant.GamePendantContainer;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;
import wq4.lu1;
import wq4.v61;
import wq4.w61;
import wq4.y61;
import wq4.yw3;

/* loaded from: classes3.dex */
public final class k extends d72.b implements d72.e {

    /* renamed from: m */
    public final String f431055m;

    /* renamed from: n */
    public FinderJumpInfo f431056n;

    /* renamed from: o */
    public View f431057o;

    /* renamed from: p */
    public GamePendantContainer f431058p;

    /* renamed from: q */
    public com.tencent.mm.plugin.lite.s f431059q;

    /* renamed from: r */
    public boolean f431060r;

    /* renamed from: s */
    public v61 f431061s;

    /* renamed from: t */
    public lu1 f431062t;

    /* renamed from: u */
    public String f431063u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431055m = "Finder.AnchorGamePendantController";
    }

    public final void N3(Intent intent) throws JSONException {
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0)) : null;
        String str = "checkCloseLive, doAction:" + numValueOf + ", isLiveStarted:" + ((zd2.v0) business(zd2.v0.class)).W4();
        String str2 = this.f431055m;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (numValueOf != null && numValueOf.intValue() == 14) {
            intent.putExtra("KEY_PARAMS_DO_ACTION", 0);
            u uVar = (u) controller(u.class);
            if (uVar != null) {
                uVar.N3();
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 15) {
            String stringExtra = intent.getStringExtra("KEY_PARAMS_DO_ACTION_PARAMS");
            intent.putExtra("KEY_PARAMS_DO_ACTION", 0);
            intent.removeExtra("KEY_PARAMS_DO_ACTION_PARAMS");
            com.tencent.mm.sdk.platformtools.m2.j(str2, "show FullScreenWebView url:" + stringExtra, null);
            if (stringExtra == null || stringExtra.length() == 0) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", stringExtra);
            intent2.putExtra("convertActivityFromTranslucent", true);
            oq4.l.j(B3(), "webview", ".ui.tools.WebViewUI", intent2, null);
        }
    }

    public final void O3(String str, String str2) throws JSONException {
        yw3 lite_app_info;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_name", str);
        jSONObject.put("event_data", str2);
        String string = jSONObject.toString();
        String str3 = this.f431055m;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "invokeLiteApp actionName:frontend/onLiveEvent, query:" + string, null);
        FinderJumpInfo finderJumpInfo = this.f431056n;
        if (finderJumpInfo == null || (lite_app_info = finderJumpInfo.getLite_app_info()) == null) {
            return;
        }
        String string2 = lite_app_info.getString(0);
        if ((string2 == null || string2.length() == 0) || !this.f431060r) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str3, "invokeLiteApp actionName:frontend/onLiveEvent dispatch", null);
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).we(string2)) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).lb(string2, "frontend/onLiveEvent", string);
        } else {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).hb(string2, 10, false, 10L, new h(this, string2, "frontend/onLiveEvent", string));
        }
    }

    public final void P3() throws JSONException {
        O3("micMute", "{\"result\":" + ((zd2.v0) business(zd2.v0.class)).G4 + '}');
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onFloatMode() throws JSONException {
        super.onFloatMode();
        if (this.f431057o != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f431055m, "ANCHOR_SCREEN_CAST_LITEAPP 1", null);
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.N1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        View view = this.f431057o;
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        if (view instanceof WxaLiteAppBaseView) {
            ((WxaLiteAppBaseView) view).g();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() throws JSONException {
        qi0.n nVarM;
        qi0.q qVar;
        View view;
        qi0.n nVarM2;
        super.onLiveEnd();
        if (this.f431057o != null) {
            ei0.v0 v0VarD3 = D3();
            qi0.q qVar2 = (v0VarD3 == null || (nVarM2 = v0VarD3.M()) == null) ? null : nVarM2.f337211g;
            if (qVar2 != null) {
                qVar2.f337222b = new Point(com.tencent.mm.ui.lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.yp), com.tencent.mm.ui.lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.yo));
            }
            ei0.v0 v0VarD32 = D3();
            if (v0VarD32 != null && (nVarM = v0VarD32.M()) != null && (qVar = nVarM.f337211g) != null && (view = qVar.f337221a) != null) {
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    viewGroup.requestDisallowInterceptTouchEvent(false);
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/AnchorGamePendantController", "onLiveEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/AnchorGamePendantController", "onLiveEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            qb2.nc.o0(qb2.nc.f334681a, -1, null, null, null, false, 30, null);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(StateEvent.Name.ERROR_CODE, 0);
        jSONObject.put(StateEvent.Name.MESSAGE, "");
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        O3("liveEnd", string);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) throws JSONException {
        yw3 lite_app_info;
        String string;
        jp1 jp1Var;
        jp1 jp1Var2;
        jp1 jp1Var3;
        jp1 jp1Var4;
        yw3 lite_app_info2;
        yw3 lite_app_info3;
        yw3 lite_app_info4;
        w61 w61Var;
        super.onLiveStart(v61Var);
        this.f431061s = v61Var;
        this.f431056n = (v61Var == null || (w61Var = (w61) v61Var.getCustom(85)) == null) ? null : (FinderJumpInfo) w61Var.getCustom(2);
        x52.nl nlVar = x52.nl.f420402a;
        oh5.g gVar = x52.nl.U3;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue();
        String str = "";
        String str2 = this.f431055m;
        if (iIntValue == 1) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "hardcode FINDER_LIVE_GAME_PENDANT_JUMP_INFO 1", null);
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            yw3 yw3Var = new yw3();
            yw3Var.set(0, "wxalite164e2507fd4448cd0599ab206c3ff653");
            yw3Var.set(1, "pages/home");
            yw3Var.set(2, "");
            finderJumpInfo.setLite_app_info(yw3Var);
            this.f431056n = finderJumpInfo;
        } else if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 2) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "hardcode FINDER_LIVE_GAME_PENDANT_JUMP_INFO 2", null);
            this.f431056n = null;
        }
        StringBuilder sb6 = new StringBuilder("pendantJumpInfo:");
        FinderJumpInfo finderJumpInfo2 = this.f431056n;
        sb6.append(finderJumpInfo2 != null ? Integer.valueOf(finderJumpInfo2.getBusiness_type()) : null);
        sb6.append(", ");
        FinderJumpInfo finderJumpInfo3 = this.f431056n;
        sb6.append(finderJumpInfo3 != null ? Integer.valueOf(finderJumpInfo3.getJumpinfo_type()) : null);
        sb6.append(", ");
        FinderJumpInfo finderJumpInfo4 = this.f431056n;
        sb6.append((finderJumpInfo4 == null || (lite_app_info4 = finderJumpInfo4.getLite_app_info()) == null) ? null : lite_app_info4.getString(0));
        sb6.append(", ");
        FinderJumpInfo finderJumpInfo5 = this.f431056n;
        sb6.append((finderJumpInfo5 == null || (lite_app_info3 = finderJumpInfo5.getLite_app_info()) == null) ? null : lite_app_info3.getString(1));
        sb6.append(", ");
        FinderJumpInfo finderJumpInfo6 = this.f431056n;
        sb6.append((finderJumpInfo6 == null || (lite_app_info2 = finderJumpInfo6.getLite_app_info()) == null) ? null : lite_app_info2.getString(2));
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        FinderJumpInfo finderJumpInfo7 = this.f431056n;
        if (finderJumpInfo7 != null && (lite_app_info = finderJumpInfo7.getLite_app_info()) != null) {
            String string2 = lite_app_info.getString(0);
            if (!(string2 == null || string2.length() == 0)) {
                if (this.f431057o == null) {
                    View viewTa = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ta(com.tencent.mm.sdk.platformtools.a3.f181960a, false, false, null);
                    this.f431057o = viewTa;
                    ((WxaLiteAppBaseView) viewTa).f27580x = true;
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "create lite app view:" + this.f431057o, null);
                }
                View view = this.f431057o;
                if (view != null) {
                    Context context = view.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    GamePendantContainer gamePendantContainer = new GamePendantContainer(context);
                    this.f431058p = gamePendantContainer;
                    gamePendantContainer.addView(view, new FrameLayout.LayoutParams(-1, -1));
                    this.f431059q = new f72.a0(this);
                    StringBuilder sb7 = new StringBuilder("liteAppView:");
                    sb7.append(view.hashCode());
                    sb7.append(", liteAppStore:");
                    com.tencent.mm.plugin.lite.s sVar = this.f431059q;
                    sb7.append(sVar != null ? sVar.hashCode() : 0);
                    com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
                    i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                    Bundle bundle = new Bundle();
                    bundle.putString("appId", string2);
                    bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, lite_app_info.getString(1));
                    String string3 = lite_app_info.getString(2);
                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    String strE = np2.c.e(context2);
                    b32.s1 s1VarB = b32.h.f11556a.b(strE);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("platId", 2);
                    jSONObject.put("nickname", s1VarB != null ? s1VarB.G0() : "");
                    jSONObject.put("headImgUrl", s1VarB != null ? s1VarB.getAvatarUrl() : "");
                    jSONObject.put("finderUsername", strE);
                    jSONObject.put("objectId", ah0.v.t(((zd2.x0) business(zd2.x0.class)).f444313m));
                    jSONObject.put("liveId", ah0.v.t(((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0)));
                    jSONObject.put("startTime", ((zd2.x0) business(zd2.x0.class)).f444317q.getInteger(4));
                    jSONObject.put("gameAppid", ((zd2.x0) business(zd2.x0.class)).f444317q.getString(22));
                    y61 y61Var = ((zd2.v0) business(zd2.v0.class)).f444161i;
                    if (y61Var == null || (string = y61Var.getString(0)) == null) {
                        string = "";
                    }
                    jSONObject.put("lawTips", string);
                    v61 v61Var2 = this.f431061s;
                    jSONObject.put("onlineCnt", (v61Var2 == null || (jp1Var4 = (jp1) v61Var2.getCustom(3)) == null) ? 0 : jp1Var4.getInteger(1));
                    v61 v61Var3 = this.f431061s;
                    jSONObject.put("curParticipantCount", (v61Var3 == null || (jp1Var3 = (jp1) v61Var3.getCustom(3)) == null) ? 0 : jp1Var3.getInteger(10));
                    v61 v61Var4 = this.f431061s;
                    jSONObject.put("likeCnt", (v61Var4 == null || (jp1Var2 = (jp1) v61Var4.getCustom(3)) == null) ? 0L : jp1Var2.getLong(19));
                    v61 v61Var5 = this.f431061s;
                    jSONObject.put("liveHeatValue", (v61Var5 == null || (jp1Var = (jp1) v61Var5.getCustom(3)) == null) ? 0L : jp1Var.getLong(51));
                    jSONObject.put("enableShowHeat", ((zd2.v0) business(zd2.v0.class)).f444145f3 && ((zd2.v0) business(zd2.v0.class)).a4());
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        if (string3 != null) {
                            str = string3;
                        }
                        jSONObject2 = new JSONObject(str);
                    } catch (Throwable unused) {
                    }
                    jSONObject2.put("init_data", jSONObject.toString());
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "initLiteAppData " + jSONObject2, null);
                    String string4 = jSONObject2.toString();
                    kotlin.jvm.internal.o.f(string4, "toString(...)");
                    bundle.putString("query", string4);
                    ((com.tencent.mm.feature.lite.i) g0Var).ke(view, bundle, true, false, this.f431059q, new j(this));
                    ei0.v0 v0VarD3 = D3();
                    qi0.n nVarM = v0VarD3 != null ? v0VarD3.M() : null;
                    if (nVarM != null) {
                        qi0.q qVar = new qi0.q();
                        qVar.f337221a = this.f431058p;
                        qVar.f337223c = 0;
                        qVar.f337222b = new Point(500, 500);
                        qVar.f337224d = Integer.valueOf(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a9e));
                        nVarM.f337211g = qVar;
                    }
                }
            }
        }
        MMActivity mMActivityA3 = A3();
        N3(mMActivityA3 != null ? mMActivityA3.getIntent() : null);
    }

    @Override // d72.e
    public void onNewIntent(Intent intent) throws JSONException {
        N3(intent);
    }

    @Override // d72.e
    public void resume() throws JSONException {
        MMActivity mMActivityA3 = A3();
        N3(mMActivityA3 != null ? mMActivityA3.getIntent() : null);
    }
}
