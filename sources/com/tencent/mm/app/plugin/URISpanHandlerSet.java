package com.tencent.mm.app.plugin;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import bu0.a1;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.autogen.events.NotifyGroupTodoEvent;
import com.tencent.mm.autogen.events.ScrollChattingUIConversationListEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.mmdata.rpt.VoiceToTextChatInterfaceStruct;
import com.tencent.mm.autogen.mmdata.rpt.VoipExceptionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCTopicSearchContentActionStruct;
import com.tencent.mm.chatroom.ui.ManagerRoomByWeworkUI;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;
import com.tencent.mm.plugin.appbrand.jsapi.d5;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.ui.AppBrandCheckWxaShortLinkUI;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.service.m4;
import com.tencent.mm.plugin.setting.ui.setting.SettingsPersonalInfoUI;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.pluginsdk.model.app.o1;
import com.tencent.mm.pluginsdk.ui.span.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.contact.AddressUI;
import com.tencent.mm.ui.contact.SelectContactUI;
import com.tencent.mm.ui.p2;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.wcdb.core.Table;
import dl.cf;
import dl.gt;
import dl.jx;
import dl.ql;
import dl.x00;
import dv0.t1;
import dv0.u1;
import dv0.v1;
import dz0.na;
import f12.x0;
import f12.y0;
import gl.d4;
import h90.h1;
import j11.r0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import km.k0;
import kotlinx.coroutines.h2;
import m00.i0;
import mh4.e3;
import nt0.b2;
import nt0.e2;
import nt0.e7;
import nt0.f7;
import nt0.i2;
import nt0.kc;
import nt0.n8;
import nt0.s1;
import nt0.w1;
import ox.f2;
import ox.r1;
import pb0.s3;
import ph5.c1;
import ph5.p0;
import pp2.f5;
import rg0.j1;
import tw4.e1;
import ux.f1;
import ux.o0;
import vn.w0;
import wk5.h0;
import wq4.am;
import wq4.nf4;
import wq4.of4;
import wq4.ut4;
import wq4.w66;
import xp4.l3;

/* loaded from: classes4.dex */
public class URISpanHandlerSet {

    /* renamed from: a, reason: collision with root package name */
    public Context f50999a;

