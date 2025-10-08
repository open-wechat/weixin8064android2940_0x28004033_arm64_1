package x24;

import android.app.ActivityOptions;
import android.content.Intent;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.plugin.subapp.ui.pluginapp.AddMoreFriendsUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import mh4.l2;
import sb0.e3;
import tb0.u0;

/* loaded from: classes.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Preference f419549d;

    /* renamed from: e */
    public final /* synthetic */ AddMoreFriendsUI f419550e;

    public k(AddMoreFriendsUI addMoreFriendsUI, Preference preference) {
        this.f419550e = addMoreFriendsUI;
        this.f419549d = preference;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zEquals = "find_friends_by_brand_service".equals(this.f419549d.f186190q);
        int i16 = zEquals ? 52 : 51;
        int i17 = zEquals ? 211 : 210;
        ((e3) ((u0) n0.c(u0.class))).getClass();
        Intent intentA = l2.a();
        intentA.putExtra("KRightBtn", true);
        intentA.putExtra("ftsneedkeyboard", true);
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsType", i16);
        intentA.putExtra("ftsbizscene", i17);
        ((e3) ((u0) n0.c(u0.class))).getClass();
        Map mapB = l2.b(i17, true, 0);
        u0 u0Var = (u0) n0.c(u0.class);
        HashMap map = (HashMap) mapB;
        int iD1 = x8.D1((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
        ((e3) u0Var).getClass();
        String strF = l2.f(iD1);
        map.put("sessionId", strF);
        map.put("subSessionId", strF);
        intentA.putExtra("sessionId", strF);
        intentA.putExtra("subSessionId", strF);
        intentA.putExtra("rawUrl", l2.e(mapB, 0));
        boolean zC = oj.C();
        AddMoreFriendsUI addMoreFriendsUI = this.f419550e;
        oq4.l.z(addMoreFriendsUI, intentA, (zC || addMoreFriendsUI.isVASValid()) ? null : ActivityOptions.makeSceneTransitionAnimation(addMoreFriendsUI, new Pair[0]).toBundle());
    }
}
