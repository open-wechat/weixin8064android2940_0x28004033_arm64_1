package q03;

import android.os.Bundle;
import bv4.n0;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i40.d0;
import i40.g0;
import org.json.JSONObject;
import zh1.h0;

/* loaded from: classes8.dex */
public class j extends h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
        if (ballInfo == null) {
            m2.s("LiteAppFloatBallHelper", "ballInfo is null", null);
            return;
        }
        Bundle bundle = ballInfo.G;
        d0 d0Var = new d0();
        d0Var.f266620a = bundle.getString("appId");
        d0Var.f266621b = bundle.getString(WxaLiteAppInfo.KEY_PAGE);
        String string = bundle.getString("query");
        d0Var.f266622c = string != null ? new JSONObject(string).toString() : null;
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.FLOAT;
        liteAppReferrerInfo.sceneId = bundle.getString("appId");
        String string2 = bundle.getString(WxaLiteAppInfo.KEY_EXTRA_DATA);
        liteAppReferrerInfo.extraData = string2 != null ? new JSONObject(string2) : null;
        d0Var.f266644y = liteAppReferrerInfo;
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("key_enter_from_float_ball", true);
        bundle2.putBoolean("key_enter_with_animation", true);
        bundle2.putInt("key_enter_group_type", ballInfo.f87636f);
        d0Var.f266626g = bundle2;
        d0Var.f266634o = R.anim.f34573p;
        d0Var.f266635p = R.anim.f34573p;
        d0Var.f266645z = 180;
        d0Var.B = 2;
        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).de(a3.f181960a, d0Var, new f());
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
        if (ballInfo == null) {
            m2.s("LiteAppFloatBallHelper", "ballInfo is null", null);
            return;
        }
        Bundle bundle = ballInfo.G;
        LiteAppCenter.releaseKeepAlive(bundle.getString("appId"), bundle.getString(WxaLiteAppInfo.KEY_PAGE), bundle.getString("query"), 2);
        m2.j("LiteAppFloatBallHelper", "float ball remove, so release keepalive", null);
    }
}