    @g0
    public class AAUriSpanHandler extends BaseUriSpanHandler {
        public AAUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{35, 36, 37};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://weixinnewaa/opendetail")) {
                return new l3(str, 35, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://weixinnewaa/closeurgenotify")) {
                return new l3(str, 36, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://weixinnewaa/closeaa")) {
                return new l3(str, 37, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            Uri uri;
            String queryParameter;
            String string;
            int i16 = l3Var.f426039d;
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (i16 == 35) {
                try {
                    uri = Uri.parse(l3Var.e());
                    queryParameter = uri.getQueryParameter("billno");
                } catch (Exception e16) {
                    m2.e("MicroMsg.URISpanHandlerSet", "handle click new aa open detail link error: %s, url: %s", e16.getMessage(), l3Var.e());
                }
                if (x8.K0(queryParameter)) {
                    m2.e("MicroMsg.URISpanHandlerSet", "url error, billno is null", null);
                    return true;
                }
                int iO = x8.O(uri.getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 3);
                Object obj = l3Var.f426040e;
                if (obj instanceof Bundle) {
                    string = ((Bundle) obj).getString("chatroom_name");
                } else {
                    if (!(obj instanceof String)) {
                        m2.e("MicroMsg.URISpanHandlerSet", "illegal data type, %s", l3Var);
                        return true;
                    }
                    string = obj.toString();
                }
                Intent intent = new Intent();
                intent.putExtra("bill_no", queryParameter);
                intent.putExtra("enter_scene", iO);
                intent.putExtra("chatroom", string);
                oq4.l.j(uRISpanHandlerSet.f50999a, "aa", ".ui.PaylistAAUI", intent, null);
                return true;
            }
            if (i16 != 37) {
                if (i16 != 36) {
                    return false;
                }
                try {
                    String queryParameter2 = Uri.parse(l3Var.e()).getQueryParameter("billno");
                    if (x8.K0(queryParameter2)) {
                        m2.e("MicroMsg.URISpanHandlerSet", "url error, billno is null", null);
                        return true;
                    }
                    Object obj2 = l3Var.f426040e;
                    Bundle bundle = obj2 instanceof Bundle ? (Bundle) obj2 : null;
                    if (bundle != null && !x8.K0(bundle.getString("chatroom_name"))) {
                        e1.j(uRISpanHandlerSet.f50999a, R.string.jjc, -1, R.string.jjd, R.string.aq7, new u(this, queryParameter2, bundle.getString("chatroom_name"), bundle.getLong("msg_id", -1L)), null);
                        return false;
                    }
                    m2.e("MicroMsg.URISpanHandlerSet", "empty chatroom!", null);
                    return true;
                } catch (Exception e17) {
                    m2.e("MicroMsg.URISpanHandlerSet", "handle click new aa urge notify link error: %s, url: %s", e17.getMessage(), l3Var.e());
                    return false;
                }
            }
            try {
                String queryParameter3 = Uri.parse(l3Var.e()).getQueryParameter("billno");
                if (x8.K0(queryParameter3)) {
                    m2.e("MicroMsg.URISpanHandlerSet", "url error, billno is null", null);
                    return true;
                }
                Object obj3 = l3Var.f426040e;
                if (!(obj3 instanceof Bundle)) {
                    m2.e("MicroMsg.URISpanHandlerSet", "error data!", null);
                    return true;
                }
                Bundle bundle2 = (Bundle) obj3;
                String string2 = bundle2.getString("chatroom_name");
                if (x8.K0(string2)) {
                    m2.e("MicroMsg.URISpanHandlerSet", "empty chatroom!", null);
                    return true;
                }
                long j16 = bundle2.getLong("msg_id", -1L);
                if (j16 < 0) {
                    m2.e("MicroMsg.URISpanHandlerSet", "msgId is null", null);
                    return true;
                }
                e1.j(uRISpanHandlerSet.f50999a, R.string.jjb, -1, R.string.jje, R.string.aq7, new t(this, queryParameter3, string2, j16), null);
                return false;
            } catch (Exception e18) {
                m2.e("MicroMsg.URISpanHandlerSet", "handle click new aa close link error: %s, url: %s", e18.getMessage(), l3Var.e());
                return false;
            }
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class AddressUriSpanHandler extends BaseUriSpanHandler {
        public AddressUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{44};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 44) {
                return false;
            }
            Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(l3Var.e()));
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            if (intent.resolveActivity(a3.f181960a.getPackageManager()) != null) {
                Context context = a3.f181960a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$AddressUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$AddressUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 9, "");
            } else {
                m2.s("MicroMsg.URISpanHandlerSet", "Cannot find map app", null);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 8, "");
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class AlphaInstallUriSpanHandler extends BaseUriSpanHandler {
        public AlphaInstallUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{32};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://alphainstall?")) {
                return new l3(str, 32, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 32) {
                return false;
            }
            String strReplace = l3Var.e().replace("weixin://alphainstall?", "");
            String str = vj0.b.D() + Uri.parse(strReplace).getQueryParameter("md5") + ".apk";
            if (!w6.k(str)) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", strReplace.toString());
                oq4.l.j(URISpanHandlerSet.this.f50999a, "webview", ".ui.tools.WebViewUI", intent, null);
                return true;
            }
            n70.y yVar = (n70.y) n0.c(n70.y.class);
            Context context = a3.f181960a;
            ((m70.c) yVar).getClass();
            o1.d(context, str, null, false);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class AppBrandLinkSpanHandler extends BaseUriSpanHandler {
        public AppBrandLinkSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{45};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            i8 i8Var;
            if (l3Var.f426039d == 45) {
                if (l3Var.f426049n == 1 && (i8Var = l3Var.f426050o) != null) {
                    a1.d(i8Var, a1.f17782j, a1.f17783k, 0);
                }
                if (xVar != null) {
                    m2.j("MicroMsg.URISpanHandlerSet", "AppBrandLinkSpanHandler click appbrandlink", null);
                    xVar.b(l3Var);
                    return true;
                }
                m2.e("MicroMsg.URISpanHandlerSet", "clickCallback is null, return", null);
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    /* loaded from: classes7.dex */
    public static abstract class BaseUriSpanHandler {
        public boolean a(View view, l3 l3Var) {
            i8 i8Var;
            i8 i8Var2;
            String strL0 = x8.l0(a3.f181960a);
            lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[9];
            lVarArr[0] = new oh5.l("stack", c4.b(true));
            String strE = l3Var != null ? l3Var.e() : null;
            if (strE == null) {
                strE = "";
            }
            lVarArr[1] = new oh5.l("url", strE);
            String str = l3Var != null ? l3Var.f426038c : null;
            if (str == null) {
                str = "";
            }
            lVarArr[2] = new oh5.l("originURL", str);
            lVarArr[3] = new oh5.l("msgType", (l3Var == null || (i8Var2 = l3Var.f426050o) == null) ? "" : Integer.valueOf(i8Var2.getType()));
            String strV0 = (l3Var == null || (i8Var = l3Var.f426050o) == null) ? null : i8Var.V0();
            if (strV0 == null) {
                strV0 = "";
            }
            lVarArr[4] = new oh5.l("talker", strV0);
            lVarArr[5] = new oh5.l("hrefInfoType", l3Var != null ? Integer.valueOf(l3Var.f426039d) : "");
            lVarArr[6] = new oh5.l("fromScene", l3Var != null ? Integer.valueOf(l3Var.f426049n) : "");
            String str2 = l3Var != null ? l3Var.f426041f : null;
            lVarArr[7] = new oh5.l(d4.COL_USERNAME, str2 != null ? str2 : "");
            lVarArr[8] = new oh5.l(EnvConsts.ACTIVITY_MANAGER_SRVNAME, strL0);
            ((kq1.a) vVar).lc("uri_span_click", c1.j(lVarArr), 36085);
            return true;
        }

        public abstract int[] b();

        public abstract l3 c(String str);

        public abstract boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar);

        public boolean e(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (a(view, l3Var)) {
                return d(view, l3Var, xVar);
            }
            return false;
        }

        public abstract boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle);
    }

    @g0
    public class BindMobileUrilSpanHandler extends BaseUriSpanHandler {
        public BindMobileUrilSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{5};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/bindphone")) {
                return new l3(str, 5, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 5) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            MMWizardActivity.O6(uRISpanHandlerSet.f50999a, new Intent(uRISpanHandlerSet.f50999a, (Class<?>) BindMContactIntroUI.class));
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://setting/bindphone")) {
                return false;
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            Intent intent = new Intent(uRISpanHandlerSet.f50999a, (Class<?>) BindMContactIntroUI.class);
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            MMWizardActivity.O6(uRISpanHandlerSet.f50999a, intent);
            return true;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class BizMsgMenuUriSpanHandler extends BaseUriSpanHandler {
        public BizMsgMenuUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            boolean z16 = !x8.K0(l3Var.f426041f) && (b2.E(l3Var.f426041f) || d3.z3(l3Var.f426041f));
            if (!z16) {
                m2.s("MicroMsg.URISpanHandlerSet", "BizMsgMenuUriSpanHandler %s not biz user", l3Var.f426041f);
            }
            return z16;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{43};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://bizmsgmenu")) {
                return new l3(str, 43, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            i8 i8Var;
            if (43 != l3Var.f426039d) {
                return false;
            }
            if (x8.K0(l3Var.f426041f)) {
                m2.s("MicroMsg.URISpanHandlerSet", "BizMsgMenuUriSpanHandler Username is null.", null);
                return true;
            }
            if (l3Var.f426049n == 1 && (i8Var = l3Var.f426050o) != null) {
                a1.d(i8Var, a1.f17782j, a1.f17783k, 0);
            }
            l3Var.e();
            Uri uri = Uri.parse(l3Var.e().trim());
            String queryParameter = uri.getQueryParameter("msgmenuid");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String strTrim = queryParameter.trim();
            String queryParameter2 = uri.getQueryParameter("msgmenucontent");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[2];
            objArr[0] = strTrim != null ? strTrim : "";
            objArr[1] = l3Var.f426041f;
            g0Var.c(14522, objArr);
            if (x8.K0(strTrim) || x8.K0(queryParameter2)) {
                m2.s("MicroMsg.URISpanHandlerSet", "BizMsgMenuUriSpanHandler id or msgContent is null.", null);
                return true;
            }
            HashMap map = new HashMap();
            map.put("bizmsgmenuid", strTrim);
            if (v1.a(l3Var.f426041f)) {
                t1 t1VarA = u1.a(l3Var.f426041f);
                t1VarA.h(l3Var.f426041f);
                t1VarA.e(queryParameter2);
                t1VarA.f216434e = b2.A(l3Var.f426041f);
                t1VarA.f216435f = 1;
                t1VarA.f216437h = map;
                t1VarA.b();
            } else {
                t1 t1VarA2 = u1.a(l3Var.f426041f);
                t1VarA2.h(l3Var.f426041f);
                t1VarA2.e(queryParameter2);
                t1VarA2.f216434e = b2.A(l3Var.f426041f);
                t1VarA2.f216435f = 1;
                t1VarA2.f216437h = map;
                t1VarA2.f216438i = 5;
                t1VarA2.a().a();
            }
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class CardUriSpanHandler extends BaseUriSpanHandler {
        public CardUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[0];
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.startsWith("wxcard://cardjumptype=1")) {
                return false;
            }
            String string = m2Var != null ? ((com.tencent.mm.ui.chatting.component.e) m2Var).f187285a.f186947d.s().h1().toString() : null;
            Intent intent = new Intent();
            intent.putExtra("user_name", string);
            intent.putExtra("view_type", 1);
            oq4.l.j(URISpanHandlerSet.this.f50999a, "card", ".ui.CardViewUI", intent, null);
            return true;
        }
    }

    @g0
    public class ChatroomNotifyDetailSpanHandler extends BaseUriSpanHandler {
        public ChatroomNotifyDetailSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{67};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://chatroomnotify/detail/")) {
                return new l3(str, 67, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            i8 i8VarCh;
            if (l3Var.f426039d != 67) {
                return false;
            }
            m2.j("MicroMsg.URISpanHandlerSet", "ChatroomNotifyDetailSpanHandler", null);
            Uri.parse(l3Var.e());
            String strE = l3Var.e();
            long jU = x8.U(strE.substring(strE.trim().lastIndexOf("/") + 1), 0L);
            if (jU > 0 && (i8VarCh = sn0.g0.ch(l3Var.f426044i, jU)) != null) {
                ((com.tencent.mm.plugin.announcement.w) ((b11.e) n0.c(b11.e.class))).fa(view.getContext(), i8VarCh.V0(), i8VarCh.Q0(), false);
            }
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class ContactUriSpanHandler extends BaseUriSpanHandler {
        public ContactUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{23, 21, 22, 2};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            String strSubstring;
            int iLastIndexOf;
            boolean zEquals = str.trim().equals("weixin://contacts/all/");
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (zEquals) {
                return new l3(str, 23, new e7("@all.android", null, uRISpanHandlerSet.f50999a.getString(R.string.fsa), null, true, true));
            }
            if (str.trim().equals("weixin://contacts/microblog/")) {
                return new l3(str, 22, f7.c(uRISpanHandlerSet.f50999a.getString(R.string.fti)));
            }
            if (str.trim().equals("weixin://contacts/micromessenger/")) {
                return new l3(str, 2, new e7("@micromsg.qq.com", null, uRISpanHandlerSet.f50999a.getString(R.string.ftj), null, true, true));
            }
            if (!str.trim().startsWith("weixin://contacts/") || (iLastIndexOf = (strSubstring = str.trim().substring(0, str.trim().length() - 1)).lastIndexOf("/")) == -1) {
                return null;
            }
            return new l3(str, 21, f7.b("@" + strSubstring.substring(iLastIndexOf + 1), uRISpanHandlerSet.f50999a.getString(R.string.fsc)));
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean d(android.view.View r21, xp4.l3 r22, com.tencent.mm.pluginsdk.ui.span.x r23) {
            /*
                Method dump skipped, instructions count: 363
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.plugin.URISpanHandlerSet.ContactUriSpanHandler.d(android.view.View, xp4.l3, com.tencent.mm.pluginsdk.ui.span.x):boolean");
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://contacts/microblog/") && !str.equals("weixin://contacts/micromessenger/") && !str.equals("weixin://contacts/all/")) {
                return false;
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            e7 e7VarC = f7.c(uRISpanHandlerSet.f50999a.getString(R.string.ftj));
            if (str.equals("weixin://contacts/microblog/")) {
                e7VarC = f7.c(uRISpanHandlerSet.f50999a.getString(R.string.fti));
            }
            if (str.equals("weixin://contacts/micromessenger/")) {
                e7VarC = f7.c(uRISpanHandlerSet.f50999a.getString(R.string.ftj));
            }
            if (str.equals("weixin://contacts/all/")) {
                e7VarC = f7.c(uRISpanHandlerSet.f50999a.getString(R.string.fsa));
            }
            Intent intent = new Intent();
            intent.setClass(uRISpanHandlerSet.f50999a, SelectContactUI.class);
            Intent intentPutExtra = intent.putExtra("Contact_GroupFilter_Type", e7VarC.a());
            String str2 = e7VarC.f314199c;
            if (str2 == null) {
                str2 = "";
            }
            Intent intentPutExtra2 = intentPutExtra.putExtra("Contact_GroupFilter_Str", str2);
            String str3 = e7VarC.f314198b;
            intentPutExtra2.putExtra("Contact_GroupFilter_DisplayName", str3 != null ? str3 : "");
            intent.addFlags(268435456);
            return true;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class CouponSpanHandler extends BaseUriSpanHandler {
        public CouponSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{74};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://wxpay/coupon/remindmsg")) {
                return new l3(str, 74, null);
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 74) {
                return false;
            }
            m2.j("MicroMsg.URISpanHandlerSet", "TYPE_COUPON_JUMP_MSG go to third c2c msg", null);
            Object obj = l3Var.f426040e;
            if (obj != null && (obj instanceof Bundle)) {
                String queryParameter = Uri.parse(l3Var.e()).getQueryParameter("paymsgid");
                if (x8.K0(queryParameter)) {
                    m2.e("MicroMsg.URISpanHandlerSet", "TYPE_COUPON_JUMP_MSG payMsgId is null", null);
                } else {
                    oh5.g gVar = t13.g.f360236a;
                    da5.u uVar = (da5.u) ((Table) ((oh5.n) t13.g.f360238c).getValue()).getFirstObject(da5.j.f209662c.eq(queryParameter));
                    if (uVar == null || uVar.f209742b.longValue() <= 0) {
                        m2.s("MicroMsg.URISpanHandlerSet", "TYPE_COUPON_JUMP_MSG can not find record for payMsgId:%s", queryParameter);
                    } else {
                        i8 i8VarCh = sn0.g0.ch(uVar.f209743c, uVar.f209742b.longValue());
                        if (i8VarCh.getMsgId() > 0) {
                            ScrollChattingUIConversationListEvent scrollChattingUIConversationListEvent = new ScrollChattingUIConversationListEvent();
                            long msgId = i8VarCh.getMsgId();
                            gt gtVar = scrollChattingUIConversationListEvent.f52089g;
                            gtVar.f212961b = msgId;
                            gtVar.f212960a = i8VarCh.V0();
                            gtVar.f212962c = i8VarCh.V0();
                            scrollChattingUIConversationListEvent.e();
                        } else {
                            m2.s("MicroMsg.URISpanHandlerSet", "TYPE_COUPON_JUMP_MSG can not find msg for payMsgId:%s", queryParameter);
                        }
                    }
                }
            }
            if (xVar == null) {
                return false;
            }
            xVar.b(l3Var);
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0(priority = PRIORITY.LOW)
    /* loaded from: classes9.dex */
    public class DeeplinkUriSpanHandler extends BaseUriSpanHandler {
        public DeeplinkUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{30};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            m2.j("MicroMsg.URISpanHandlerSet", "DeeplinkUriSpanHandler getHrefFromUrl %s", str);
            if (str.trim().toLowerCase().startsWith("weixin://")) {
                return new l3(str, 30, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            m2.j("MicroMsg.URISpanHandlerSet", "DeeplinkUriSpanHandler handleSpanClick %d, %s", Integer.valueOf(l3Var.f426039d), l3Var.e());
            String str = xVar != null ? (String) xVar.a(l3Var) : null;
            if (l3Var.f426039d != 30) {
                return false;
            }
            String strE = l3Var.e();
            boolean z16 = x8.f182599a;
            if (strE == null) {
                strE = "";
            }
            String str2 = strE;
            boolean zStartsWith = str2.startsWith("weixin://shieldBrandMsg/");
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (zStartsWith || str2.startsWith("weixin://receiveBrandMsg/")) {
                if (x8.K0(str)) {
                    m2.e("MicroMsg.URISpanHandlerSet", "DeeplinkUriSpanHandler username is null", null);
                    return true;
                }
                vj.o oVarB = bu0.z.b(str);
                if (oVarB == null) {
                    m2.e("MicroMsg.URISpanHandlerSet", "DeeplinkUriSpanHandler BizInfo is null", null);
                    return true;
                }
                if (str2.startsWith("weixin://shieldBrandMsg/")) {
                    e1.j(uRISpanHandlerSet.f50999a, R.string.f49101ju1, R.string.f46545yv, R.string.f49100ju0, R.string.aq7, new v(this, oVarB, str2, str), null);
                } else if (str2.startsWith("weixin://receiveBrandMsg/")) {
                    e1.j(uRISpanHandlerSet.f50999a, R.string.jtz, R.string.f46545yv, R.string.jty, R.string.aq7, new w(this, oVarB, str2, str), null);
                }
            } else if (qo4.x.t(Uri.parse(str2))) {
                qo4.x.h(uRISpanHandlerSet.f50999a, str, str2);
            } else {
                if (ue.a0.d(str2, "weixin://dl/business") ? !TextUtils.isEmpty(ym5.l.u(Uri.parse(str2).getQueryParameter("appid"))) : false) {
                    qo4.x.h(uRISpanHandlerSet.f50999a, str, str2);
                } else if (str2.startsWith("weixin://receiveWeAppKFMsg")) {
                    if (x8.K0(str)) {
                        m2.e("MicroMsg.URISpanHandlerSet", "DeeplinkUriSpanHandler username is null, handle the BUILTIN_RECEIVE_WEAPP_KFMSG ,  the herfUrl is %s", str2);
                        return true;
                    }
                    e1.j(uRISpanHandlerSet.f50999a, R.string.f46251qh, R.string.f46545yv, R.string.f46250qg, R.string.aq7, new x(this, str), null);
                } else if (str2.startsWith("weixin://xmail/bind")) {
                    Intent intentPutExtra = new Intent().putExtra("Contact_User", "qqmail");
                    intentPutExtra.putExtra("key_need_rebind_xmail", true);
                    oq4.l.j(uRISpanHandlerSet.f50999a, Scopes.PROFILE, ".ui.ContactInfoUI", intentPutExtra, null);
                } else if (!str2.startsWith("weixin://chatbot/") && !str2.startsWith("weixin://setting/sayhello")) {
                    qo4.x.d(uRISpanHandlerSet.f50999a, str2, str, 1, str2, null);
                }
            }
            if (xVar != null) {
                xVar.b(l3Var);
            }
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (x8.K0(str) || bundle == null) {
                Object[] objArr = new Object[2];
                objArr[0] = Boolean.valueOf(str == null);
                objArr[1] = Boolean.valueOf(bundle == null);
                m2.e("MicroMsg.URISpanHandlerSet", "url is null ? %b, paramsBundle is null ? %b", objArr);
                return false;
            }
            if (!qo4.x.t(Uri.parse(str))) {
                return false;
            }
            int i16 = bundle.getInt("key_scene", -1);
            if (i16 == -1) {
                i16 = 5;
            }
            int i17 = i16;
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            qo4.x.g(uRISpanHandlerSet.f50999a, str, i17, null, new y(this, e1.P(uRISpanHandlerSet.f50999a, "", "", false, true, null)), null, null, false);
            return true;
        }
    }

    @g0
    public class EcsGiftUriSpanHandler extends BaseUriSpanHandler {
        public EcsGiftUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            i8 i8Var = l3Var.f426050o;
            return i8Var != null && i8Var.m2();
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{75};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://ecsgift/")) {
                return new l3(str, 75, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            Integer numG;
            if (l3Var.f426039d == 75) {
                String linkUrl = l3Var.e();
                if (x8.K0(linkUrl)) {
                    m2.s("MicroMsg.URISpanHandlerSet", "EcsGiftUriSpanHandler handleSpanClick, url is empty", null);
                    return false;
                }
                i8 i8Var = l3Var.f426050o;
                if (i8Var == null) {
                    m2.s("MicroMsg.URISpanHandlerSet", "EcsGiftUriSpanHandler, handleSpanClick, get msg null", null);
                    return false;
                }
                m2.j("MicroMsg.URISpanHandlerSet", "EcsGiftUriSpanHandler, url:%s", linkUrl);
                r1 r1Var = (r1) n0.c(r1.class);
                Context context = URISpanHandlerSet.this.f50999a;
                o0 o0Var = (o0) r1Var;
                o0Var.getClass();
                kotlin.jvm.internal.o.g(linkUrl, "linkUrl");
                Uri uri = Uri.parse(linkUrl);
                String path = uri != null ? uri.getPath() : null;
                List listB0 = path != null ? wk5.n0.b0(path, new String[]{"/"}, false, 0, 6, null) : p0.f327427d;
                String str = listB0.size() > 2 ? (String) listB0.get(2) : null;
                if (str == null || str.length() == 0) {
                    m2.e("Ecs", "[Ecs] openEcsGiftWithSystemMsg orderid is nil", null);
                } else {
                    String queryParameter = uri != null ? uri.getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : null;
                    int iIntValue = (queryParameter == null || (numG = h0.g(queryParameter)) == null) ? 1 : numG.intValue();
                    wx.e eVarX0 = wx.d.f417803a.a().x0(str);
                    long j16 = eVarX0.field_msgLocalId;
                    String str2 = eVarX0.field_talkerUserName;
                    m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftWithSystemMsg, giftMsgId:" + str + ", msgId:" + j16 + ", talker:" + str2, null);
                    int iAa = d3.E4(i8Var.V0()) ? ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(str2) : 1;
                    m2.j("MicroMsg.EcsGiftMsgService", "openEcsGiftWithSystemMsg with loading", null);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("orderId", str);
                    linkedHashMap.put("pageOpenScene", "chatroom_sys_msg");
                    kotlin.jvm.internal.o.d(str2);
                    linkedHashMap.put("chatroomId", str2);
                    linkedHashMap.put("groupMemberCnt", Integer.valueOf(iAa));
                    linkedHashMap.put("cgiScene", Integer.valueOf(iIntValue));
                    if (d3.E4(i8Var.V0())) {
                        linkedHashMap.put("sendType", 1);
                        linkedHashMap.put("presentStyleType", 1);
                        linkedHashMap.put("isGroupChatroom", Boolean.TRUE);
                    } else {
                        linkedHashMap.put("sendType", 0);
                        linkedHashMap.put("presentStyleType", 0);
                        linkedHashMap.put("isGroupChatroom", Boolean.FALSE);
                    }
                    r1.xe(o0Var, context, linkedHashMap, null, 4, null);
                }
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class EcsNewXmlJumpUriSpanHandler extends BaseUriSpanHandler {
        public EcsNewXmlJumpUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            i8 i8Var = l3Var.f426050o;
            return i8Var != null && i8Var.m2();
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{77};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://ecsnewxmljump")) {
                return new l3(str, 77, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            Integer numG;
            Integer numG2;
            if (l3Var.f426039d == 77) {
                String linkUrl = l3Var.e();
                if (x8.K0(linkUrl)) {
                    m2.s("MicroMsg.URISpanHandlerSet", "EcsNewXmlJumpUriSpanHandler handleSpanClick, url is empty", null);
                    return false;
                }
                m2.j("MicroMsg.URISpanHandlerSet", "EcsNewXmlJumpUriSpanHandler, url:%s", linkUrl);
                f2 f2Var = (f2) n0.c(f2.class);
                Context context = URISpanHandlerSet.this.f50999a;
                ((f1) f2Var).getClass();
                kotlin.jvm.internal.o.g(linkUrl, "linkUrl");
                Uri uri = Uri.parse(linkUrl);
                String queryParameter = uri.getQueryParameter("jumpinfo");
                if (queryParameter == null || queryParameter.length() == 0) {
                    m2.e("MicroMsg.EcsJumpInfoMsgService", "[Ecs] openEcsNewXmlJumpWithSystemMsg jumpInfo is nil", null);
                } else {
                    String queryParameter2 = uri.getQueryParameter("action");
                    int iIntValue = (queryParameter2 == null || (numG2 = h0.g(queryParameter2)) == null) ? 0 : numG2.intValue();
                    String queryParameter3 = uri.getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                    int iIntValue2 = (queryParameter3 == null || (numG = h0.g(queryParameter3)) == null) ? 0 : numG.intValue();
                    String queryParameter4 = uri.getQueryParameter("reportextradata");
                    if (queryParameter4 == null) {
                        queryParameter4 = "";
                    }
                    m2.j("MicroMsg.EcsJumpInfoMsgService", "[Ecs] action: " + iIntValue + ", scene: " + iIntValue2 + ", extra: " + queryParameter4, null);
                    if (view != null) {
                        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).gc("ecs_new_xml_jump_view", "view_clk", c1.j(new oh5.l("action", String.valueOf(iIntValue)), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(iIntValue2)), new oh5.l("reportExtraData", queryParameter4)), 12, false);
                    }
                    int i16 = vy.c.f387152a;
                    if (iIntValue != 0 && iIntValue == 1) {
                        bv4.m mVarC = n0.c(np.m.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        np.m mVar = (np.m) mVarC;
                        if (context == null) {
                            context = a3.f181960a;
                        }
                        kotlin.jvm.internal.o.d(context);
                        np.m.J4(mVar, new np.a(context), queryParameter, null, 4, null);
                    }
                }
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class EmotionStoreUriSpanHandler extends BaseUriSpanHandler {
        public EmotionStoreUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{29};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (!str.trim().startsWith("weixin://emoticonstore/")) {
                return null;
            }
            int iLastIndexOf = str.lastIndexOf("/");
            return new l3(str, 29, iLastIndexOf != -1 ? str.substring(iLastIndexOf + 1) : "");
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 29) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            String strSubstring = (l3Var.e() == null || !l3Var.e().trim().startsWith("weixin://emoticonstore/")) ? "" : l3Var.e().substring(23);
            if (strSubstring.isEmpty()) {
                String str = (String) l3Var.b(String.class);
                boolean z16 = x8.f182599a;
                strSubstring = str != null ? str : "";
            }
            vj.c0 c0Var = new vj.c0(strSubstring);
            c0Var.f383223f = 3;
            c0Var.f383170a = 21;
            p6 p6Var = (p6) n0.c(p6.class);
            if (p6Var == null) {
                m2.e("MicroMsg.URISpanHandlerSet", "emoticon liteapp service not found", null);
                return false;
            }
            ((t3) p6Var).aa(URISpanHandlerSet.this.f50999a, c0Var);
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class EnterChatRoomUriSpanHandler extends BaseUriSpanHandler {
        public EnterChatRoomUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            i8 i8Var = l3Var.f426050o;
            return i8Var != null && i8Var.m2();
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{55};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://jump/chatroom/")) {
                return new l3(str, 55, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            d3 d3VarN;
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (l3Var.f426039d == 55) {
                m2.j("MicroMsg.URISpanHandlerSet", "handleClickEnterChatRoomSystemMsgUrl", null);
                try {
                    String strE = l3Var.e();
                    int iLastIndexOf = strE.trim().lastIndexOf("/");
                    if (iLastIndexOf >= 0 && iLastIndexOf < strE.trim().length() - 1) {
                        String strSubstring = strE.trim().substring(iLastIndexOf + 1);
                        if (d3.E4(strSubstring) && ((d3VarN = ((o3) n8.b().r()).n(strSubstring, true)) == null || ((int) d3VarN.f61774x2) == 0)) {
                            d3 d3Var = new d3();
                            d3Var.c2(strSubstring);
                            ((o3) n8.b().r()).h0(d3Var);
                        }
                        Intent intentPutExtra = new Intent(uRISpanHandlerSet.f50999a, (Class<?>) ChattingUI.class).putExtra("Chat_User", strSubstring).putExtra("Chat_Mode", 1);
                        if (uRISpanHandlerSet.f50999a instanceof Service) {
                            intentPutExtra.addFlags(268435456);
                        }
                        Context context = uRISpanHandlerSet.f50999a;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intentPutExtra);
                        Collections.reverse(arrayList);
                        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$EnterChatRoomUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$EnterChatRoomUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        if (l3Var.f426045j == 1) {
                            String str = l3Var.f426044i;
                            boolean z16 = x8.f182599a;
                            if (str == null) {
                                str = "";
                            }
                            jm.j.d(strSubstring == null ? "" : strSubstring, str, 3);
                            Object[] objArr = new Object[2];
                            objArr[0] = str;
                            if (strSubstring == null) {
                                strSubstring = "";
                            }
                            objArr[1] = strSubstring;
                            m2.j("MicroMsg.URISpanHandlerSet", "handleClickEnterChatRoomSystemMsgUrl migrate(%s -> %s)", objArr);
                        }
                        return true;
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.URISpanHandlerSet", "handle click link error: %s, url: %s", e16.getMessage(), l3Var.e());
                }
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class EnterRoomUriSpanHandler extends BaseUriSpanHandler {
        public EnterRoomUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[0];
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            int iLastIndexOf;
            d3 d3VarN;
            if (!str.startsWith("weixin://jump/mainframe/") || (iLastIndexOf = str.trim().lastIndexOf("/")) < 0 || iLastIndexOf >= str.trim().length() - 1) {
                return false;
            }
            String strSubstring = str.trim().substring(iLastIndexOf + 1);
            if (d3.E4(strSubstring) && ((d3VarN = ((o3) n8.b().r()).n(strSubstring, true)) == null || ((int) d3VarN.f61774x2) == 0)) {
                d3 d3Var = new d3();
                d3Var.c2(strSubstring);
                ((o3) n8.b().r()).h0(d3Var);
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            Intent intentPutExtra = new Intent(uRISpanHandlerSet.f50999a, (Class<?>) ChattingUI.class).putExtra("Chat_User", strSubstring).putExtra("Chat_Mode", 1).putExtra("enter_room_from_uri_jump", true);
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intentPutExtra.addFlags(268435456);
            }
            Context context = uRISpanHandlerSet.f50999a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentPutExtra);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$EnterRoomUriSpanHandler", "handleUriJump", "(Ljava/lang/String;ZLcom/tencent/mm/pluginsdk/UriJumpCallback;Landroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$EnterRoomUriSpanHandler", "handleUriJump", "(Ljava/lang/String;ZLcom/tencent/mm/pluginsdk/UriJumpCallback;Landroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    @g0
    public class ExposeUriSpanHandler extends BaseUriSpanHandler {
        public ExposeUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{31};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().equals("weixin://expose/")) {
                return new l3(str, 31, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 31) {
                return false;
            }
            Intent intent = new Intent();
            if (xVar == null) {
                return false;
            }
            String str = (String) xVar.a(l3Var);
            intent.putExtra("k_username", str);
            int i16 = (x8.K0(str) || !str.endsWith("@chatroom")) ? 39 : 36;
            intent.putExtra("showShare", false);
            intent.putExtra("rawUrl", String.format(p2.f196340a, Integer.valueOf(i16)));
            oq4.l.j(URISpanHandlerSet.this.f50999a, "webview", ".ui.tools.WebViewUI", intent, null);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class FeedbackUriSpanHandler extends BaseUriSpanHandler {
        public FeedbackUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{34};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://feedback/next/")) {
                return new l3(str, 34, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 34) {
                return false;
            }
            String strReplace = l3Var.e().trim().replace("weixin://feedback/next/", "");
            l3Var.e();
            n8.e().g(new lp3.f0(w0.l(), strReplace, 8));
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class FlightNumberSpanHandler extends BaseUriSpanHandler {
        public FlightNumberSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{50};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (xVar != null) {
                xVar.a(l3Var);
            }
            if (l3Var.f426039d == 50) {
                m2.j("MicroMsg.URISpanHandlerSet", "FlightNumberSpanHandler click %s", l3Var.e());
                Object obj = l3Var.f426040e;
                long j16 = (obj == null || !(obj instanceof Bundle)) ? 0L : ((Bundle) obj).getLong("msgSvrId");
                lj1.g gVar = (lj1.g) n0.c(lj1.g.class);
                Context context = URISpanHandlerSet.this.f50999a;
                String strE = l3Var.e();
                ((kj1.b) gVar).getClass();
                String strC = com.tencent.mm.plugin.websearch.o1.f(2).c();
                m2.j("MicroMsg.Box.BoxUILogic", "startBoxHomeUI type=%d query=%s messageSvrID=%d", 3, strE, Long.valueOf(j16));
                am amVar = new am();
                amVar.f394891e = UUID.randomUUID().toString();
                amVar.f394890d = strE;
                amVar.f394893g = 3;
                HashMap map = new HashMap();
                map.put("query", strE);
                map.put("type", String.valueOf(3));
                map.put("messageSvrID", String.valueOf(j16));
                map.put("lang", k2.f(a3.f181960a));
                map.put("platform", Platform.ANDROID);
                map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(com.tencent.mm.plugin.websearch.o1.a(2)));
                map.put(DownloadInfo.NETTYPE, com.tencent.mm.plugin.websearch.o1.b());
                map.put("isClientLoading", "1");
                map.put("wechatVersion", com.tencent.mm.sdk.platformtools.z.f182622g);
                StringBuffer stringBuffer = new StringBuffer("file://");
                stringBuffer.append(strC);
                stringBuffer.append("?");
                stringBuffer.append(com.tencent.mm.plugin.websearch.o1.j(map));
                amVar.f394892f = stringBuffer.toString();
                pj1.c cVar = new pj1.c(context, amVar);
                cVar.show();
                cVar.getWindow().setLayout(-1, -1);
            }
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class FlowStatUriSpanHandler extends BaseUriSpanHandler {
        public FlowStatUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{16};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://flowstat")) {
                return new l3(str, 16, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 16) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://flowstat")) {
                return false;
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI == null) {
                return true;
            }
            launcherUI.V6().o("tab_settings");
            return true;
        }
    }

    @g0
    public class FriendMobileUriSpanHandler extends BaseUriSpanHandler {
        public FriendMobileUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{20};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://findfriend/mobile")) {
                return new l3(str, 20, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 20) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            Intent intent = new Intent(uRISpanHandlerSet.f50999a, (Class<?>) MobileFriendUI.class);
            Context context = uRISpanHandlerSet.f50999a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$FriendMobileUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$FriendMobileUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://findfriend/mobile")) {
                return false;
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            Intent intent = new Intent(uRISpanHandlerSet.f50999a, (Class<?>) MobileFriendUI.class);
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            Context context = uRISpanHandlerSet.f50999a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$FriendMobileUriSpanHandler", "handleUriJump", "(Ljava/lang/String;ZLcom/tencent/mm/pluginsdk/UriJumpCallback;Landroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$FriendMobileUriSpanHandler", "handleUriJump", "(Ljava/lang/String;ZLcom/tencent/mm/pluginsdk/UriJumpCallback;Landroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    @g0
    public class FriendSearchUriSpanHandler extends BaseUriSpanHandler {
        public FriendSearchUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{17};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://findfriend/search")) {
                return new l3(str, 17, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 17) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            oq4.l.h(URISpanHandlerSet.this.f50999a, "subapp", ".ui.pluginapp.ContactSearchUI");
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://findfriend/search")) {
                return false;
            }
            Intent intent = new Intent();
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, "subapp", ".ui.pluginapp.ContactSearchUI", intent, null);
            return true;
        }
    }

    @g0
    public class FriendShareUriSpanHandler extends BaseUriSpanHandler {
        public FriendShareUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{18};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://findfriend/share")) {
                return new l3(str, 18, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 18) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            oq4.l.h(URISpanHandlerSet.this.f50999a, "setting", ".ui.qrcode.ShareMicroMsgChoiceUI");
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://findfriend/share")) {
                return false;
            }
            Intent intent = new Intent();
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, "setting", ".ui.qrcode.ShareMicroMsgChoiceUI", intent, null);
            return true;
        }
    }

    @g0
    public class HoneyPayLinkSpanHandler extends BaseUriSpanHandler {
        public HoneyPayLinkSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{46, 47};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("native://wcpay/honeypay")) {
                return new l3(str, 46, null);
            }
            if (str.trim().startsWith("weixin://wcpay/bankCardList")) {
                return new l3(str, 47, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            int i16 = l3Var.f426039d;
            if (i16 == 46) {
                m2.j("MicroMsg.URISpanHandlerSet", "go to honey pay proxy", null);
                Object obj = l3Var.f426040e;
                if (obj != null && (obj instanceof Bundle)) {
                    Uri uri = Uri.parse(l3Var.e());
                    String queryParameter = uri.getQueryParameter("cardNo");
                    boolean zEquals = uri.getQueryParameter("isPayer").equals("1");
                    String queryParameter2 = uri.getQueryParameter("paymsgid");
                    if (x8.K0(queryParameter2)) {
                        Intent intent = new Intent();
                        intent.putExtra("key_card_no", queryParameter);
                        intent.putExtra("key_is_payer", zEquals);
                        oq4.l.j(URISpanHandlerSet.this.f50999a, "honey_pay", ".ui.HoneyPayProxyUI", intent, null);
                    } else {
                        ((s3) ((qb0.g0) n0.c(qb0.g0.class))).getClass();
                        dy2.b bVar = new dy2.b();
                        bVar.field_payMsgId = queryParameter2;
                        ((dy2.c) ((zx2.f) n0.c(zx2.f.class)).f447891d.a()).get(bVar, new String[0]);
                        long j16 = bVar.field_msgId;
                        m2.j("MicroMsg.URISpanHandlerSet", "handleSpanClick: %s,find msg: %s", l3Var.e(), Long.valueOf(j16));
                        if (j16 > 0) {
                            i8 i8VarCh = sn0.g0.ch("talker-ignore", j16);
                            if (i8VarCh.getMsgId() <= 0) {
                                m2.j("MicroMsg.URISpanHandlerSet", "cannot find msg in msg storage!", null);
                                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(a3.f181960a);
                                r1Var.g(a3.f181960a.getString(R.string.i0_));
                                r1Var.k(a3.f181960a.getResources().getColor(R.color.f36137vo));
                                r1Var.m(R.string.f48130fz1);
                                r1Var.l(new z(this));
                                r1Var.o();
                            } else {
                                ScrollChattingUIConversationListEvent scrollChattingUIConversationListEvent = new ScrollChattingUIConversationListEvent();
                                gt gtVar = scrollChattingUIConversationListEvent.f52089g;
                                gtVar.f212961b = j16;
                                gtVar.f212960a = i8VarCh.V0();
                                gtVar.f212962c = i8VarCh.V0();
                                scrollChattingUIConversationListEvent.e();
                            }
                        } else {
                            m2.j("MicroMsg.URISpanHandlerSet", "handle MSpanConstants.Type.TYPE_HONEY_PAY_CARD_MANAGER, cannot find local msg", null);
                            com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(a3.f181960a);
                            r1Var2.g(a3.f181960a.getString(R.string.i0_));
                            r1Var2.k(a3.f181960a.getResources().getColor(R.color.f36137vo));
                            r1Var2.m(R.string.f48130fz1);
                            r1Var2.l(new a0(this));
                            r1Var2.o();
                        }
                    }
                }
            } else if (i16 == 47) {
                m2.j("MicroMsg.URISpanHandlerSet", "go to bank card list", null);
                m2.j("MicroMsg.URISpanHandlerSet", "isKindaBankCardManagerEnable", null);
                ((mq4.p) n0.c(mq4.p.class)).startUseCase("bankCard", ITransmitKvData.create(), new b0(this));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15191, 0, 0, 0, 0, 0, 1);
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class HttpUriSpanHandler extends BaseUriSpanHandler {

        /* renamed from: a, reason: collision with root package name */
        public final String f51017a = "https://" + w9.a(R.string.fy9) + "/mp/newsubscribemsg?action=subscribepage";

        public HttpUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{1};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("http")) {
                return new l3(str, 1, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            boolean z16;
            e7 e7VarB;
            String str;
            URISpanHandlerSet uRISpanHandlerSet;
            long j16;
            String strValueOf;
            String string;
            boolean z17;
            int i16;
            int i17;
            String str2;
            com.tencent.mm.pluginsdk.ui.span.x xVar2;
            i2 i2VarB;
            Object obj;
            int i18;
            int i19;
            i8 i8Var;
            if (l3Var.f426039d != 1) {
                return false;
            }
            boolean zStartsWith = l3Var.e().trim().startsWith(this.f51017a);
            URISpanHandlerSet uRISpanHandlerSet2 = URISpanHandlerSet.this;
            if (zStartsWith) {
                m2.j("MicroMsg.URISpanHandlerSet", "processHttpLink subscribeMsgLink onClick url: %s", l3Var.e());
                if (xVar != null) {
                    if (x8.K0(l3Var.f426042g)) {
                        String str3 = l3Var.f426041f;
                        if (bu0.z.l(str3)) {
                            String strE = l3Var.e();
                            Object obj2 = l3Var.f426043h;
                            String str4 = obj2 instanceof String ? (String) obj2 : null;
                            if (str3 != null && strE != null) {
                                m2.j("MicroMsg.URISpanHandlerSet", "clickSubscribeMsgSpan bizUsername: %s, url: %s, content: %s", str3, strE, str4);
                                mw0.i iVarA = mw0.l.f307374a.a("name_biz");
                                Bundle bundle = new Bundle();
                                bundle.putString("key_extra_content", str4);
                                if (iVarA != null) {
                                    iVarA.d(uRISpanHandlerSet2.f50999a, str3, strE, bundle);
                                }
                            }
                        }
                    }
                    z16 = false;
                }
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                return true;
            }
            Context context = uRISpanHandlerSet2.f50999a;
            boolean z18 = context != null && (context instanceof WebViewUI);
            if (uRISpanHandlerSet2.f50999a == null || (z18 && !a3.q())) {
                e7VarB = null;
            } else {
                e7VarB = f7.b("@" + l3Var.e(), uRISpanHandlerSet2.f50999a.getString(R.string.fsc));
            }
            String str5 = xVar != null ? (String) xVar.a(l3Var) : null;
            if (l3Var.f426049n == 1 && (i8Var = l3Var.f426050o) != null) {
                a1.d(i8Var, a1.f17782j, a1.f17783k, 0);
            }
            if (e7VarB == null || !e7VarB.f314200d) {
                String strE2 = l3Var.e();
                if (!strE2.toLowerCase().startsWith("http")) {
                    strE2 = "http://".concat(strE2);
                }
                Intent intent = new Intent();
                Object obj3 = l3Var.f426040e;
                String string2 = "";
                if (obj3 == null || !(obj3 instanceof Bundle)) {
                    str = "MicroMsg.URISpanHandlerSet";
                    uRISpanHandlerSet = uRISpanHandlerSet2;
                    j16 = 0;
                    strValueOf = "";
                    string = strValueOf;
                    z17 = false;
                } else {
                    Bundle bundle2 = (Bundle) obj3;
                    str = "MicroMsg.URISpanHandlerSet";
                    uRISpanHandlerSet = uRISpanHandlerSet2;
                    long j17 = bundle2.getLong("msgSvrId", 0L);
                    j16 = bundle2.getLong("msgId", 0L);
                    strValueOf = j17 != 0 ? String.valueOf(j17) : bundle2.getString("serverMsgID");
                    string = x8.K0(l3Var.f426042g) ? l3Var.f426041f : l3Var.f426042g;
                    if (x8.K0(string)) {
                        string = bundle2.getString("msgUsername");
                    }
                    z17 = bundle2.getBoolean("shareMiddlePage", false);
                }
                if (x8.K0(strValueOf)) {
                    strValueOf = l3Var.f426052q;
                }
                intent.putExtra("serverMsgID", strValueOf);
                intent.putExtra("msgUsername", string);
                intent.putExtra("rawUrl", strE2);
                intent.putExtra("shareMiddlePage", z17);
                Object obj4 = l3Var.f426040e;
                if (obj4 == null || !(obj4 instanceof Bundle)) {
                    i16 = 0;
                } else {
                    Bundle bundle3 = (Bundle) obj4;
                    int i26 = bundle3.getInt("geta8key_scene");
                    string2 = bundle3.getString("geta8key_username");
                    intent.putExtra("geta8key_scene", i26);
                    if (x8.K0(string)) {
                        i19 = i26;
                        intent.putExtra("msgUsername", bundle3.getString("msgUsername"));
                    } else {
                        i19 = i26;
                    }
                    if (x8.K0(strValueOf)) {
                        intent.putExtra("serverMsgID", bundle3.getString("serverMsgID"));
                    }
                    i16 = i19;
                }
                if (i16 == 0) {
                    int i27 = l3Var.f426049n;
                    if (i27 == 2 || i27 == 5) {
                        int i28 = l3Var.f426051p;
                        i17 = i28;
                        i16 = 2;
                        intent.putExtra("geta8key_scene", i16);
                    } else {
                        if (i27 == 3) {
                            i16 = 14;
                        } else if (i27 == 4) {
                            intent.putExtra("KAppMsgType", 19);
                            i16 = 71;
                        } else {
                            if (i27 == 6) {
                                intent.putExtra("KAppMsgType", 19);
                                i18 = 72;
                            } else if (i27 == 7) {
                                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                String strT = ah0.v.t(j16);
                                ((dz0.w6) ((f5) n0.c(f5.class))).getClass();
                                g0Var.c(20849, 7, 2, strT, m4.f118706a.h(string));
                                i16 = 91;
                            } else if (i27 == 1) {
                                if (b2.E(str5)) {
                                    i16 = 15;
                                }
                            } else if (i27 == 8) {
                                intent.putExtra("KAppMsgType", 24);
                                i16 = 73;
                            } else if (i27 == 9) {
                                intent.putExtra("KAppMsgType", 24);
                                i18 = 74;
                            }
                            i16 = i18;
                            i17 = 49;
                            intent.putExtra("geta8key_scene", i16);
                        }
                        i17 = 0;
                        intent.putExtra("geta8key_scene", i16);
                    }
                } else {
                    i17 = 0;
                }
                if (i17 == 0) {
                    i8 i8Var2 = l3Var.f426050o;
                    int type = i8Var2 != null ? i8Var2.getType() : 0;
                    if (type == 0 && (obj = l3Var.f426040e) != null && (obj instanceof Bundle)) {
                        type = ((Bundle) obj).getInt("KMsgType");
                    }
                    if (type == 16777265) {
                        intent.putExtra("KAppMsgType", 1);
                        type = 49;
                    }
                    i17 = type == 822083633 ? 1 : type;
                }
                intent.putExtra("KMsgType", i17);
                String str6 = l3Var.f426048m;
                if (x8.K0(str6) || (i2VarB = nt0.k2.d().b(str6)) == null) {
                    str2 = str5;
                } else {
                    String strF = i2VarB.f("prePublishId", null);
                    String strF2 = i2VarB.f("preUsername", null);
                    str2 = str5;
                    String strF3 = i2VarB.f("preChatName", null);
                    intent.putExtra("reportSessionId", str6);
                    intent.putExtra("KPublisherId", strF);
                    intent.putExtra("geta8key_username", strF3);
                    intent.putExtra("pre_username", strF2);
                    intent.putExtra("prePublishId", strF);
                    intent.putExtra("preUsername", strF2);
                    intent.putExtra("preChatName", strF3);
                    intent.putExtra("preChatTYPE", e2.a(strF2, strF3));
                }
                if (x8.K0(intent.getStringExtra("geta8key_username"))) {
                    intent.putExtra("geta8key_username", !x8.K0(string2) ? string2 : str2);
                }
                int i29 = l3Var.f426049n;
                if (i29 == 1 || i29 == 2 || i29 == 3 || i29 == 4 || i29 == 6 || i29 == 5 || i29 == 8 || i29 == 9 || i16 == 31) {
                    intent.putExtra("key_enable_teen_mode_check", true);
                    intent.putExtra("key_enable_fts_quick", true);
                }
                if (z18) {
                    intent.addFlags(268435456);
                } else {
                    intent.addFlags(536870912);
                }
                m2.j(str, "handleSpanClick url: %s, getA8KeyScene %d", strE2, Integer.valueOf(i16));
                oq4.l.j(uRISpanHandlerSet.f50999a, "webview", ".ui.tools.WebViewUI", intent, null);
                xVar2 = xVar;
            } else {
                xVar2 = xVar;
            }
            if (xVar2 == null) {
                return true;
            }
            xVar2.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class JumpActivityUriSpanHandler extends BaseUriSpanHandler {
        public JumpActivityUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[0];
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.toLowerCase().startsWith("weixin://jump/")) {
                return false;
            }
            String[] strArrSplit = str.split("/");
            String str2 = strArrSplit[strArrSplit.length - 1];
            boolean zEqualsIgnoreCase = "mainframe".equalsIgnoreCase(str2);
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (zEqualsIgnoreCase) {
                Intent intent = new Intent(uRISpanHandlerSet.f50999a, (Class<?>) LauncherUI.class);
                if (uRISpanHandlerSet.f50999a instanceof Service) {
                    intent.addFlags(268435456);
                }
                intent.addFlags(67108864);
                Context context = uRISpanHandlerSet.f50999a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$JumpActivityUriSpanHandler", "handleUriJump", "(Ljava/lang/String;ZLcom/tencent/mm/pluginsdk/UriJumpCallback;Landroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$JumpActivityUriSpanHandler", "handleUriJump", "(Ljava/lang/String;ZLcom/tencent/mm/pluginsdk/UriJumpCallback;Landroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if ("shake".equalsIgnoreCase(str2)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10221, "1");
                Intent intent2 = new Intent();
                intent2.addFlags(67108864);
                if (uRISpanHandlerSet.f50999a instanceof Service) {
                    intent2.addFlags(268435456);
                }
                ((eq3.b0) ((k90.j) n0.c(k90.j.class))).aa(uRISpanHandlerSet.f50999a, intent2, true);
                Context context2 = uRISpanHandlerSet.f50999a;
                if (context2 != null && (context2 instanceof Activity)) {
                    ((Activity) context2).finish();
                }
            } else if ("scanqrcode".equalsIgnoreCase(str2)) {
                Intent intent3 = new Intent();
                intent3.putExtra("BaseScanUI_select_scan_mode", 1);
                intent3.putExtra("GetFriendQRCodeUI.INTENT_FROM_ACTIVITY", 2);
                intent3.setFlags(65536);
                intent3.addFlags(67108864);
                if (uRISpanHandlerSet.f50999a instanceof Service) {
                    intent3.addFlags(268435456);
                }
                oq4.l.j(uRISpanHandlerSet.f50999a, "scanner", ".ui.BaseScanUI", intent3, null);
            }
            return true;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class JumpPatSettingDialogUriSpanHandler extends BaseUriSpanHandler {
        public JumpPatSettingDialogUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{61};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://jump/setpat_bottom_sheet/")) {
                return new l3(str, 61, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 61) {
                return false;
            }
            ((ut4) ((y80.e) ((z80.e) n0.c(z80.e.class))).da(view.getContext(), 4, ut4.class)).f411950d = 1;
            ge3.u uVar = new ge3.u(view.getContext());
            uVar.show();
            uVar.getWindow().setLayout(-1, -1);
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class JumpPatSettingUriSpanHandler extends BaseUriSpanHandler {
        public JumpPatSettingUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{57};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://jump/setpat/")) {
                return new l3(str, 57, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d == 57) {
                m2.j("MicroMsg.URISpanHandlerSet", "handleClickJumpToPatSetting", null);
                Intent intent = new Intent();
                URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
                intent.setClass(uRISpanHandlerSet.f50999a, SettingsPersonalInfoUI.class);
                intent.putExtra("jumptoPat", true);
                VASActivity.Companion.getClass();
                intent.putExtra(VASActivity.KEY_VAS_START_MODE, 0);
                Context context = uRISpanHandlerSet.f50999a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$JumpPatSettingUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$JumpPatSettingUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            new q3().postDelayed(new c0(this), 2000L);
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class LqtDetailSpanHandler extends BaseUriSpanHandler {
        public LqtDetailSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{69};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://wcpay/lqt/lqtTransferInKnowDetail")) {
                return new l3(str, 69, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d == 69) {
                String queryParameter = Uri.parse(l3Var.e()).getQueryParameter("url");
                if (queryParameter.length() > 0) {
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", queryParameter);
                    intent.putExtra("showShare", true);
                    intent.putExtra("allow_mix_content_mode", false);
                    oq4.l.j(URISpanHandlerSet.this.f50999a, "webview", ".ui.tools.WebViewUI", intent, null);
                    return true;
                }
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0(priority = PRIORITY.HIGH)
    public class LuckyMoneyUriSpanHandler extends BaseUriSpanHandler {
        public LuckyMoneyUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{33, 59};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://weixinhongbao/") || str.trim().toLowerCase().startsWith("frhb://c2cbizmessagehandler/hongbao/receivehongbao")) {
                return new l3(str, 33, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://weixinunionhongbao/")) {
                return new l3(str, 59, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            int i16 = l3Var.f426039d;
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (i16 != 33) {
                if (i16 != 59) {
                    return false;
                }
                m2.j("MicroMsg.URISpanHandlerSet", "hrefInfo.getType() == MMSpanConstants.Type.TYPE_LUCKY_MONEY_UNION", null);
                if (xVar == null) {
                    m2.j("MicroMsg.URISpanHandlerSet", "LuckyMoneyUriSpanHandler handleSpanClick() clickCallback == null", null);
                    return false;
                }
                Intent intent = new Intent();
                intent.putExtra("key_native_url", l3Var.e());
                intent.putExtra("key_username", (String) xVar.a(l3Var));
                intent.putExtra("key_lucky_money_can_received", true);
                intent.putExtra("key_jump_from", 4);
                intent.putExtra("scene_id", 1005);
                oq4.l.j(uRISpanHandlerSet.f50999a, "luckymoney", ".ui.LuckyMoneyBeforeDetailUI", intent, null);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(12097, 11, 0, Long.valueOf(System.currentTimeMillis()));
                g0Var.c(11850, 4, 1);
                return true;
            }
            m2.j("MicroMsg.URISpanHandlerSet", "hrefInfo.getType() == MMSpanConstants.Type.TYPE_LUCKY_MONEY_NORMAL", null);
            if (xVar == null) {
                m2.j("MicroMsg.URISpanHandlerSet", "LuckyMoneyUriSpanHandler handleSpanClick() clickCallback == null", null);
                return false;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("key_native_url", l3Var.e());
            intent2.putExtra("key_username", (String) xVar.a(l3Var));
            intent2.putExtra("key_lucky_money_can_received", true);
            intent2.putExtra("key_jump_from", 4);
            intent2.putExtra("scene_id", 1002);
            if (l3Var.e().startsWith("frhb://c2cbizmessagehandler/hongbao/receivehongbao")) {
                intent2.putExtra("key_hk_scene", 1);
                oq4.l.j(uRISpanHandlerSet.f50999a, "luckymoney", ".hk.ui.LuckyMoneyHKBeforeDetailUI", intent2, null);
            } else {
                oq4.l.j(uRISpanHandlerSet.f50999a, "luckymoney", ".ui.LuckyMoneyBeforeDetailUI", intent2, null);
            }
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.c(12097, 11, 0, Long.valueOf(System.currentTimeMillis()));
            g0Var2.c(11850, 4, 1);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class OfflineFQFSpanHandler extends BaseUriSpanHandler {
        public OfflineFQFSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{51};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://wcpay/fqf/opentinyapp")) {
                return new l3(str, 51, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d == 51) {
                m2.j("MicroMsg.URISpanHandlerSet", "go to offline fqf", null);
                Object obj = l3Var.f426040e;
                if (obj != null && (obj instanceof Bundle)) {
                    Bundle bundle = (Bundle) obj;
                    String string = bundle.getString("repayment_tiny_app_username");
                    String string2 = bundle.getString("repayment_tiny_app_path");
                    StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                    jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                    jxVar.f213336a = string;
                    boolean z16 = x8.f182599a;
                    if (string2 == null) {
                        string2 = "";
                    }
                    jxVar.f213337b = string2;
                    jxVar.f213338c = 0;
                    startAppBrandUIFromOuterEvent.e();
                }
                if (xVar != null) {
                    xVar.b(l3Var);
                }
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class OpenFinderLiveLotteryDetailSpanHandler extends BaseUriSpanHandler {
        public OpenFinderLiveLotteryDetailSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            i8 i8Var = l3Var.f426050o;
            if (i8Var == null) {
                m2.e("MicroMsg.URISpanHandlerSet", "MsgInfo is null", null);
                return false;
            }
            if (!d3.O3(i8Var.V0())) {
                m2.e("MicroMsg.URISpanHandlerSet", "MsgInfo.talker:" + i8Var.V0() + " is not finder session", null);
                return false;
            }
            if (i8Var.G.contains("<live>")) {
                return true;
            }
            m2.e("MicroMsg.URISpanHandlerSet", "MsgInfo.source:" + i8Var.G + " is not live", null);
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{68};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://finderlive/lotteryDetail")) {
                return new l3(str, 68, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            Object obj;
            if (l3Var.f426039d == 68 && (obj = l3Var.f426040e) != null && (obj instanceof Bundle)) {
                Bundle bundle = (Bundle) obj;
                int i16 = bundle.getInt("KEY_FINDER_LIVE_JUMP_TYPE");
                m2.j("MicroMsg.URISpanHandlerSet", "[OpenFinderLiveLotteryDetailSpanHandler], type:" + i16, null);
                if (i16 != 2) {
                    of4 of4Var = new of4();
                    try {
                        of4Var.parseFrom(bundle.getByteArray("KEY_FINDER_LIVE_JUMP_DATA"));
                        String str = of4Var.f406529d;
                        String str2 = of4Var.f406531f;
                        String str3 = of4Var.f406530e;
                        Intent intent = new Intent();
                        intent.putExtra("FROM_SCENE", 1);
                        intent.putExtra("KEY_LOTTERY_HISTORY_LIVE_ID", ah0.v.Y(str2));
                        intent.putExtra("KEY_LOTTERY_HISTORY_OBJECT_ID", ah0.v.Y(str3));
                        intent.putExtra("KEY_LOTTERY_HISTORY_SOURCE", 1);
                        intent.putExtra("KEY_LOTTERY_ID", str);
                        ((dz0.w6) ((f5) n0.c(f5.class))).getClass();
                        String strH = m4.f118706a.h(l3Var.f426050o.G0());
                        if (!x8.K0(strH)) {
                            intent.putExtra("KEY_LIVE_ANCHOR_USERNAME", strH);
                        }
                        if (of4Var.f406532g) {
                            try {
                                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                lf0.g gVar = new lf0.g();
                                gVar.o("user_type", 2);
                                g0Var.c(20849, 6, 2, str, "", gVar.toString().replace(",", ";"));
                            } catch (Exception e16) {
                                m2.j("MicroMsg.URISpanHandlerSet", "[setContent] e.msg:" + e16.getMessage(), null);
                            }
                            intent.putExtra("FINDER_NICKNAME", of4Var.f406533h);
                            intent.putExtra("KEY_SCENE", 2);
                            ((f5) n0.c(f5.class)).getClass();
                            Activity context = (Activity) view.getContext();
                            kotlin.jvm.internal.o.g(context, "context");
                            ((j0) ((na) n0.c(na.class))).dd(context, intent);
                        } else {
                            try {
                                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                lf0.g gVar2 = new lf0.g();
                                gVar2.o("user_type", 1);
                                g0Var2.c(20849, 6, 2, str, "", gVar2.toString().replace(",", ";"));
                            } catch (Exception e17) {
                                m2.j("MicroMsg.URISpanHandlerSet", "[setContent] e.msg:" + e17.getMessage(), null);
                            }
                            intent.putExtra("KEY_SCENE", 1);
                            ((f5) n0.c(f5.class)).getClass();
                            Activity context2 = (Activity) view.getContext();
                            kotlin.jvm.internal.o.g(context2, "context");
                            ((j0) ((na) n0.c(na.class))).ld(context2, intent);
                        }
                    } catch (Exception e18) {
                        m2.j("MicroMsg.URISpanHandlerSet", "[OpenFinderLiveLotteryDetailSpanHandler],e:" + e18.getMessage(), null);
                    }
                } else {
                    nf4 nf4Var = new nf4();
                    try {
                        nf4Var.parseFrom(bundle.getByteArray("KEY_FINDER_LIVE_JUMP_DATA"));
                        String giftId = nf4Var.f405630e;
                        long j16 = nf4Var.f405629d;
                        i0 i0Var = (i0) n0.c(i0.class);
                        Context context3 = view.getContext();
                        ((y0) i0Var).getClass();
                        kotlin.jvm.internal.o.g(context3, "context");
                        kotlin.jvm.internal.o.g(giftId, "giftId");
                        kotlinx.coroutines.l.d(h2.f293122d, null, null, new x0(context3, j16, giftId, null), 3, null);
                    } catch (Exception e19) {
                        m2.j("MicroMsg.URISpanHandlerSet", "[OpenFinderLiveLotteryGiftDetailSpanHandler],e:" + e19.getMessage(), null);
                    }
                }
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class OpenIMKefuMsgMenuUriSpanHandler extends BaseUriSpanHandler {
        public OpenIMKefuMsgMenuUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return d3.g4(l3Var.f426041f);
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{62};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://kefumenu")) {
                return new l3(str, 62, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (62 != l3Var.f426039d) {
                return false;
            }
            if (x8.K0(l3Var.f426041f)) {
                m2.s("MicroMsg.URISpanHandlerSet", "BizMsgMenuUriSpanHandler Username is null.", null);
                return true;
            }
            if (!d3.g4(l3Var.f426041f)) {
                m2.s("MicroMsg.URISpanHandlerSet", "OpenIMKefuMsgMenuUriSpanHandler Username not openim kefu: %s", l3Var.f426041f);
                return true;
            }
            l3Var.e();
            Uri uri = Uri.parse(l3Var.e().trim());
            String queryParameter = uri.getQueryParameter("kefumenuid");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String strTrim = queryParameter.trim();
            String queryParameter2 = uri.getQueryParameter("kefumenucontent");
            if (x8.K0(strTrim) || x8.K0(queryParameter2)) {
                m2.s("MicroMsg.URISpanHandlerSet", "OpenIMKefuMsgMenuUriSpanHandler id or msgContent is null.", null);
                return true;
            }
            HashMap map = new HashMap();
            map.put("kefumenuid", strTrim);
            if (v1.a(l3Var.f426041f)) {
                t1 t1VarA = u1.a(l3Var.f426041f);
                t1VarA.h(l3Var.f426041f);
                t1VarA.e(queryParameter2);
                t1VarA.i(b2.A(l3Var.f426041f));
                t1VarA.f216435f = 1;
                t1VarA.f216437h = map;
                t1VarA.b();
            } else {
                t1 t1VarA2 = u1.a(l3Var.f426041f);
                t1VarA2.h(l3Var.f426041f);
                t1VarA2.e(queryParameter2);
                t1VarA2.i(b2.A(l3Var.f426041f));
                t1VarA2.f216435f = 1;
                t1VarA2.f216437h = map;
                t1VarA2.f216438i = 5;
                t1VarA2.a().a();
            }
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class OpenIMKefuRequestLocationAcceptSpanHandler extends BaseUriSpanHandler {
        public OpenIMKefuRequestLocationAcceptSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{66};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://wwkf/systemmsg/location_request/")) {
                return new l3(str, 66, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            Object obj;
            if (l3Var.f426039d != 66 || (obj = l3Var.f426040e) == null || !(obj instanceof Bundle)) {
                return false;
            }
            yx0.u.f440226a.b(view.getContext(), ((Bundle) obj).getString("chatroom_name"));
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    /* loaded from: classes7.dex */
    public enum PRIORITY {
        LOW,
        NORMAL,
        HIGH
    }

    @g0
    /* loaded from: classes7.dex */
    public class PayTransferUriSpanHandler extends BaseUriSpanHandler {
        public PayTransferUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[0];
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            ee4.a aVar;
            String string;
            if (str.startsWith("wxpay://")) {
                if (m2Var != null) {
                    com.tencent.mm.ui.chatting.component.e eVar = (com.tencent.mm.ui.chatting.component.e) m2Var;
                    string = eVar.f187285a.f186947d.s().h1().toString();
                    aVar = eVar.f187285a.f187353e;
                    if (!(aVar instanceof ee4.a)) {
                        aVar = null;
                    }
                } else {
                    aVar = null;
                    string = null;
                }
                if (x8.K0(string)) {
                    m2.e("MicroMsg.URISpanHandlerSet", "SERVICE_JUMP_TO_PAY fail, null username", null);
                    return false;
                }
                String strSubstring = str.substring(8);
                if (strSubstring.indexOf("&") > 0) {
                    strSubstring = strSubstring.split("&")[0];
                }
                int iIndexOf = strSubstring.indexOf("=");
                int iO = x8.O(iIndexOf >= 0 ? strSubstring.substring(iIndexOf + 1) : "", 0);
                URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
                if (iO == 1) {
                    if (w1.A() || w1.B()) {
                        if (d3.E4(string)) {
                            ob0.o oVar = (ob0.o) n0.c(ob0.o.class);
                            Context context = uRISpanHandlerSet.f50999a;
                            ((nb0.q) oVar).getClass();
                            mq4.z.h(context, 5, string, 14, aVar);
                        } else {
                            ob0.o oVar2 = (ob0.o) n0.c(ob0.o.class);
                            Context context2 = uRISpanHandlerSet.f50999a;
                            ((nb0.q) oVar2).getClass();
                            mq4.z.h(context2, 5, string, 11, aVar);
                        }
                    } else if (d3.E4(string)) {
                        ob0.o oVar3 = (ob0.o) n0.c(ob0.o.class);
                        Context context3 = uRISpanHandlerSet.f50999a;
                        ((nb0.q) oVar3).getClass();
                        mq4.z.h(context3, 2, string, 14, aVar);
                    } else {
                        ob0.o oVar4 = (ob0.o) n0.c(ob0.o.class);
                        Context context4 = uRISpanHandlerSet.f50999a;
                        ((nb0.q) oVar4).getClass();
                        mq4.z.h(context4, 2, string, 11, aVar);
                    }
                    return true;
                }
                Context context5 = uRISpanHandlerSet.f50999a;
                co.a.makeText(context5, context5.getString(R.string.iis), 0).show();
            }
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class PayUriSpanHandler extends BaseUriSpanHandler {
        public PayUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{28};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 28) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            GetA8KeyRedirectEvent getA8KeyRedirectEvent = new GetA8KeyRedirectEvent();
            cf cfVar = getA8KeyRedirectEvent.f51721g;
            cfVar.f212489a = 11;
            cfVar.f212490b = l3Var.e();
            cfVar.f212491c = new WeakReference(URISpanHandlerSet.this.f50999a);
            cfVar.f212492d = new Bundle();
            cfVar.f212492d.putInt("pay_channel", 6);
            getA8KeyRedirectEvent.b(Looper.myLooper());
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class PhoneEmailUriSpanHandler extends BaseUriSpanHandler {
        public PhoneEmailUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{25, 24};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) throws NoSuchMethodException, SecurityException {
            String strReplace;
            if (xVar != null) {
                xVar.a(l3Var);
            }
            int i16 = l3Var.f426039d;
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (i16 != 25) {
                if (i16 == 24) {
                    s0.c(uRISpanHandlerSet.f50999a, l3Var.e(), null);
                }
                if (xVar == null) {
                    return false;
                }
                xVar.b(l3Var);
                return false;
            }
            String str = l3Var.f426041f;
            Bundle bundle = new Bundle();
            if (str != null && !str.equals(w1.s())) {
                bundle.putString("Contact_User", str);
                rz0.a aVarG = nz0.k.aa().g(str);
                if (aVarG == null || x8.K0(aVarG.e())) {
                    strReplace = null;
                } else {
                    String strF = aVarG.f();
                    if (strF == null) {
                        strF = "";
                    }
                    strReplace = strF.replace(" ", "");
                }
                bundle.putString("Contact_Mobile_MD5", strReplace);
            }
            bundle.putInt("fromScene", 1);
            s0.d(uRISpanHandlerSet.f50999a, l3Var.e(), null, bundle);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class PluginUriSpanHandler extends BaseUriSpanHandler {
        public PluginUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{26};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://plugin")) {
                return new l3(str, 26, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://plugin")) {
                return false;
            }
            Intent intent = new Intent();
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, "setting", ".ui.setting.SettingsPluginsUI", intent, null);
            return true;
        }
    }

    @g0
    public class ProfileUriSpanHandler extends BaseUriSpanHandler {
        public ProfileUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            i8 i8Var = l3Var.f426050o;
            return i8Var != null && i8Var.m2();
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{3};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://contacts/profile/")) {
                return new l3(str, 3, str.trim().replace("weixin://contacts/profile/", "").replace("/", ""));
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 3) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            String strReplace = (String) l3Var.b(String.class);
            if (TextUtils.isEmpty(strReplace)) {
                String strE = l3Var.e();
                strReplace = strE.trim().startsWith("weixin://contacts/profile/") ? strE.trim().replace("weixin://contacts/profile/", "").replace("/", "") : null;
            }
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.putExtra("Contact_User", strReplace);
            d3 d3VarN = ((o3) n8.b().r()).n(strReplace, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                com.tencent.mm.ui.contact.f1.c(intent, strReplace);
            }
            if ((strReplace != null ? strReplace : "").length() > 0) {
                oq4.l.j(URISpanHandlerSet.this.f50999a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            }
            if (xVar != null) {
                xVar.b(l3Var);
            }
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.startsWith("weixin://contacts/profile/")) {
                return false;
            }
            String strReplace = str.trim().replace("weixin://contacts/profile/", "").replace("/", "");
            if (x8.K0(strReplace)) {
                m2.e("MicroMsg.URISpanHandlerSet", "jumpToActivity fail, user is null", null);
                return true;
            }
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.putExtra("Contact_User", strReplace);
            d3 d3VarN = ((o3) n8.b().r()).n(strReplace, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                com.tencent.mm.ui.contact.f1.c(intent, strReplace);
            }
            oq4.l.j(URISpanHandlerSet.this.f50999a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            return true;
        }
    }

    @g0
    public class ScanQrCodeUriSpanHandler extends BaseUriSpanHandler {
        public ScanQrCodeUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[0];
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            boolean z17 = false;
            if (!str.equals("weixin://scanqrcode/")) {
                return false;
            }
            if (!z16) {
                m2.e("MicroMsg.URISpanHandlerSet", "jumpToActivity, scan qrcode permission fail", null);
                return true;
            }
            Intent intent = new Intent();
            intent.putExtra("BaseScanUI_select_scan_mode", 1);
            if (bundle != null && bundle.getInt("fromScene") == 100) {
                z17 = true;
            }
            if (!z17) {
                intent.addFlags(67108864);
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, "scanner", ".ui.BaseScanUI", intent, null);
            return true;
        }
    }

    @g0
    public class SetSafeDeviceUriSpanHandler extends BaseUriSpanHandler {
        public SetSafeDeviceUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[0];
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://setting/account/safedevice")) {
                return false;
            }
            String str2 = (String) n8.b().q().l(6, "");
            String str3 = (String) n8.b().q().l(4097, "");
            boolean zK0 = x8.K0(str2);
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (!zK0) {
                Intent intent = new Intent();
                if (uRISpanHandlerSet.f50999a instanceof Service) {
                    intent.addFlags(268435456);
                }
                oq4.l.h(uRISpanHandlerSet.f50999a, "account", ".security.ui.MySafeDeviceListUI");
            } else if (x8.K0(str3)) {
                Intent intent2 = new Intent();
                if (uRISpanHandlerSet.f50999a instanceof Service) {
                    intent2.addFlags(268435456);
                }
                oq4.l.B(uRISpanHandlerSet.f50999a, "account", ".security.ui.BindSafeDeviceUI", intent2);
            } else {
                Intent intent3 = new Intent(uRISpanHandlerSet.f50999a, (Class<?>) BindMContactIntroUI.class);
                intent3.putExtra("bind_scene", 1);
                if (uRISpanHandlerSet.f50999a instanceof Service) {
                    intent3.addFlags(268435456);
                }
                MMWizardActivity.O6(uRISpanHandlerSet.f50999a, intent3);
            }
            return true;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class SettingBindEmailUriSpanHandler extends BaseUriSpanHandler {
        public SettingBindEmailUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{7};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/bindemail")) {
                return new l3(str, 7, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 7) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class SettingBlacklistUriSpanHandler extends BaseUriSpanHandler {
        public SettingBlacklistUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{14};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/blacklist")) {
                return new l3(str, 14, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 14) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            e7 e7VarA = f7.a(uRISpanHandlerSet.f50999a.getString(R.string.fsb));
            Intent intent = new Intent();
            intent.setClass(uRISpanHandlerSet.f50999a, SelectContactUI.class);
            intent.putExtra("Contact_GroupFilter_Type", e7VarA.a());
            String str = e7VarA.f314198b;
            if (str == null) {
                str = "";
            }
            intent.putExtra("Contact_GroupFilter_DisplayName", str);
            intent.addFlags(67108864);
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            Context context = uRISpanHandlerSet.f50999a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$SettingBlacklistUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$SettingBlacklistUriSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://setting/blacklist")) {
                return false;
            }
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            e7 e7VarA = f7.a(uRISpanHandlerSet.f50999a.getString(R.string.fsb));
            Intent intent = new Intent();
            intent.setClass(uRISpanHandlerSet.f50999a, AddressUI.class);
            intent.putExtra("Contact_GroupFilter_Type", e7VarA.a());
            String str2 = e7VarA.f314198b;
            if (str2 == null) {
                str2 = "";
            }
            intent.putExtra("Contact_GroupFilter_DisplayName", str2);
            intent.addFlags(67108864);
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            Context context = uRISpanHandlerSet.f50999a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$SettingBlacklistUriSpanHandler", "handleUriJump", "(Ljava/lang/String;ZLcom/tencent/mm/pluginsdk/UriJumpCallback;Landroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/app/plugin/URISpanHandlerSet$SettingBlacklistUriSpanHandler", "handleUriJump", "(Ljava/lang/String;ZLcom/tencent/mm/pluginsdk/UriJumpCallback;Landroid/os/Bundle;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class SettingHeadImgUriSpanHandler extends BaseUriSpanHandler {
        public SettingHeadImgUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{6};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/setheadimage")) {
                return new l3(str, 6, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 6) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://setting/setheadimage")) {
                return false;
            }
            Intent intent = new Intent();
            intent.putExtra("Contact_User", w1.s());
            intent.putExtra("Contact_Nick", w1.m());
            intent.putExtra("User_Avatar", true);
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            return true;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class SettingNotifyUriSpanHandler extends BaseUriSpanHandler {
        public SettingNotifyUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{9};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/notify")) {
                return new l3(str, 9, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 9) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            oq4.l.h(URISpanHandlerSet.this.f50999a, "setting", ".ui.setting.SettingsNotificationUI");
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://setting/notify")) {
                return false;
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            Intent intent = new Intent();
            intent.addFlags(67108864);
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, "setting", ".ui.setting.SettingsNotificationUI", intent, null);
            return true;
        }
    }

    @g0
    public class SettingPluginLomoUriSpanHandler extends BaseUriSpanHandler {
        public SettingPluginLomoUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{12};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/plugin/lomo")) {
                return new l3(str, 12, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 12) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            Intent intent = new Intent();
            intent.putExtra("Contact_User", "weibo");
            oq4.l.j(URISpanHandlerSet.this.f50999a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://setting/plugin/lomo")) {
                return false;
            }
            Intent intent = new Intent();
            intent.putExtra("Contact_User", "weibo");
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            return true;
        }
    }

    @g0
    public class SettingPluginQQMailUriSpanHandler extends BaseUriSpanHandler {
        public SettingPluginQQMailUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{10};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/plugin/qqmail")) {
                return new l3(str, 10, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 10) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            Intent intent = new Intent();
            intent.putExtra("Contact_User", "qqmail");
            oq4.l.j(URISpanHandlerSet.this.f50999a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://setting/plugin/qqmail")) {
                return false;
            }
            Intent intent = new Intent();
            intent.putExtra("Contact_User", "qqmail");
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            return true;
        }
    }

    @g0
    public class SettingPluginQQMsgUriSpanHandler extends BaseUriSpanHandler {
        public SettingPluginQQMsgUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{13};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/plugin/qqmsg")) {
                return new l3(str, 13, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class SettingPluginSxMsgUriSpanHandler extends BaseUriSpanHandler {
        public SettingPluginSxMsgUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{11};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/plugin/sxmsg")) {
                return new l3(str, 11, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class SettingPrivacyUriSpanHandler extends BaseUriSpanHandler {
        public SettingPrivacyUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{15};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://setting/privacy")) {
                return new l3(str, 15, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 15) {
                return false;
            }
            if (xVar != null) {
                xVar.a(l3Var);
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            oq4.l.h(URISpanHandlerSet.this.f50999a, "setting", ".ui.setting.SettingsPrivacyUI");
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            if (!str.equals("weixin://setting/privacy")) {
                return false;
            }
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.V6().o("tab_settings");
            }
            Intent intent = new Intent();
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, "setting", ".ui.setting.SettingsPrivacyUI", intent, null);
            return true;
        }
    }

    @g0
    public class StoryEntranceHandler extends BaseUriSpanHandler {
        public StoryEntranceHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{48};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 48 || TextUtils.isEmpty(l3Var.f426041f)) {
                return false;
            }
            if (xVar == null) {
                return true;
            }
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class TeenModeAgreeAuthorizationSpanHandler extends BaseUriSpanHandler {
        public TeenModeAgreeAuthorizationSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{64};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://teenagerModeAgreenAuthorization/")) {
                return new l3(str, 64, null);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x00a7  */
        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean d(android.view.View r18, xp4.l3 r19, com.tencent.mm.pluginsdk.ui.span.x r20) {
            /*
                r17 = this;
                r0 = r19
                int r1 = r0.f426039d
                r2 = 64
                if (r1 != r2) goto Laa
                r1 = 0
                java.lang.String r2 = "MicroMsg.URISpanHandlerSet"
                java.lang.String r3 = "TeenModeAgreeAuthorizationSpanHandler"
                com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
                java.lang.String r1 = r19.e()
                android.net.Uri.parse(r1)
                java.lang.String r1 = r19.e()
                java.lang.String r2 = r1.trim()
                java.lang.String r3 = "/"
                int r2 = r2.lastIndexOf(r3)
                r3 = 1
                int r2 = r2 + r3
                java.lang.String r1 = r1.substring(r2)
                r4 = 0
                long r1 = com.tencent.mm.sdk.platformtools.x8.U(r1, r4)
                int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r6 <= 0) goto La7
                java.lang.Class<r53.i3> r6 = r53.i3.class
                wg0.a r6 = rg0.j1.s(r6)
                r53.i3 r6 = (r53.i3) r6
                com.tencent.mm.plugin.messenger.foundation.u1 r6 = (com.tencent.mm.plugin.messenger.foundation.u1) r6
                com.tencent.mm.storage.k8 r6 = r6.Ka()
                java.lang.String r7 = r0.f426041f
                com.tencent.mm.storage.i8 r1 = r6.H2(r7, r1)
                long r6 = r1.P0()
                int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r2 <= 0) goto La7
                int r2 = r1.J0()
                r4 = r17
                com.tencent.mm.app.plugin.URISpanHandlerSet r5 = com.tencent.mm.app.plugin.URISpanHandlerSet.this
                java.lang.Class<l44.a0> r6 = l44.a0.class
                if (r2 != r3) goto L82
                bv4.m r2 = bv4.n0.c(r6)
                r6 = r2
                l44.a0 r6 = (l44.a0) r6
                android.content.Context r7 = r5.f50999a
                java.lang.String r8 = r0.f426041f
                java.lang.String r9 = nt0.w1.s()
                long r10 = r1.getCreateTime()
                long r12 = r1.P0()
                java.lang.String r14 = r1.j()
                java.lang.String r15 = r1.I0()
                java.lang.Boolean r16 = java.lang.Boolean.TRUE
                r6.Nf(r7, r8, r9, r10, r12, r14, r15, r16)
                goto La9
            L82:
                bv4.m r2 = bv4.n0.c(r6)
                r6 = r2
                l44.a0 r6 = (l44.a0) r6
                android.content.Context r7 = r5.f50999a
                java.lang.String r8 = nt0.w1.s()
                java.lang.String r9 = r0.f426041f
                long r10 = r1.getCreateTime()
                long r12 = r1.P0()
                java.lang.String r14 = r1.j()
                java.lang.String r15 = r1.I0()
                java.lang.Boolean r16 = java.lang.Boolean.TRUE
                r6.Nf(r7, r8, r9, r10, r12, r14, r15, r16)
                goto La9
            La7:
                r4 = r17
            La9:
                return r3
            Laa:
                r4 = r17
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.plugin.URISpanHandlerSet.TeenModeAgreeAuthorizationSpanHandler.d(android.view.View, xp4.l3, com.tencent.mm.pluginsdk.ui.span.x):boolean");
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class TodoSystemMsgUrlSpanHandler extends BaseUriSpanHandler {
        public TodoSystemMsgUrlSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            i8 i8Var = l3Var.f426050o;
            return i8Var != null && i8Var.m2();
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{54};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://roomtoolstodo?")) {
                return new l3(str, 54, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            boolean zJ;
            if (l3Var.f426039d != 54) {
                return false;
            }
            m2.j("MicroMsg.URISpanHandlerSet", "handleClickTodoSystemMsgUrl", null);
            try {
                Uri uri = Uri.parse(l3Var.e());
                String str = l3Var.f426044i;
                String queryParameter = uri.getQueryParameter("todoid");
                uri.getQueryParameter("related_msgid");
                String queryParameter2 = uri.getQueryParameter(d4.COL_USERNAME);
                String queryParameter3 = uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
                rm.c cVarG0 = ((nm.j) n0.c(nm.j.class)).fa().G0(str, queryParameter);
                if (x8.D0("roomannouncement@app.origin", queryParameter2)) {
                    km.j0.d(a3.f181960a, str, true);
                } else {
                    j11.w0 w0Var = new j11.w0();
                    w0Var.f275950a = queryParameter2;
                    w0Var.f275960f = queryParameter3;
                    w0Var.f275967k = d5.CTRL_INDEX;
                    w0Var.f275976t = str;
                    ((nm.j) n0.c(nm.j.class)).aa(w0Var, cVarG0);
                    ((oc) ((b5) n0.c(b5.class))).Ia(URISpanHandlerSet.this.f50999a, w0Var);
                }
                boolean zE = km.j0.e(cVarG0);
                if (zE) {
                    zJ = km.j0.j(cVarG0);
                    if (zJ) {
                        NotifyGroupTodoEvent notifyGroupTodoEvent = new NotifyGroupTodoEvent();
                        ql qlVar = notifyGroupTodoEvent.f51891g;
                        qlVar.f213924a = 3;
                        qlVar.f213925b = cVarG0.field_roomname;
                        qlVar.f213926c = queryParameter;
                        notifyGroupTodoEvent.b(Looper.getMainLooper());
                    }
                } else {
                    zJ = false;
                }
                k0.a(str, x8.D0("roomannouncement@app.origin", queryParameter2) ? 1 : 0, 2, queryParameter, queryParameter2);
                m2.j("MicroMsg.URISpanHandlerSet", "handleClickTodoSystemMsgUrl stoTodo(%s %s %s) update finish(%s)", Boolean.valueOf(x8.K0(queryParameter)), Boolean.valueOf(x8.K0(queryParameter2)), Boolean.valueOf(zE), Boolean.valueOf(zJ));
            } catch (Exception e16) {
                m2.e("MicroMsg.URISpanHandlerSet", "handle click link error: %s, url: %s", e16.getMessage(), l3Var.e());
            }
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class TopicSpanHandler extends BaseUriSpanHandler {
        public TopicSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{58};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r5v14 */
        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean d(android.view.View r17, xp4.l3 r18, com.tencent.mm.pluginsdk.ui.span.x r19) {
            /*
                Method dump skipped, instructions count: 339
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.plugin.URISpanHandlerSet.TopicSpanHandler.d(android.view.View, xp4.l3, com.tencent.mm.pluginsdk.ui.span.x):boolean");
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }

        public final String g(int i16, String str, int i17) {
            String[] strArrSplit;
            if (i16 == 3 && !TextUtils.isEmpty(str) && (strArrSplit = str.split("#")) != null && strArrSplit.length >= 2) {
                String str2 = strArrSplit[1];
                if ((TextUtils.isEmpty(str2) || TextUtils.equals("0", str2)) && i17 != 0) {
                    m2.j("MicroMsg.WebSearch.WebSearchReportLogic", "need correct feeId", null);
                    SnsInfo snsInfoG1 = l4.ic().G1(i17);
                    if (snsInfoG1 != null) {
                        long j16 = snsInfoG1.field_snsId;
                        if (j16 != 0) {
                            strArrSplit[1] = pw3.x0.t0(j16);
                            StringBuilder sb6 = new StringBuilder();
                            for (int i18 = 0; i18 < strArrSplit.length; i18++) {
                                sb6.append(strArrSplit[i18]);
                                if (i18 != strArrSplit.length - 1) {
                                    sb6.append("#");
                                }
                            }
                            return sb6.toString();
                        }
                    }
                }
            }
            return str;
        }

        public void h(View view, l3 l3Var, String str, int i16, int i17) {
            int i18;
            String strG;
            int i19;
            w66 w66Var = (w66) ((y80.e) ((z80.e) n0.c(z80.e.class))).Ba(1, view);
            m2.j("MicroMsg.URISpanHandlerSet", "TopicSpanHandler click %s %s", l3Var.e(), w66Var);
            long jE = kc.e();
            if (w66Var != null) {
                i18 = w66Var.f413193e;
                String str2 = w66Var.f413194f;
                long j16 = w66Var.f413195g;
                i19 = w66Var.f413196h;
                strG = g(i18, str2, w66Var.f413198m);
                jE = j16;
            } else {
                i18 = 0;
                strG = "";
                i19 = 0;
            }
            String strE = l3Var.e();
            WCTopicSearchContentActionStruct wCTopicSearchContentActionStruct = new WCTopicSearchContentActionStruct();
            wCTopicSearchContentActionStruct.f59223d = 1L;
            wCTopicSearchContentActionStruct.f59224e = kc.e();
            wCTopicSearchContentActionStruct.f59225f = 1L;
            if (!TextUtils.isEmpty(strE) && strE.startsWith("#")) {
                strE = strE.substring(1);
            }
            wCTopicSearchContentActionStruct.f59226g = wCTopicSearchContentActionStruct.b("ResultQuery", strE, true);
            wCTopicSearchContentActionStruct.f59227h = i18;
            wCTopicSearchContentActionStruct.f59228i = wCTopicSearchContentActionStruct.b("ShareSceneId", strG, true);
            wCTopicSearchContentActionStruct.f59229j = jE;
            wCTopicSearchContentActionStruct.f59230k = i19;
            wCTopicSearchContentActionStruct.f59231l = wCTopicSearchContentActionStruct.b("SearchSessionId", str, true);
            wCTopicSearchContentActionStruct.f59232m = i16;
            wCTopicSearchContentActionStruct.f59233n = i17;
            wCTopicSearchContentActionStruct.k();
            e3.m(wCTopicSearchContentActionStruct);
        }
    }

    @g0
    /* loaded from: classes10.dex */
    public class TransferUriSpanHandler extends BaseUriSpanHandler {
        public TransferUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{39, 40, 41, 70, 42, 49, 56, 63};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://wcpay/transfer/retrysendmsg")) {
                return new l3(str, 39, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://wcpay/transfer/rebacksendmsg")) {
                return new l3(str, 40, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://wcpay/transfer/watchbalance")) {
                return new l3(str, 41, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://wcpay/transfer/watchotheraccount")) {
                return new l3(str, 70, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://wcpay/transfer/watchlqt")) {
                return new l3(str, 42, null);
            }
            if (str.trim().toLowerCase().startsWith("wechat://wcpay/transfer/transferquery")) {
                return new l3(str, 49, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://wxpay/transfer/remindrcvmsg")) {
                return new l3(str, 56, null);
            }
            if (str.trim().toLowerCase().startsWith("weixin://wxpay/transfer/transfer_overtime")) {
                return new l3(str, 63, null);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x0230  */
        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean d(android.view.View r21, xp4.l3 r22, com.tencent.mm.pluginsdk.ui.span.x r23) {
            /*
                Method dump skipped, instructions count: 610
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.plugin.URISpanHandlerSet.TransferUriSpanHandler.d(android.view.View, xp4.l3, com.tencent.mm.pluginsdk.ui.span.x):boolean");
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class UnKnowToUrlSpanHandler extends BaseUriSpanHandler {
        public UnKnowToUrlSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{2147483646};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 2147483646) {
                return false;
            }
            Object obj = l3Var.f426040e;
            if (obj instanceof Bundle) {
                String string = ((Bundle) obj).getString("rawUrl");
                if (x8.K0(string)) {
                    m2.j("MicroMsg.URISpanHandlerSet", "TYPE_UNKNOW_TO_URL url == null", null);
                } else {
                    c01.b.c(a3.f181960a, string, 0, true);
                }
            } else {
                m2.j("MicroMsg.URISpanHandlerSet", "TYPE_UNKNOW_TO_URL hrefInfo.getData() no instanceof Bundle", null);
            }
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class UpgradeAssociateChatRoomUrlSpanHandler extends BaseUriSpanHandler {
        public UpgradeAssociateChatRoomUrlSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{53};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("weixin://weixingroupupdate?")) {
                return new l3(str, 53, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            String queryParameter;
            if (l3Var.f426039d != 53) {
                return false;
            }
            m2.j("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl", null);
            try {
                queryParameter = Uri.parse(l3Var.e()).getQueryParameter("roomname");
            } catch (Exception e16) {
                e = e16;
            }
            if (x8.K0(queryParameter)) {
                m2.s("MicroMsg.URISpanHandlerSet", "Username is null.", null);
                return true;
            }
            if (d3.E4(queryParameter)) {
                com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(queryParameter);
                if (e2VarG0 == null) {
                    m2.e("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl %s member is null", queryParameter);
                    return true;
                }
                int i16 = 3;
                Object[] objArr = new Object[3];
                objArr[0] = queryParameter;
                objArr[1] = Integer.valueOf(e2VarG0.field_chatroomStatus);
                String str = e2VarG0.field_roomowner;
                if (str == null) {
                    str = "";
                }
                objArr[2] = str;
                m2.j("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl room:%s chatroomStatus:%s owener:%s", objArr);
                boolean z16 = e2VarG0.field_memberCount >= s1.q();
                boolean zD = b2.D(queryParameter);
                URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
                try {
                    if (zD) {
                        if (!e2VarG0.R0(w1.s())) {
                            m2.j("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl\uff1ano owner", null);
                            Context context = uRISpanHandlerSet.f50999a;
                            if (context != null) {
                                e1.D(context, context.getString(R.string.b0e), "", uRISpanHandlerSet.f50999a.getString(R.string.f46425vi), false, null);
                            } else {
                                m2.e("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl\uff1amContext is null", null);
                            }
                            if (!z16) {
                                i16 = 1;
                            }
                            ManagerRoomByWeworkUI.K6(queryParameter, 2, 2, i16);
                            return true;
                        }
                    } else if (b2.C(queryParameter) && !e2VarG0.R0(w1.s())) {
                        m2.j("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl\uff1aisAssociateChatRoom ", null);
                        Context context2 = uRISpanHandlerSet.f50999a;
                        if (context2 != null) {
                            e1.D(context2, context2.getString(R.string.b0b), "", uRISpanHandlerSet.f50999a.getString(R.string.f46425vi), false, null);
                        } else {
                            m2.e("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl\uff1amContext is null", null);
                        }
                        return true;
                    }
                    if (z16) {
                        m2.j("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl\uff1aexceed maxnum", null);
                        Context context3 = uRISpanHandlerSet.f50999a;
                        if (context3 != null) {
                            e1.D(context3, context3.getString(R.string.b0c), "", uRISpanHandlerSet.f50999a.getString(R.string.f46425vi), false, null);
                        } else {
                            m2.e("MicroMsg.URISpanHandlerSet", "handleClickUpgradeAssociateChatRoomUrl\uff1amContext is null", null);
                        }
                        ManagerRoomByWeworkUI.K6(queryParameter, 2, 2, 2);
                        return true;
                    }
                    ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
                    jc3.i.ga().a(25);
                    ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
                    jc3.i.ga().a(26);
                    ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
                    jc3.i.ga().a(27);
                    Intent intent = new Intent();
                    intent.setClass(a3.f181960a, ManagerRoomByWeworkUI.class);
                    intent.addFlags(268435456);
                    intent.putExtra("RoomInfo_Id", queryParameter);
                    intent.putExtra("upgrade_openim_room_from_scene", 2);
                    Context context4 = a3.f181960a;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context4, arrayList.toArray(), "com/tencent/mm/app/plugin/URISpanHandlerSet$UpgradeAssociateChatRoomUrlSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context4.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context4, "com/tencent/mm/app/plugin/URISpanHandlerSet$UpgradeAssociateChatRoomUrlSpanHandler", "handleSpanClick", "(Landroid/view/View;Lcom/tencent/mm/pluginsdk/ui/applet/HrefInfo;Lcom/tencent/mm/pluginsdk/ui/span/MMSpanClickCallback;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception e17) {
                    e = e17;
                    m2.e("MicroMsg.URISpanHandlerSet", "handle click link error: %s, url: %s", e.getMessage(), l3Var.e());
                    return true;
                }
            }
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class VerifyContactUriSpanHandler extends BaseUriSpanHandler {
        public VerifyContactUriSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            i8 i8Var = l3Var.f426050o;
            return i8Var != null && i8Var.m2();
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{4};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://findfriend/verifycontact")) {
                return new l3(str, 4, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 4) {
                return false;
            }
            if (xVar == null) {
                return true;
            }
            xVar.a(l3Var);
            xVar.b(l3Var);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class VoipCallAgainUrilSpanHandler extends BaseUriSpanHandler {
        public VoipCallAgainUrilSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{38};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://voip/callagain/")) {
                return new l3(str, 38, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 38) {
                return false;
            }
            Uri uri = Uri.parse(l3Var.e());
            String queryParameter = uri.getQueryParameter(d4.COL_USERNAME);
            String queryParameter2 = uri.getQueryParameter("isvideocall");
            VoipEvent voipEvent = new VoipEvent();
            x00 x00Var = voipEvent.f52286g;
            x00Var.f214525b = 5;
            x00Var.f214528e = queryParameter;
            x00Var.f214527d = URISpanHandlerSet.this.f50999a;
            VoipExceptionReportStruct voipExceptionReportStruct = new VoipExceptionReportStruct();
            voipExceptionReportStruct.f58835e = 1L;
            voipExceptionReportStruct.k();
            if (queryParameter == null || queryParameter.equals("") || !queryParameter.equals(l3Var.f426041f)) {
                return false;
            }
            if (queryParameter2 == null || !queryParameter2.equals("true")) {
                x00Var.f214529f = 4;
            } else {
                x00Var.f214529f = 2;
            }
            voipEvent.e();
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class VoipDetailUriSpanHandler extends BaseUriSpanHandler {
        public VoipDetailUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{72};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://jump/voipdetail")) {
                return new l3(str, 72, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            i8 i8Var;
            if (l3Var.f426039d != 72 || ((i8Var = l3Var.f426050o) != null && !i8Var.m2())) {
                return false;
            }
            String queryParameter = Uri.parse(l3Var.e()).getQueryParameter("data");
            Intent intent = new Intent();
            intent.putExtra("userInfos", queryParameter);
            URISpanHandlerSet uRISpanHandlerSet = URISpanHandlerSet.this;
            if (uRISpanHandlerSet.f50999a instanceof Service) {
                intent.addFlags(268435456);
            }
            oq4.l.j(uRISpanHandlerSet.f50999a, "account", "com.tencent.mm.voipmp.support.VoipDetailActivity", intent, null);
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class WeTypeSpanHandler extends BaseUriSpanHandler {
        public WeTypeSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{71};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().startsWith("weixin://wetype/")) {
                return new l3(str, 71, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            if (l3Var.f426039d != 71) {
                return false;
            }
            m2.j("MicroMsg.URISpanHandlerSet", "WeTypeSpanHandler", null);
            try {
                lf0.g gVar = new lf0.g("{\"wetype\":{\"scene\":2}}");
                m2.j("MicroMsg.URISpanHandlerSet", "query:%s", gVar.toString());
                ((h1) ((i90.x0) n0.c(i90.x0.class))).Fa(URISpanHandlerSet.this.f50999a, gVar.toString());
            } catch (lf0.f e16) {
                m2.n("MicroMsg.URISpanHandlerSet", e16, "", new Object[0]);
            }
            VoiceToTextChatInterfaceStruct voiceToTextChatInterfaceStruct = new VoiceToTextChatInterfaceStruct();
            voiceToTextChatInterfaceStruct.f58775d = 3L;
            voiceToTextChatInterfaceStruct.k();
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    public class WeWorkUrlSpanHandler extends BaseUriSpanHandler {

        /* renamed from: a, reason: collision with root package name */
        public final String f51044a = "https://" + w9.a(R.string.fyv) + "/wework_admin/commdownload";

        public WeWorkUrlSpanHandler(URISpanHandlerSet uRISpanHandlerSet) {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{52};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("wxwork://jump?")) {
                return new l3(str, 52, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            String string;
            if (l3Var.f426039d == 52) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(l3Var.e()));
                intent.setPackage("com.tencent.wework");
                intent.setFlags(268435456);
                try {
                    ds.i0 i0Var = (ds.i0) n0.c(ds.i0.class);
                    Context context = a3.f181960a;
                    PackageManager packageManager = context.getPackageManager();
                    try {
                        string = packageManager.getApplicationInfo("com.tencent.wework", 0).loadLabel(packageManager).toString();
                    } catch (PackageManager.NameNotFoundException unused) {
                        string = null;
                    }
                    ((cs.c) i0Var).getClass();
                    boolean zU = com.tencent.mm.pluginsdk.model.app.w.u(context, intent, string, null, null);
                    if (!zU) {
                        c01.b.c(a3.f181960a, this.f51044a, 0, true);
                    }
                    m2.j("MicroMsg.URISpanHandlerSet", "WeWorkUrlSpanHandler result:%s", Boolean.valueOf(zU));
                    return true;
                } catch (Exception unused2) {
                }
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    @g0
    /* loaded from: classes7.dex */
    public class WxaShortLinkUriSpanHandler extends BaseUriSpanHandler {
        public WxaShortLinkUriSpanHandler() {
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean a(View view, l3 l3Var) {
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{60};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public l3 c(String str) {
            if (str.trim().toLowerCase().startsWith("mp://")) {
                return new l3(str, 60, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            m2.j("MicroMsg.URISpanHandlerSet", "[WxaShortLinkUriSpanHandler] handleSpanClick ", null);
            Object obj = l3Var.f426040e;
            if (obj instanceof Bundle) {
                Bundle bundle = (Bundle) obj;
                String strD = "";
                String string = bundle.getString("key_wxa_short_link_launch_scene", "");
                int i16 = bundle.getInt("key_wxa_short_link_launch_chat_type", -1);
                if (string.isEmpty()) {
                    m2.j("MicroMsg.URISpanHandlerSet", "[WxaShortLinkUriSpanHandler] scene is null ", null);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                } else {
                    com.tencent.mm.pluginsdk.ui.span.j1 j1VarValueOf = com.tencent.mm.pluginsdk.ui.span.j1.valueOf(string);
                    m2.j("MicroMsg.URISpanHandlerSet", "[WxaShortLinkUriSpanHandler] sceneName=%s  scene=%d  preScene=%d", string, Integer.valueOf(j1VarValueOf.f180788d), Integer.valueOf(j1VarValueOf.f180789e));
                    r0 r0Var = (r0) n0.c(r0.class);
                    Context context = URISpanHandlerSet.this.f50999a;
                    String url = l3Var.e();
                    if (x8.K0(l3Var.d())) {
                        String str2 = l3Var.f426042g;
                        if (str2 != null) {
                            strD = str2;
                        } else {
                            String str3 = l3Var.f426041f;
                            if (str3 != null) {
                                strD = str3;
                            }
                        }
                    } else {
                        strD = l3Var.d();
                    }
                    ((ac1.z) r0Var).getClass();
                    kotlin.jvm.internal.o.g(context, "context");
                    kotlin.jvm.internal.o.g(url, "url");
                    int i17 = AppBrandCheckWxaShortLinkUI.f84106h;
                    if (!wk5.n0.K(url)) {
                        Intent intent = new Intent(context, (Class<?>) AppBrandCheckWxaShortLinkUI.class);
                        intent.putExtra("url", url);
                        intent.putExtra("senderUsername", strD);
                        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, j1VarValueOf.name());
                        intent.putExtra("need_check", true);
                        intent.putExtra("chatType", i16);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandCheckWxaShortLinkUI$Companion", "startCheckLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/pluginsdk/ui/span/WxaShortLinkScene$SCENE;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(context, "com/tencent/mm/plugin/appbrand/ui/AppBrandCheckWxaShortLinkUI$Companion", "startCheckLink", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/pluginsdk/ui/span/WxaShortLinkScene$SCENE;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                }
            } else {
                m2.j("MicroMsg.URISpanHandlerSet", "[WxaShortLinkUriSpanHandler] HrefInfo has not data", null);
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            return false;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    }

    public URISpanHandlerSet(Context context) {
        this.f50999a = null;
        this.f50999a = context == null ? a3.f181960a : null;
    }
}
