package com.tencent.mm.wallet_core.ui;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.x2;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.MyKeyboardWindow;
import dl.jx;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import nt0.kc;
import nt0.z9;
import org.json.JSONObject;
import r53.i3;
import tq4.tf;
import wq4.fl4;
import wq4.gc0;

/* loaded from: classes10.dex */
public abstract class r1 {

    /* renamed from: a */
    public static final Pattern f200865a = Pattern.compile("((?:(http|https|Http|Https):\\/\\/(?:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,64}(?:\\:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,25})?\\@)?)?((?:(?:[a-zA-Z0-9][a-zA-Z0-9\\-\\_]{0,64}\\.)+(?:(?:aero|arpa|asia|a[cdefgilmnoqrstuwxz])|(?:biz|b[abdefghijmnorstvwyz])|(?:cat|com|coop|c[acdfghiklmnoruvxyz])|d[ejkmoz]|(?:edu|e[cegrstu])|f[ijkmor]|(?:gov|g[abdefghilmnpqrstuwy])|h[kmnrtu]|(?:info|int|i[delmnoqrst])|(?:jobs|j[emop])|k[eghimnrwyz]|l[abcikrstuvy]|(?:mil|mobi|museum|m[acdeghklmnopqrstuvwxyz])|(?:name|net|n[acefgilopruz])|(?:org|om)|(?:pro|p[aefghklmnrstwy])|qa|r[eouw]|s[abcdeghijklmnortuvyz]|(?:tel|travel|t[cdfghjklmnoprtvwz])|u[agkmsyz]|v[aceginu]|w[fs]|y[etu]|z[amw]))|(?:(?:25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(?:25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(?:25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(?:25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9])))(?:\\:\\d{1,5})?)(\\/(?:(?:[a-zA-Z0-9\\;\\/\\?\\:\\@\\&\\=\\#\\~\\-\\.\\+\\!\\*\\'\\(\\)\\,\\_])|(?:\\%[a-fA-F0-9]{2}))*)?");

    /* renamed from: b */
    public static SimpleDateFormat f200866b;

    static {
        new LinkedHashMap(0, 0.75f, true);
        f200866b = null;
    }

    public static String A(String str) {
        if (x8.K0(str)) {
            return str;
        }
        String str2 = "";
        for (int i16 = 0; i16 < str.length() - 1; i16++) {
            str2 = str2 + "*";
        }
        return str2 + str.substring(str.length() - 1, str.length());
    }

