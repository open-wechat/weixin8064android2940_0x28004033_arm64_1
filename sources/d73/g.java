package d73;

import android.app.Activity;
import android.net.Uri;
import android.util.Base64;
import bv4.n0;
import bv4.w;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import mq4.r;
import nt0.b2;
import rd5.t0;
import rg0.j1;
import tq4.lf;
import wq4.ft6;
import wq4.gt6;
import wq4.us6;

@cv4.b
/* loaded from: classes7.dex */
public class g extends w implements r {
    public gt6 aa(String str) {
        if (!"gh_f0a92aa7146c".equals(str)) {
            return null;
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_android_revert_payplugin_topmsg, false)) {
            m2.j("MicroMsg.WxPaySevice", "revert payplugin topmsg abtest is open, return null", null);
            return null;
        }
        j1.i();
        String str2 = (String) j1.u().d().m(y2.USERINFO_WALLET_COLLECT_TOPMSG_STRING_SYNC, "");
        gt6 gt6Var = new gt6();
        if (x8.K0(str2)) {
            return null;
        }
        try {
            gt6Var.parseFrom(str2.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
        } catch (Exception e16) {
            m2.s("MicroMsg.WxPaySevice", "parse cacheString exp, " + e16.getLocalizedMessage(), null);
        }
        return gt6Var;
    }

    public String da() {
        String strF = k2.f(a3.f181960a);
        String strFa = null;
        if (x8.K0(strF)) {
            m2.e("MicroMsg.WxPaySevice", "wechat user lang is null", null);
            return null;
        }
        if (b2.X()) {
            if (strF.equalsIgnoreCase("zh_CN")) {
                strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_wechatuser_pay_entry_name_cn, "\u652f\u4ed8\u4e0e\u670d\u52a1", true);
            } else if (strF.equalsIgnoreCase("zh_HK")) {
                strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_wechatuser_pay_entry_name_hk, "\u652f\u4ed8\u8207\u670d\u52d9", true);
            } else if (strF.equalsIgnoreCase("zh_TW")) {
                strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_wechatuser_pay_entry_name_tw, "\u652f\u4ed8\u8207\u670d\u52d9", true);
            } else if (strF.equalsIgnoreCase("en")) {
                strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_wechatuser_pay_entry_name_en, "Pay and Services", true);
            }
            return x8.K0(strFa) ? a3.f181960a.getString(R.string.mtm) : strFa;
        }
        if (strF.equalsIgnoreCase("zh_CN")) {
            return ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_weixinuser_pay_entry_name_cn, "", true);
        }
        if (strF.equalsIgnoreCase("zh_HK")) {
            return ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_weixinuser_pay_entry_name_hk, "", true);
        }
        if (strF.equalsIgnoreCase("zh_TW")) {
            return ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_weixinuser_pay_entry_name_tw, "", true);
        }
        if (!strF.equalsIgnoreCase("en")) {
            return a3.f181960a.getString(R.string.mtm);
        }
        String strFa2 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_weixinuser_pay_entry_name_en, "Pay and Services", true);
        return x8.K0(strFa2) ? a3.f181960a.getString(R.string.mtm) : strFa2;
    }

    public us6 fa(String str) {
        byte[] bArrDecode;
        if (x8.K0(str)) {
            return null;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("native");
        if (x8.K0(queryParameter)) {
            return null;
        }
        m2.j("MicroMsg.WxPaySevice", "hk payurl native param is %s", queryParameter);
        String strReplace = queryParameter.replace(".", "+").replace("_", "/").replace("-", "=");
        m2.j("MicroMsg.WxPaySevice", "hk payurl native param after replace is %s", strReplace);
        try {
            bArrDecode = Base64.decode(strReplace, 0);
        } catch (Exception e16) {
            m2.n("MicroMsg.WxPaySevice", e16, "", new Object[0]);
            bArrDecode = null;
        }
        if (x8.M0(bArrDecode)) {
            m2.j("MicroMsg.WxPaySevice", "hk payurl native param base64decode null", null);
            return null;
        }
        us6 us6Var = new us6();
        try {
            us6Var.parseFrom(bArrDecode);
        } catch (Exception e17) {
            m2.s("MicroMsg.WxPaySevice", "parse nativeInfo exp, " + e17.getLocalizedMessage(), null);
        }
        if (x8.K0(us6Var.f411931d)) {
            m2.j("MicroMsg.WxPaySevice", "attach is null", null);
            return null;
        }
        m2.j("MicroMsg.WxPaySevice", "attach is %s, android supprt version is %s", us6Var.f411931d, Integer.valueOf(us6Var.f411933f));
        if (lf.f366626g >= us6Var.f411933f) {
            return us6Var;
        }
        m2.j("MicroMsg.WxPaySevice", "client version small than min version", null);
        return null;
    }

    public void ga(String str, ft6 ft6Var) {
        gt6 gt6VarAa;
        if (!"gh_f0a92aa7146c".equals(str) || (gt6VarAa = aa(str)) == null || gt6VarAa.f400294e.size() == 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            if (i16 >= gt6VarAa.f400294e.size()) {
                i16 = -1;
                break;
            } else if (((ft6) gt6VarAa.f400294e.get(i16)).f399372d.equals(ft6Var.f399372d)) {
                break;
            } else {
                i16++;
            }
        }
        m2.j("MicroMsg.WxPaySevice", "remove pay plugin top msg, index is %s", Integer.valueOf(i16));
        if (i16 != -1) {
            gt6VarAa.f400294e.remove(i16);
        }
        String str2 = "";
        if (gt6VarAa.f400294e.size() == 0) {
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_COLLECT_TOPMSG_STRING_SYNC, "");
            return;
        }
        try {
            str2 = new String(gt6VarAa.toByteArray(), KindaConfigCacheStg.SAVE_CHARSET);
        } catch (IOException e16) {
            m2.e("MicroMsg.WxPaySevice", "save dataString exp, " + e16.getLocalizedMessage(), null);
        }
        j1.i();
        j1.u().d().x(y2.USERINFO_WALLET_COLLECT_TOPMSG_STRING_SYNC, str2);
    }

    public void ma(Activity activity, int i16, int i17) {
        m2.j("MicroMsg.WxPaySevice", "reportLocation %s %s", Integer.valueOf(i16), Integer.valueOf(i17));
        ((t0) t0.f344539d).i(new e(this, i16, i17), "wxpay_report_location");
    }
}
