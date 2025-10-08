package wa0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import java.net.URLEncoder;
import java.util.HashMap;
import mh4.e3;
import mh4.l2;
import org.json.JSONObject;
import rg0.j1;
import tq4.lf;
import vn.w0;

@cv4.b
/* loaded from: classes.dex */
public class h0 extends bv4.w implements xa0.g0 {

    /* renamed from: d */
    public boolean f390058d = false;

    /* renamed from: e */
    public boolean f390059e = false;

    public void Ba(Context context, int i16, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("key_forceEnterTabCategory", 20002);
        bundle.putBoolean("key_is_jump_tab_find_when_back", true);
        bundle.putBoolean("key_isfromfinderseelater", true);
        wu0.g gVar = o94.u.f317452a;
        o94.u.u(context, i16, bundle, "", new HashMap());
    }

    public CharSequence aa(Context context, String str, String str2, int i16, xa0.f0 f0Var, int i17) throws Resources.NotFoundException {
        if (!str.contains(str2)) {
            return str;
        }
        String[] strArrSplit = str.split(str2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int iOrdinal = f0Var.ordinal();
        int i18 = iOrdinal != 1 ? iOrdinal != 2 ? R.raw.top_story_wow_heart_normal : R.raw.top_story_wow_heart_heavy : R.drawable.d4a;
        for (int i19 = 0; i19 < strArrSplit.length; i19++) {
            spannableStringBuilder.append((CharSequence) strArrSplit[i19]);
            if (i19 != strArrSplit.length - 1 || (i19 == strArrSplit.length - 1 && str.endsWith(str2))) {
                Drawable drawableE = gk.e(context, i18, i17);
                drawableE.setBounds(0, 0, i16, i16);
                y45.n nVar = new y45.n(drawableE, 1);
                SpannableString spannableString = new SpannableString("#");
                spannableString.setSpan(nVar, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
        }
        return spannableStringBuilder;
    }

    public boolean da() {
        return fa(false, -1);
    }

    public boolean fa(boolean z16, int i16) {
        if (this.f390058d) {
            return true;
        }
        if (z16) {
            m2.j("MicroMsg.TopStoryUIService", "Check tab count %d", Integer.valueOf(i16));
            return i16 >= 2;
        }
        String strIa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ia("clicfg_appmsg_friendseenlist_card", LiteAppCenter.FRAMEWORK_TYPE_NONE);
        m2.j("MicroMsg.TopStoryUIService", "Expt val for %s is %s", "clicfg_appmsg_friendseenlist_card", strIa);
        return "2".equals(strIa);
    }

    public void ga(int i16, int i17, Context context) {
        e3.c("", 0, 0, i16);
        String strF = l2.f(i16);
        HashMap map = new HashMap();
        try {
            map.put("topStoryScene", String.valueOf(21));
            map.put("deviceName", URLEncoder.encode(lf.f366623d, "utf8"));
            map.put("deviceBrand", URLEncoder.encode(Build.BRAND, "utf8"));
            map.put("deviceModel", URLEncoder.encode(w0.m(), "utf8"));
            try {
                map.put("from", URLEncoder.encode(context.getString(R.string.jzs), "utf8"));
                map.put("uin", j1.b().j());
                map.put("timeZone", URLEncoder.encode("" + x8.j0(), "utf8"));
                map.put("ostype", vn.q.f384896e);
                map.put("subScene", "" + i17);
                map.put("extInfo", ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().y());
                map.put("needCameraIcon", "0");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
        ((d1) ((mh4.w0) n0.c(mh4.w0.class))).ma(context, i16, "", strF, true, map, context.getResources().getString(R.string.k09), context.getResources().getColor(R.color.BW_93), true);
    }

    public boolean ma() {
        boolean zD = ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().D();
        m2.j("MicroMsg.TopStoryUIService", "[isShowTopStoryEntrance] show:%s ", Boolean.valueOf(zD));
        return zD;
    }

    public void sa(long j16, String str, JSONObject jSONObject) {
        StringBuilder sb6 = new StringBuilder("[TopStoryLiteApp]notifyLiteAppJSEvent, liteAppUuid: ");
        sb6.append(j16);
        sb6.append(", funcName: ");
        sb6.append(str);
        sb6.append(", paramsJson: ");
        sb6.append(jSONObject == null ? "" : jSONObject.toString());
        m2.j("MicroMsg.TopStoryUIService", sb6.toString(), null);
        try {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Ad(j16, str, jSONObject);
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStoryUIService", e16, "notifyLiteAppJSEvent", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00a4  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ya(android.content.Context r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wa0.h0.ya(android.content.Context, java.lang.String):void");
    }
}
