package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import org.json.JSONException;
import wq4.v61;

/* loaded from: classes3.dex */
public final class tc extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431785m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431785m = "Finder.LiveCommentController";
    }

    public static final void N3(tc tcVar, zd2.w1 mode) throws JSONException {
        zd2.q1 q1VarE3 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
        zd2.w1 w1Var = q1VarE3 != null ? q1VarE3.f444008a : null;
        String str = tcVar.f431785m;
        if (mode == w1Var) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "updateCommentConfig but newCommentMode:" + mode + " same with old value", null);
            return;
        }
        zd2.q1 q1VarE32 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
        if (q1VarE32 != null) {
            kotlin.jvm.internal.o.g(mode, "mode");
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "saveDanmakuMode mode:" + mode, null);
            if (zd2.p1.f443978a[mode.ordinal()] == 1) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_MODE_NEW_INT_SYNC, 1);
            } else {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_MODE_NEW_INT_SYNC, 0);
            }
            q1VarE32.f444008a = mode;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "update commentMode baseConfig:" + ((zd2.b2) tcVar.business(zd2.b2.class)).E3(), null);
        xd xdVar = (xd) tcVar.controller(xd.class);
        if (xdVar != null) {
            xdVar.Q3(String.valueOf(mode));
        }
        zd2.q1 q1VarE33 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
        if (q1VarE33 != null) {
            Q3(tcVar, q1VarE33, false, 2, null);
        }
        if (mode == zd2.w1.f444293e) {
            zd2.b2.M3((zd2.b2) tcVar.business(zd2.b2.class), 0, 1, null);
        }
    }

    public static void Q3(tc tcVar, zd2.q1 q1Var, boolean z16, int i16, Object obj) throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.vf vfVar;
        com.tencent.mm.plugin.finder.live.plugin.kn knVar;
        com.tencent.mm.plugin.finder.live.plugin.vf vfVar2;
        com.tencent.mm.plugin.finder.live.plugin.kn knVar2;
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        tcVar.getClass();
        int iOrdinal = q1Var.f444008a.ordinal();
        if (iOrdinal == 0) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (!k4Var.A1() && (knVar = (com.tencent.mm.plugin.finder.live.plugin.kn) tcVar.E3(com.tencent.mm.plugin.finder.live.plugin.kn.class)) != null) {
                knVar.K0(knVar.f106922i);
            }
            if (!k4Var.A1() && (vfVar = (com.tencent.mm.plugin.finder.live.plugin.vf) tcVar.E3(com.tencent.mm.plugin.finder.live.plugin.vf.class)) != null) {
                vfVar.K0(vfVar.f106922i);
            }
            tcVar.O3();
            if (((zd2.b2) tcVar.business(zd2.b2.class)).G3()) {
                xd xdVar = (xd) tcVar.controller(xd.class);
                if (xdVar != null) {
                    xdVar.S3("showCommentDanmaku", z16);
                    return;
                }
                return;
            }
            xd xdVar2 = (xd) tcVar.controller(xd.class);
            if (xdVar2 != null) {
                xdVar2.Q3("updateCommentConfig");
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        md2.k4 k4Var2 = md2.k4.f304092a;
        if (!k4Var2.A1() && (knVar2 = (com.tencent.mm.plugin.finder.live.plugin.kn) tcVar.E3(com.tencent.mm.plugin.finder.live.plugin.kn.class)) != null) {
            knVar2.K0(knVar2.f106922i);
        }
        if (!k4Var2.A1() && (vfVar2 = (com.tencent.mm.plugin.finder.live.plugin.vf) tcVar.E3(com.tencent.mm.plugin.finder.live.plugin.vf.class)) != null) {
            vfVar2.K0(vfVar2.f106922i);
        }
        tcVar.O3();
        if (((zd2.b2) tcVar.business(zd2.b2.class)).G3()) {
            xd xdVar3 = (xd) tcVar.controller(xd.class);
            if (xdVar3 != null) {
                xdVar3.S3("showCommentAndPrivilegeDanmaku", z16);
                return;
            }
            return;
        }
        xd xdVar4 = (xd) tcVar.controller(xd.class);
        if (xdVar4 != null) {
            xdVar4.S3("showCommentDanmaku", z16);
        }
    }

    public final void O3() throws JSONException {
        d62.q qVar;
        if (md2.k4.f304092a.A1()) {
            return;
        }
        d62.q qVar2 = (d62.q) E3(d62.q.class);
        if (qVar2 != null) {
            qVar2.K0(qVar2.f106922i);
        }
        if (((zd2.e0) business(zd2.e0.class)).D3() && ((zd2.b2) business(zd2.b2.class)).D3(I3()) && (qVar = (d62.q) E3(d62.q.class)) != null) {
            qVar.F1(this.f431785m + "_checkBoxVisible");
        }
    }

    public final void P3(String str) throws JSONException {
        zd2.q1 q1Var;
        boolean zI3 = I3();
        boolean zW4 = ((zd2.v0) business(zd2.v0.class)).W4();
        boolean zBooleanValue = ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) business(zd2.b2.class)).f443592n).getValue()).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f431785m, str + " initFloatMsgConfig(" + hashCode() + "),isLandscape:" + zI3 + ",liveStart:" + zW4 + ",CommentConfig:" + ((zd2.b2) business(zd2.b2.class)).E3() + "enablePostPrivilegeFloatMsg:" + ((zd2.b2) business(zd2.b2.class)).G3() + ",customPrivilegeFloatMsgSwitch:" + ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) business(zd2.b2.class)).f443595q).getValue()).booleanValue() + ",enableCommentFloatMsg:" + zBooleanValue + ",customCommentFloatMsgSwitch:" + ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) business(zd2.b2.class)).f443591m).getValue()).booleanValue(), null);
        zd2.q1 q1VarE3 = ((zd2.b2) business(zd2.b2.class)).E3();
        if (q1VarE3 != null) {
            q1VarE3.f444009b = ((zd2.b2) business(zd2.b2.class)).G3() && ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) business(zd2.b2.class)).f443595q).getValue()).booleanValue();
        }
        boolean z16 = zBooleanValue && !((zd2.v0) business(zd2.v0.class)).D4();
        boolean z17 = ((zd2.b2) business(zd2.b2.class)).G3() && ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) business(zd2.b2.class)).f443595q).getValue()).booleanValue();
        if (zI3 && z16) {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_MODE_NEW_INT_SYNC, 1);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objM).intValue();
            zd2.w1 w1Var = iIntValue == 1 ? zd2.w1.f444293e : zd2.w1.f444292d;
            Object objM2 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_RANGE_INT_SYNC, 1);
            kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) objM2).intValue();
            zd2.t1 t1Var = zd2.b2.G.c() ? zd2.t1.f444080d : iIntValue2 != 1 ? iIntValue2 != 2 ? zd2.t1.f444080d : zd2.t1.f444082f : zd2.t1.f444081e;
            Object objM3 = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_TRANS_INT_SYNC, 1);
            kotlin.jvm.internal.o.e(objM3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue3 = ((Integer) objM3).intValue();
            zd2.v1 v1Var = iIntValue3 != 1 ? iIntValue3 != 2 ? zd2.v1.f444266f : zd2.v1.f444264d : zd2.v1.f444265e;
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "initFileCommentConfig landscape danmakuMode:" + iIntValue + ",danmakuRange:" + iIntValue2 + ",danmakuTrans:" + iIntValue3, null);
            q1Var = new zd2.q1(w1Var, z17, new zd2.r1(t1Var, v1Var), new zd2.u1(12000, 0));
        } else {
            q1Var = new zd2.q1(zd2.w1.f444292d, z17, new zd2.r1(zd2.t1.f444080d, zd2.v1.f444264d), new zd2.u1(6500, 0));
        }
        zd2.b2 b2Var = (zd2.b2) business(zd2.b2.class);
        b2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "saveCommentConfigInfo config:" + q1Var, null);
        b2Var.f443601w = q1Var;
        if (zW4) {
            if (zI3) {
                zd2.q1 q1VarE32 = ((zd2.b2) business(zd2.b2.class)).E3();
                if ((q1VarE32 != null ? q1VarE32.f444008a : null) == zd2.w1.f444293e) {
                    ah0.v.T(500L, new gc(this));
                }
            }
            zd2.q1 q1VarE33 = ((zd2.b2) business(zd2.b2.class)).E3();
            if (q1VarE33 != null) {
                q1VarE33.f444009b = ((zd2.b2) business(zd2.b2.class)).G3() && ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) business(zd2.b2.class)).f443595q).getValue()).booleanValue();
            }
            zd2.q1 q1VarE34 = ((zd2.b2) business(zd2.b2.class)).E3();
            if (q1VarE34 != null) {
                Q3(this, q1VarE34, false, 2, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431785m, "activate", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) throws JSONException {
        P3("onLiveStart");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws JSONException {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        if (((zd2.v0) business(zd2.v0.class)).W4()) {
            P3("onViewMount");
        }
        if (md2.k4.f304092a.A1()) {
            return;
        }
        ld2.u.p(this, null, null, new sc(this, null), 3, null);
        ld2.u.p(this, null, null, new kc(this, null), 3, null);
        ld2.u.p(this, null, null, new qc(this, null), 3, null);
        ld2.u.p(this, null, null, new mc(this, null), 3, null);
        ld2.u.p(this, null, null, new oc(this, null), 3, null);
        ld2.u.p(this, null, null, new ic(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
    }
}
