package pb0;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.dk6;
import wq4.ex3;

@cv4.b(dependencies = {j2.class})
/* loaded from: classes10.dex */
public final class p3 extends bv4.w implements qb0.f0 {
    public void Ba(Context context, Intent intent) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletUtilNewService", "jumpToH5 context:" + context + "is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "jumpToH5", null);
        Intent intent2 = new Intent();
        if (intent != null) {
            intent2.putExtras(intent);
        }
        intent2.putExtra("allow_mix_content_mode", false);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent2, null);
    }

    public void Ca(Context context, ex3 ex3Var) {
        if (context == null || ex3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletUtilNewService", "jumpToLiteApp context:" + context + " or liteAppInfo:" + ex3Var + " is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "jumpToLiteApp", null);
        Bundle bundle = new Bundle();
        if (!x8.K0(ex3Var.f398576d)) {
            bundle.putString("appId", ex3Var.f398576d);
        }
        if (!x8.K0(ex3Var.f398577e)) {
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, ex3Var.f398577e);
        }
        if (!x8.K0(ex3Var.f398578f)) {
            bundle.putString("query", ex3Var.f398578f);
        }
        if (!x8.K0(ex3Var.f398579g)) {
            bundle.putString("minVersion", ex3Var.f398579g);
        }
        bundle.putBoolean("isHalfScreen", ex3Var.f398580h);
        bundle.putDouble("heightPercent", ex3Var.f398581i);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, ex3Var.f398582m);
        bundle.putInt("nextAnimIn", R.anim.ea);
        bundle.putInt("currentAnimOut", R.anim.ed);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(context, bundle, true, false, null);
    }

    public void Fa(String str, String str2, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "jumpToTinyApp username:" + str + " path:" + str2 + " version:" + i16 + " scene:" + i17, null);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        jxVar.f213344i = i16;
        jxVar.f213339d = i17;
        jxVar.f213338c = 0;
        startAppBrandUIFromOuterEvent.e();
    }

    public boolean Ia() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_do_report_screen_page_close_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[doReportScreenShotPageCgi] needCloseReport\uff1a" + zNa, null);
        return zNa;
    }

    public boolean Ka(boolean z16, String str, String str2) {
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24610, "9", "4", str, str2);
        }
        boolean z17 = false;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_page_restore_switch, false);
        if (z16 && zNa) {
            z17 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[openPageRestoreSwitch] result: " + z17 + "\u3001switch\uff1a" + zNa + " \u3001isRestoreCreate:" + z16, null);
        return z17;
    }

    public void aa(String str, LinkedList linkedList, int i16) {
        if (Ia()) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new o3(str, linkedList, i16));
    }

    public int da() {
        ArrayList arrayListW = com.tencent.mm.wallet_core.ui.r1.w();
        int i16 = 1;
        if (arrayListW.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletUtilNewService", "[getAccessibilitySecureStatus] nowUseServiceList.isNullOrEmpty()", null);
            return 1;
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PAY_SAFE_ACCESSIBILITY_SERVICE_SERVER_CONFIG_NEW_STRING_SYNC, null);
        String str = objM instanceof String ? (String) objM : null;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletUtilNewService", "[getAccessibilitySecureStatus] config is null", null);
            return 1;
        }
        dk6 dk6Var = new dk6();
        try {
            Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
            kotlin.jvm.internal.o.f(ISO_8859_1, "ISO_8859_1");
            byte[] bytes = str.getBytes(ISO_8859_1);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            dk6Var.parseFrom(bytes);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[getAccessibilitySecureStatus] getConfig success", null);
            LinkedList linkedList = dk6Var.f397409f;
            if (linkedList == null || linkedList.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletUtilNewService", "[getAccessibilitySecureStatus] config.safe_service_list == null || config.safe_service_list.size() <= 0", null);
                return 1;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = dk6Var.f397409f.iterator();
            while (it.hasNext()) {
                wq4.b1 b1Var = (wq4.b1) it.next();
                String str2 = b1Var != null ? b1Var.f395225d : null;
                if (!(str2 == null || str2.length() == 0)) {
                    arrayList.add(b1Var.f395225d);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[getAccessibilitySecureStatus] add name\uff1a%s", b1Var.f395225d);
                }
            }
            boolean zContainsAll = arrayList.containsAll(arrayListW);
            boolean zP = com.tencent.mm.wallet_core.ui.r1.P(arrayList, arrayListW);
            boolean z16 = !zP;
            if (!zContainsAll) {
                if (zP) {
                    i16 = 2;
                } else if (z16) {
                    i16 = 3;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[getAccessibilitySecureStatus] result: %s\uff0cinWhiteListAll:%s, inWhiteListPart\uff1a%s, inWhiteListNone\uff1a%s, serverlis.size() : %s , nowUseList.size() : %s", Integer.valueOf(i16), Boolean.valueOf(zContainsAll), Boolean.valueOf(zP), Boolean.valueOf(z16), Integer.valueOf(arrayList.size()), Integer.valueOf(arrayListW.size()));
            return i16;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletUtilNewService", "[getAccessibilitySecureStatus] getConfig fail: %s", e16.getLocalizedMessage());
            return 1;
        }
    }

    public boolean fa() {
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        com.tencent.mm.plugin.newtips.model.p pVarGa = jc3.i.ga();
        Pair pairC = pVarGa != null ? pVarGa.c(new nc3.c(56)) : null;
        boolean z16 = (pairC != null ? (com.tencent.mm.plugin.newtips.model.q) pairC.first : null) == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT && pairC.second != null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[hasPersonalPanelBottomSheetRedDot] " + z16, null);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ga() {
        /*
            r4 = this;
            java.lang.Class<j60.p> r0 = j60.p.class
            bv4.m r0 = bv4.n0.c(r0)
            j60.p r0 = (j60.p) r0
            i60.m r0 = (i60.m) r0
            r0.getClass()
            com.tencent.mm.plugin.newtips.model.p r0 = jc3.i.ga()
            r1 = 0
            if (r0 == 0) goto L20
            nc3.c r2 = new nc3.c
            r3 = 57
            r2.<init>(r3)
            android.util.Pair r0 = r0.c(r2)
            goto L21
        L20:
            r0 = r1
        L21:
            if (r0 == 0) goto L28
            java.lang.Object r2 = r0.first
            com.tencent.mm.plugin.newtips.model.q r2 = (com.tencent.mm.plugin.newtips.model.q) r2
            goto L29
        L28:
            r2 = r1
        L29:
            com.tencent.mm.plugin.newtips.model.q r3 = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE
            if (r2 != r3) goto L41
            java.lang.Object r0 = r0.second
            if (r0 == 0) goto L41
            wq4.f96 r0 = (wq4.f96) r0
            if (r0 == 0) goto L38
            java.lang.String r0 = r0.f398895e
            goto L39
        L38:
            r0 = r1
        L39:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L41
            r0 = 1
            goto L42
        L41:
            r0 = 0
        L42:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[hasPersonalSendRedDot] "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.WalletUtilNewService"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pb0.p3.ga():boolean");
    }

    public boolean ma() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_detail_ui_new, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[isLuckyMoneyDetailUINew] switch\uff1a" + zNa + ' ', null);
        return zNa;
    }

    public boolean sa() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_receive_ui_new, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[isLuckyMoneyReceiveUINew] switch\uff1a" + zNa + ' ', null);
        return zNa;
    }

    public boolean ya() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[isPrepareUINew] hardcode\uff1atrue\uff0coriginalSwitch\uff1a" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_prepare_ui_new, false) + ' ', null);
        return true;
    }
}
