package ca1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public class a2 implements p53.b1 {
    @Override // p53.b1
    public CharSequence Q9(Map map, String str, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) throws Resources.NotFoundException {
        if (!rg0.j1.a()) {
            return null;
        }
        if (map == null || map.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaSysTemplateMsgHandler", "values map is null or nil", null);
            return null;
        }
        Context context = (Context) weakReference.get();
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaSysTemplateMsgHandler", "context is null", null);
            return null;
        }
        String str2 = (String) map.get(str + ".title");
        String str3 = (String) map.get(str + ".username");
        int iO = x8.O((String) map.get(str + ".type"), 0);
        int iO2 = x8.O((String) map.get(str + ".wxaapp_type"), 0);
        String str4 = (String) map.get(str + ".path");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".forbids");
        boolean z16 = x8.O((String) map.get(sb6.toString()), 0) == 1;
        String string = bundle != null ? bundle.getString("conv_talker_username") : "";
        int i16 = bundle != null ? bundle.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : 0;
        long j16 = bundle != null ? bundle.getLong("msg_sever_id") : 0L;
        String string2 = bundle != null ? bundle.getString("send_msg_username") : "";
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaSysTemplateMsgHandler", "link title is null or nil", null);
            return null;
        }
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new z1(this, 1, null, str2, str3, str4, string, weakReference, i16, j16, string2, iO, map, bundle, weakReference2), 0, str2.length(), 17);
        if (z16 || iO2 == 2) {
            return spannableString;
        }
        Drawable drawable = context.getResources().getDrawable(iO2 != 1 ? R.raw.spannable_app_brand_link_logo : R.raw.spannable_wxa_game_link_logo);
        drawable.setBounds(0, 0, zc1.m0.a(16), zc1.m0.a(16));
        pe1.b bVar = new pe1.b(drawable, 1);
        SpannableString spannableString2 = new SpannableString("@ ");
        spannableString2.setSpan(bVar, 0, 1, 33);
        return TextUtils.concat(spannableString2, spannableString);
    }
}