    public static void A0(Context context, String str, o1 o1Var) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        if (x8.K0(str)) {
            str = context.getString(R.string.l0g);
        }
        r1Var.g(str);
        r1Var.l(new d1(o1Var));
        r1Var.n(context.getString(R.string.ke6));
        r1Var.o();
    }

    public static m1 B(rn0.q qVar) {
        String strS = nt0.w1.s();
        if (!x8.L0(qVar.B1)) {
            Iterator it = ((ArrayList) qVar.B1).iterator();
            while (it.hasNext()) {
                String[] strArrSplit = ((String) it.next()).split(",");
                if (strArrSplit.length == 4 && strArrSplit[0].equals(strS)) {
                    m1 m1Var = new m1(1, x8.O(strArrSplit[1], -1), x8.O(strArrSplit[2], -1), x8.O(strArrSplit[3], -1));
                    m1Var.f200850c = strS;
                    return m1Var;
                }
            }
        }
        if (!x8.L0(qVar.C1)) {
            Iterator it5 = ((ArrayList) qVar.C1).iterator();
            while (it5.hasNext()) {
                String[] strArrSplit2 = ((String) it5.next()).split(",");
                if (strArrSplit2.length == 3 && strArrSplit2[0].equals(strS)) {
                    m1 m1Var2 = new m1(2, x8.O(strArrSplit2[2], -1), x8.U(strArrSplit2[1], -1L));
                    m1Var2.f200850c = strS;
                    return m1Var2;
                }
            }
        }
        return new m1(3);
    }

    public static o3 B0(Activity activity, String str, String str2, String str3, com.tencent.mm.wallet_core.model.q qVar) {
        o3 o3Var = new o3(activity, 1, 3);
        o3Var.m(activity.getString(R.string.t6), activity.getString(R.string.i9));
        z0 z0Var = new z0(o3Var, qVar);
        a1 a1Var = new a1(o3Var, qVar);
        o3Var.D = z0Var;
        o3Var.E = a1Var;
        View viewInflate = View.inflate(activity, R.layout.d52, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.p_v);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(str);
        o3Var.r(viewInflate);
        View viewInflate2 = View.inflate(activity, R.layout.d51, null);
        TextView textView2 = (TextView) viewInflate2.findViewById(R.id.p_u);
        oj.o0(textView2.getPaint(), 0.8f);
        y0(textView2, str2, 0, str2.length(), new a0((z) new b1(activity, str3), true), activity);
        o3Var.j(viewInflate2);
        o3Var.A();
        return o3Var;
    }

    public static String C(String str, String str2) {
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null) {
            return "";
        }
        String strF0 = d3VarN.F0();
        if (!x8.K0(strF0)) {
            return strF0;
        }
        if (d3.E4(str)) {
            String strS0 = d3VarN.S0();
            if (!x8.K0(strS0)) {
                return strS0;
            }
            ((nt0.t1) ((ao1.e) bv4.n0.c(ao1.e.class))).getClass();
            List listM = nt0.s1.m(str);
            ((nt0.t1) ((ao1.e) bv4.n0.c(ao1.e.class))).getClass();
            String strI = nt0.s1.i(listM, 5, str);
            if (!x8.K0(strI)) {
                return strI;
            }
        } else {
            if (d3.E4(str2)) {
                String strI0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(str2).I0(str);
                if (!x8.K0(strI0)) {
                    return strI0;
                }
            }
            String strK2 = d3VarN.k2();
            if (!x8.K0(strK2)) {
                return strK2;
            }
        }
        return "";
    }

    public static o3 C0(Context context, String str, String str2, String str3, o1 o1Var) {
        o3 o3Var = new o3(context, 2, 3);
        o3Var.w(str3);
        View viewInflate = View.inflate(context, R.layout.d52, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.p_v);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(str);
        o3Var.r(viewInflate);
        View viewInflate2 = View.inflate(context, R.layout.d51, null);
        TextView textView2 = (TextView) viewInflate2.findViewById(R.id.p_u);
        oj.o0(textView2.getPaint(), 0.8f);
        textView2.setText(str2);
        o3Var.j(viewInflate2);
        o3Var.F = new c1(o1Var, o3Var);
        o3Var.A();
        return o3Var;
    }

    public static String D() {
        return Long.toString((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_use_safe_time, 0) == 0 ? kc.c() : kc.a()) / 1000);
    }

    public static String D0(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int length = str.length() / 4;
        int i16 = 0;
        while (i16 < length + 1) {
            int i17 = i16 + 1;
            int iMin = Math.min(i17 * 4, str.length());
            int i18 = i16 * 4;
            sb6.append(a(str.substring(i18, iMin), ""));
            if (iMin - i18 == 4) {
                for (int i19 = 0; i19 < 4; i19++) {
                    sb6.append(" ");
                }
            }
            i16 = i17;
        }
        return sb6.toString();
    }

    public static String E(long j16) {
        if (j16 > 0) {
            return "+" + o(j16 / 100.0d);
        }
        return "" + o(j16 / 100.0d);
    }

    public static void E0(MMActivity mMActivity, String str) {
        Intent intent = new Intent();
        intent.putExtra("BaseScanUI_select_scan_mode", 7);
        intent.putExtra("bank_card_owner", str);
        oq4.l.j(mMActivity, "scanner", ".ui.ScanCardUI", intent, null);
    }

    public static String F() {
        rg0.j1.b().c();
        return nt0.w1.s();
    }

    public static String F0(String str, int i16) {
        int length;
        if (x8.K0(str)) {
            return str;
        }
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i17 >= str.length()) {
                length = 0;
                break;
            }
            i18 = str.charAt(i17) <= '\u007f' ? i18 + 1 : i18 + 2;
            if (i18 >= i16) {
                length = i17 + 1;
                break;
            }
            i17++;
        }
        if (length > str.length()) {
            length = str.length();
        }
        try {
            int iOffsetByCodePoints = str.offsetByCodePoints(0, str.codePointCount(0, length));
            if (iOffsetByCodePoints >= str.length() || iOffsetByCodePoints <= 0) {
                return str;
            }
            return str.substring(0, iOffsetByCodePoints) + "...";
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletBaseUtil ", e16, "", new Object[0]);
            return str;
        }
    }

    public static String G(int i16) {
        switch (i16) {
            case 0:
            default:
                return "fonts/WeChatSansSS-Medium.ttf";
            case 1:
                return "fonts/WeChatSansSS-Bold.ttf";
            case 2:
                return "fonts/WeChatSansSS-Light.ttf";
            case 3:
                return "fonts/WeChatSansSS-Regular.ttf";
            case 4:
                return "fonts/WeChatSansStd-Medium.ttf";
            case 5:
                return "fonts/WeChatSansStd-Bold.ttf";
            case 6:
                return "fonts/WeChatSansStd-Light.ttf";
            case 7:
                return "fonts/WeChatSansStd-Regular.ttf";
        }
    }

    public static long G0(double d16) {
        return Math.round(d16 * 100.0d);
    }

    public static Typeface H(Context context, int i16) {
        if (i16 == 8) {
            return Typeface.DEFAULT;
        }
        try {
            return Typeface.createFromAsset(context.getAssets(), G(i16));
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletBaseUtil ", "getWalletTypeface() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            return Typeface.DEFAULT;
        }
    }

    public static r4 I() {
        return r4.H("wc_pay_device_config");
    }

    public static String J(String str) {
        if (x8.K0(str) || str.length() <= 14) {
            return str;
        }
        return str.substring(0, 14) + "...";
    }

    public static String K(String str, int i16) {
        if (x8.K0(str) || str.length() <= i16) {
            return str;
        }
        return str.substring(0, i16) + "...";
    }

    public static int L(String str) {
        if (x8.K0(str) || str.length() < 2) {
            m2.s("MicroMsg.WalletBaseUtil ", "illegal reqkey: %s", str);
            return 0;
        }
        m2.s("MicroMsg.WalletBaseUtil ", "invalid abtest value", null);
        return 0;
    }

    public static void M(Context context, String str) {
        y0 y0Var = new y0(context);
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.l0g);
        }
        tw4.e1.s(context, str, "", y0Var);
    }

    public static void N(String str) {
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.l0g);
        }
        co.a.makeText(a3.f181960a, str, 1).show();
    }

    public static void O(Context context, String str) {
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.l0g);
        }
        tw4.e1.s(context, str, "", new l1());
    }

    public static boolean P(ArrayList arrayList, ArrayList arrayList2) {
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (arrayList.contains(str)) {
                m2.j("MicroMsg.WalletBaseUtil ", "[hasStringSection] contain element\uff1a%s", str);
                return true;
            }
        }
        return false;
    }

    public static void Q(View view, MyKeyboardWindow myKeyboardWindow) {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_revert_mykeyboard_ontouch, false);
        if (!zNa) {
            myKeyboardWindow.setSecureOnTouchCallback();
        }
        boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_revert_password_edittext_event_v2, false);
        if (!zNa2) {
            myKeyboardWindow.setUseEditTextEventMode(view);
        }
        boolean zNa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_keyboard_delegate_mode, false);
        myKeyboardWindow.setUseKeyboardWindowDelegateMode(zNa3);
        m2.j("MicroMsg.WalletBaseUtil ", "[initSecureConfig] ignoreSetOnTouch : %s , ignoreEditTextEvent : %s\uff0cisOpenKeyboardWindowDelegate: %s", Boolean.valueOf(zNa), Boolean.valueOf(zNa2), Boolean.valueOf(zNa3));
    }

    public static boolean R() {
        return ((Integer) rg0.j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue() == 8;
    }

    public static boolean S() {
        com.tencent.mm.booter.s sVar = ((vg0.c) rg0.j1.p().a()).f381494g;
        if (sVar != null && x8.j1(sVar.c(".com.tencent.mm.debug.kinda_secure_page_flag"), 0) == 1) {
            m2.j("MicroMsg.WalletBaseUtil ", "secure switch true, because debugger", null);
            return true;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_kinda_secure_page_flag, 1);
        m2.j("MicroMsg.WalletBaseUtil ", "secure switch enableValue: %s", Integer.valueOf(iSa));
        return iSa == 1;
    }

    public static boolean T(String str) {
        return f200865a.matcher(str).matches();
    }

    public static void U(Context context, String str, String str2, boolean z16, boolean z17) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        linkedList.add(context.getString(R.string.kh2));
        linkedList2.add(0);
        if (str != null && z17) {
            linkedList.add(context.getString(R.string.kh1));
            linkedList2.add(1);
        }
        if (z16 && !x8.K0(str2)) {
            linkedList.add(context.getString(R.string.kh3, str2));
            linkedList2.add(2);
            linkedList.add(context.getString(R.string.kh4, str2));
            linkedList2.add(3);
        }
        tw4.e1.c(context, "", linkedList, linkedList2, "", new e1(context, str));
    }

    public static void V(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", str);
        intent.putExtra("finish_direct", true);
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
    }

    public static void W(Context context, Intent intent) {
        Intent intent2 = new Intent();
        if (intent != null) {
            intent2.putExtras(intent);
        }
        intent2.putExtra("allow_mix_content_mode", false);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent2, null);
    }

    public static void X(Context context, Intent intent, int i16) {
        Intent intent2 = new Intent();
        if (intent != null) {
            intent2.putExtras(intent);
        }
        intent2.putExtra("allow_mix_content_mode", false);
        oq4.l.n(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent2, i16);
    }

    public static void Y(Context context, String str, boolean z16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", z16);
        intent.putExtra("allow_mix_content_mode", false);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public static void Z(Context context, String str, boolean z16, int i16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", z16);
        intent.putExtra("allow_mix_content_mode", false);
        oq4.l.n(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, i16);
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        while (i16 < str.length()) {
            int i17 = i16 + 1;
            sb6.append(str.substring(i16, i17));
            if (i16 != str.length() - 1) {
                sb6.append(str2);
            }
            i16 = i17;
        }
        return sb6.toString();
    }

    public static void a0(Context context, String str, boolean z16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", z16);
        intent.putExtra(x2.f199149r, true);
        intent.putExtra("allow_mix_content_mode", false);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public static void b(WalletFormView[] walletFormViewArr, int i16) {
        if (walletFormViewArr == null || walletFormViewArr.length == 0) {
            return;
        }
        int iMax = 0;
        for (WalletFormView walletFormView : walletFormViewArr) {
            iMax = Math.max(iMax, (int) walletFormView.getTitleMeasuredWidth());
        }
        if (iMax > 0) {
            int i17 = iMax + i16;
            m2.j("MicroMsg.WalletBaseUtil ", "adjust max width: %s", Integer.valueOf(i17));
            for (WalletFormView walletFormView2 : walletFormViewArr) {
                walletFormView2.setTitleWidth(i17);
            }
        }
    }

    public static void b0(Context context, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("pay_channel", 1);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public static void c(q1... q1VarArr) {
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new z9(new f1(q1VarArr), null));
    }

    public static void c0(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        intent.putExtra("force_get_contact", true);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public static void d(TextView textView) {
        oj.o0(textView.getPaint(), 0.8f);
    }

    public static void d0(String str, String str2, int i16, int i17) {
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

    public static int e(String str) {
        if ("1".equals(str)) {
            return 0;
        }
        if ("2".equals(str)) {
            return 4;
        }
        if ("3".equals(str)) {
            return 12;
        }
        if ("4".equals(str)) {
            return 2;
        }
        if ("5".equals(str)) {
            return 8;
        }
        if ("6".equals(str)) {
            return 14;
        }
        if ("7".equals(str)) {
            return 16;
        }
        return "8".equals(str) ? 10 : -1;
    }

    public static void e0(String str, String str2, int i16, int i17, j11.z0 z0Var) {
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = str;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        w0Var.f275960f = str2;
        w0Var.f275956d = i16;
        w0Var.f275967k = i17;
        w0Var.f275954c = 0;
        w0Var.K = z0Var;
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(a3.f181960a, w0Var);
    }

    public static long f(int i16) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i16 / 10000, ((i16 % 10000) / 100) - 1, i16 % 100);
        return calendar.getTimeInMillis();
    }

    public static void f0(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (nt0.b2.H(str)) {
            V(context, str);
        } else {
            c0(context, str);
        }
    }

    public static void g(Context context, String str) {
        if (x8.K0(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str));
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/wallet_core/ui/WalletBaseUtil", "dial", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/wallet_core/ui/WalletBaseUtil", "dial", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static String g0(String str) {
        if (str == null || str.length() <= 8) {
            return str;
        }
        int length = str.length();
        return str.substring(0, length - 8) + "****" + str.substring(length - 4);
    }

    public static String h(String str, int i16) {
        return K(z(str), i16);
    }

    public static String h0(String str) {
        if (str == null || str.length() < 1) {
            return "";
        }
        String strSubstring = str.substring(1, str.length());
        str.substring(0, 1);
        return "*" + strSubstring;
    }

    public static BigDecimal i(String str, String str2, int i16, RoundingMode roundingMode) {
        try {
            return new BigDecimal(x8.F(str, 0.0d) == 0.0d ? "0" : str.trim()).divide(new BigDecimal(str2.trim()), i16, roundingMode);
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletBaseUtil ", e16, "", new Object[0]);
            return new BigDecimal(0);
        }
    }

    public static String i0(String str) {
        if (str == null || str.length() < 2) {
            return h0(str);
        }
        return "**" + str.substring(str.length() - 1, str.length());
    }

    public static double j(String str, String str2, int i16, RoundingMode roundingMode) {
        return i(str, str2, i16, roundingMode).doubleValue();
    }

    public static BigDecimal j0(String str, String str2, int i16, RoundingMode roundingMode) {
        try {
            double dF = x8.F(str, 0.0d);
            double dF2 = x8.F(str2, 0.0d);
            String strTrim = "0";
            BigDecimal bigDecimal = new BigDecimal(dF == 0.0d ? "0" : str.trim());
            if (dF2 != 0.0d) {
                strTrim = str2.trim();
            }
            return bigDecimal.multiply(new BigDecimal(strTrim)).setScale(i16, roundingMode);
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletBaseUtil ", e16, "", new Object[0]);
            return new BigDecimal(0);
        }
    }

    public static void k(View view, int i16) {
        View view2 = (View) view.getParent();
        view2.post(new k1(view, i16, view2));
    }

    public static int k0(String str, String str2) {
        return j0(str, str2, 0, RoundingMode.HALF_UP).intValue();
    }

    public static String l(String str) {
        return ("CNY".equals(str) || "1".equals(str) || x8.K0(str)) ? "\u00a5" : str;
    }

    public static long l0(String str, String str2) {
        return j0(str, str2, 0, RoundingMode.HALF_UP).longValue();
    }

    public static String m(double d16) {
        return n(d16, "");
    }

    public static boolean m0(JSONObject jSONObject, String str) {
        return "1".equals(jSONObject.optString(str, "0"));
    }

    public static String n(double d16, String str) {
        if ("CNY".equals(str)) {
            return String.format("\u00a5%.2f", Double.valueOf(d16));
        }
        if ("ZAR".equals(str)) {
            return String.format("R%.2f", Double.valueOf(d16));
        }
        if ("1".equals(str) || x8.K0(str)) {
            return String.format(com.tencent.mm.wallet_core.model.c2.b().concat("%.2f"), Double.valueOf(d16));
        }
        return String.format(str + "%.2f", Double.valueOf(d16));
    }

    public static int n0(String str) throws NumberFormatException {
        long j16 = Long.parseLong(str.substring(2), 16);
        return Color.argb((int) ((j16 >> 24) & 255), (int) ((j16 >> 16) & 255), (int) ((j16 >> 8) & 255), (int) (j16 & 255));
    }

    public static String o(double d16) {
        return String.format("%.2f", Double.valueOf(d16));
    }

    public static fl4 o0(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        fl4 fl4Var = new fl4();
        fl4Var.f399148d = jSONObject.optInt("is_show_notice", 0);
        fl4Var.f399150f = jSONObject.optString("left_icon", "");
        fl4Var.f399151g = jSONObject.optString("jump_url", "");
        fl4Var.f399149e = jSONObject.optString("wording", "");
        fl4Var.f399152h = jSONObject.optString("notice_id", "");
        return fl4Var;
    }

    public static String p(int i16) {
        if (f200866b == null) {
            f200866b = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        }
        return f200866b.format(new Date(i16 * 1000));
    }

    public static void p0(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public static String q(int i16, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
        long j16 = i16 * 1000;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(j16);
        return gregorianCalendar.get(1) == gregorianCalendar2.get(1) ? simpleDateFormat.format(new Date(j16)) : simpleDateFormat2.format(new Date(j16));
    }

    public static void q0(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        for (int size = arrayList.size() - 1; size > 0; size--) {
            p0((Bitmap) arrayList.remove(size));
        }
    }

    public static String r(String str, long j16) {
        return DateFormat.format(str, j16).toString();
    }

    public static void r0(View view, MyKeyboardWindow myKeyboardWindow) {
        if (myKeyboardWindow != null) {
            myKeyboardWindow.releaseKeyBoardDelegateView();
        }
    }

    public static String s(String str, int i16) throws ParseException {
        try {
            return new SimpleDateFormat(str).format(new SimpleDateFormat("yyyyMMdd").parse("" + i16));
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletBaseUtil ", e16, "", new Object[0]);
            return "";
        }
    }

    public static void s0(int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12719, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public static int t(long j16) {
        return u(j16, "yyyyMMdd");
    }

    public static void t0(int i16, int i17, long j16, int i18) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13375, Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), Integer.valueOf(i18));
    }

    public static int u(long j16, String str) {
        Date date;
        if (j16 <= 0) {
            date = new Date();
        } else {
            if (j16 < 10000000000L) {
                j16 *= 1000;
            }
            date = new Date(j16);
        }
        try {
            return Integer.parseInt(new SimpleDateFormat(str).format(date));
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletBaseUtil ", e16, "", new Object[0]);
            return -1;
        }
    }

    public static void u0(View view, TextView textView, String str, String str2, String str3) {
        ImageView imageView;
        ImageView imageView2;
        View view2 = view;
        if (textView == null) {
            m2.e("MicroMsg.WalletBaseUtil ", "hy: text view is null.", null);
            return;
        }
        if (x8.K0(str2)) {
            m2.s("MicroMsg.WalletBaseUtil ", "hy: msg is null. set text view to gone", null);
            if (view2 == null) {
                textView.setVisibility(8);
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/wallet_core/ui/WalletBaseUtil", "setBannerWrapper", "(Landroid/view/View;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/wallet_core/ui/WalletBaseUtil", "setBannerWrapper", "(Landroid/view/View;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/wallet_core/ui/WalletBaseUtil", "setBannerWrapper", "(Landroid/view/View;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/wallet_core/ui/WalletBaseUtil", "setBannerWrapper", "(Landroid/view/View;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            textView.setVisibility(0);
        }
        textView.setVisibility(0);
        textView.setText(str2);
        tf.a(e(str), 0);
        if (x8.K0(str3)) {
            textView.setMaxLines(Integer.MAX_VALUE);
            if (view2 == null || (imageView = (ImageView) view.findViewById(R.id.a4f)) == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        if (view2 != null && (imageView2 = (ImageView) view.findViewById(R.id.a4f)) != null) {
            imageView2.setVisibility(0);
        }
        if (view2 == null) {
            view2 = textView;
        }
        view2.setOnClickListener(new j1(str3, textView, str));
    }

    public static int v() {
        int i16 = 0;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_close_check_accessibility_touch_enable_switch, false);
        if (!zNa) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) a3.f181960a.getSystemService("accessibility");
            if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
                i16 = 1;
            }
            i16 = i16 != 0 ? 1 : 2;
        }
        m2.j("MicroMsg.WalletBaseUtil ", "[getAccessibilityIsTouchExplorationEnabled] needCloseCheck: %s \uff0c finalRet \uff1a %s", Boolean.valueOf(zNa), Integer.valueOf(i16));
        return i16;
    }

    public static void v0(TextView textView, String str, int i16) {
        String strH = h(str, i16);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = textView.getContext();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strH, textSize));
    }

    public static ArrayList w() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_do_check_accessibility_safety_switch, false);
        m2.j("MicroMsg.WalletBaseUtil ", "[getAccessibilityServiceLocal] svrOpen \uff1a %s", Boolean.valueOf(zNa));
        if (!zNa) {
            return new ArrayList();
        }
        ContentResolver contentResolver = a3.f181960a.getContentResolver();
        ArrayList arrayList = new ArrayList();
        arrayList.add("enabled_accessibility_services");
        arrayList.add(contentResolver);
        Object obj = new Object();
        Collections.reverse(arrayList);
        String str = (String) ie0.a.k(obj, arrayList.toArray(), "com/tencent/mm/wallet_core/ui/WalletBaseUtil", "getAccessibilityServiceLocal", "()Ljava/util/ArrayList;", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        m2.j("MicroMsg.WalletBaseUtil ", "[getAccessibilityServiceLocal] list is\uff1a %s", str);
        ArrayList arrayListP1 = (x8.K0(str) || x8.K0(":")) ? null : x8.P1(str.split(":"));
        if (arrayListP1 == null || arrayListP1.size() <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList(new HashSet(arrayListP1));
        return arrayList2.size() > 0 ? arrayList2 : new ArrayList();
    }

    public static void w0(MMActivity mMActivity) {
        mMActivity.getWindow().getDecorView().setSystemUiVisibility(1792);
        mMActivity.getWindow().addFlags(Integer.MIN_VALUE);
        mMActivity.getWindow().setStatusBarColor(0);
        mMActivity.getWindow().setNavigationBarColor(0);
        if (mMActivity.getSupportActionBar() != null) {
            mMActivity.getSupportActionBar().o();
        }
    }

    public static long x(gc0 gc0Var) {
        if (gc0Var != null) {
            return oj.C() ? gc0Var.f399787e : gc0Var.f399786d;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return 0L;
    }

    public static void x0(EditText editText) {
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(false);
            method.invoke(editText, Boolean.FALSE);
        } catch (NoSuchMethodException unused) {
            m2.e("erik", "setShowSoftInputOnFocus exception!", null);
            try {
                Method method2 = EditText.class.getMethod("setSoftInputShownOnFocus", Boolean.TYPE);
                method2.setAccessible(false);
                method2.invoke(editText, Boolean.FALSE);
            } catch (Exception e16) {
                editText.setInputType(0);
                m2.n("MicroMsg.WalletBaseUtil ", e16, "", new Object[0]);
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.WalletBaseUtil ", e17, "", new Object[0]);
        }
    }

    public static String y(String str) {
        return "CNY".equals(str) ? "\u00a5" : "ZAR".equals(str) ? "R" : ("1".equals(str) || x8.K0(str)) ? com.tencent.mm.wallet_core.model.c2.b() : str;
    }

    public static void y0(TextView textView, String str, int i16, int i17, a0 a0Var, Context context) {
        z0(textView, str, i16, i17, a0Var, context, true);
    }

    public static String z(String str) {
        rg0.j1.i();
        d3 d3VarF0 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().f0(str);
        String strL2 = d3VarF0 != null ? d3VarF0.l2() : null;
        return x8.K0(strL2) ? str : strL2;
    }

    public static void z0(TextView textView, String str, int i16, int i17, a0 a0Var, Context context, boolean z16) {
        textView.setClickable(true);
        textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(context));
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
        spannableStringBuilder.setSpan(a0Var, i16, i17, 18);
        textView.setText(spannableStringBuilder);
        if (z16) {
            d(textView);
        }
    }
}
