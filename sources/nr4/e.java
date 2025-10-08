package nr4;

import android.content.Context;
import android.content.Intent;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.repairer.config.global.RepairerConfigRegisterPostVerifyUrl;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.o7;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt0.w1;
import oq4.k;
import oq4.l;

/* loaded from: classes9.dex */
public class e implements k {

    /* renamed from: d, reason: collision with root package name */
    public static final List f313959d = Arrays.asList("FinderHomeAffinityUI", "FinderLiveSquareNewEntranceUI", "TingFlutterActivity", "TopStoryHomeUI", "NearbyUI", "LiteAppGameTabUI");

    /* renamed from: e, reason: collision with root package name */
    public static final Map f313960e;

    static {
        HashMap map = new HashMap();
        f313960e = map;
        map.put("find_friends_by_qrcode", "scan");
        map.put("find_friends_by_shake", "shake");
        map.put("find_friends_by_look", "topstories");
        map.put("find_friends_by_search", oa.a.SEARCH);
        map.put("find_friends_by_near", "peoplenearby");
        map.put("jd_market_entrance", "shopping");
        map.put("more_tab_game_recommend", "game");
        map.put("app_brand_entrance", "weapp");
        map.put("find_friends_by_finder", "finder");
        map.put("find_friends_by_finder_live_above_look", "finder_live");
        map.put("find_friends_by_finder_live", "finder_live");
        map.put("ip_call_entrance", "wechat_out");
        map.put("find_friends_by_ting", "ting");
        map.put("find_friends_by_ting_play_state", "ting");
    }

    public static void f(String str) {
        String strF;
        StringBuilder sb6 = new StringBuilder();
        try {
            strF = qy1.d.g().f(new RepairerConfigRegisterPostVerifyUrl());
        } catch (nt0.c unused) {
            strF = "https://weixin110.qq.com/security/acct/newreadtemplate?t=literegverify/index";
        }
        sb6.append(strF);
        sb6.append("&scene=%s");
        String string = sb6.toString();
        Object[] objArr = new Object[1];
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = Platform.UNKNOWN;
        }
        objArr[0] = str;
        String str2 = String.format(string, objArr);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        boolean z16;
        Iterator it = f313959d.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (str.contains((String) it.next())) {
                z16 = true;
                break;
            }
        }
        if (!z16 || !w1.C()) {
            return false;
        }
        m2.j("MicroMsg.RegisterPostVerifyInterceptor", "intercept!", null);
        f(null);
        return true;
    }
}
