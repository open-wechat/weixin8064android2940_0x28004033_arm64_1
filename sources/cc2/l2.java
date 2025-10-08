package cc2;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.yw3;

/* loaded from: classes.dex */
public final class l2 extends dc2.g {

    /* renamed from: h */
    public final int f22409h;

    /* renamed from: i */
    public final String f22410i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22409h = helper.H;
        this.f22410i = k() ? "anchorlive.more.grow" : "startlive.more.grow";
    }

    @Override // dc2.e
    public String g() {
        return this.f22410i;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        return ((zd2.v0) p8Var.c(zd2.v0.class)).W != null && ah0.v.y((int) (((zd2.v0) p8Var.c(zd2.v0.class)).P4 ? rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L) : rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L)), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x004b A[PHI: r6
  0x004b: PHI (r6v6 java.lang.String) = (r6v1 java.lang.String), (r6v7 java.lang.String) binds: [B:66:0x0060, B:58:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00a9  */
    @Override // dc2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(cc2.p8 r11, tw4.g4 r12) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.l2.s(cc2.p8, tw4.g4):void");
    }

    @Override // dc2.g
    public int u() {
        return this.f22409h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        FinderJumpInfo finderJumpInfo = ((zd2.v0) p8Var.c(zd2.v0.class)).W;
        yw3 lite_app_info = finderJumpInfo != null ? finderJumpInfo.getLite_app_info() : null;
        String string = lite_app_info != null ? lite_app_info.getString(0) : null;
        String string2 = lite_app_info != null ? lite_app_info.getString(1) : null;
        String string3 = lite_app_info != null ? lite_app_info.getString(2) : null;
        StringBuilder sb6 = new StringBuilder("clickAnchorOpPromotionMiniApp anchorOpPromoteMiniAppInfo hash:");
        FinderJumpInfo finderJumpInfo2 = ((zd2.v0) p8Var.c(zd2.v0.class)).W;
        sb6.append(finderJumpInfo2 != null ? Integer.valueOf(finderJumpInfo2.hashCode()) : null);
        sb6.append(", appId:");
        sb6.append(string);
        sb6.append(", page:");
        sb6.append(string2);
        sb6.append(", query:");
        sb6.append(string3);
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, sb6.toString(), null);
        if (string == null || string.length() == 0) {
            tw4.u7.g(p8Var.f22521d, "\u8bf7\u7a0d\u5019\u91cd\u8bd5");
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("appId", string);
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, string2);
            bundle.putString("query", string3);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(p8Var.f22521d, bundle, true, false, new k2(p8Var));
        }
        if (k()) {
            c7.a(c7.f22139a, 5, 2, null, 4, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 4);
        jSONObject.put("type", 2);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
    }
}
