package gh3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppSubscribeUI;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.r9;
import ht4.x0;
import ht4.y0;
import java.util.ArrayList;
import java.util.Collections;
import nt0.b2;
import nt0.w1;
import r53.i3;
import rd5.t0;
import rg0.j1;
import tw4.e1;
import vr.v1;
import wq4.pw2;

/* loaded from: classes7.dex */
public class h implements vo4.a, x0 {

    /* renamed from: d */
    public com.tencent.mm.ui.base.preference.r f247168d;

    /* renamed from: e */
    public final Context f247169e;

    /* renamed from: f */
    public d3 f247170f;

    /* renamed from: g */
    public boolean f247171g;

    /* renamed from: h */
    public boolean f247172h;

    /* renamed from: i */
    public long f247173i;

    public h(Context context) {
        this.f247169e = context;
    }

    public static void a(boolean z16) {
        int iP = w1.p();
        j1.u().d().w(40, Integer.valueOf(z16 ? iP & (-1025) : iP | 1024));
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new lv0.o(26, z16 ? 2 : 1));
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, d3.n4(d3Var.h1()));
        j1.u().d().a(this);
        this.f247170f = d3Var;
        this.f247168d = rVar;
        this.f247173i = w1.j();
        Context context = this.f247169e;
        if (context instanceof Activity) {
            g0.INSTANCE.c(15413, 16, "", "", "", "", "", 0, 0, ((Activity) context).getIntent().getStringExtra("reportSessionId"));
        }
        e();
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_readerappnews_view");
        Context context = this.f247169e;
        if (zEquals) {
            Intent intent = new Intent(context, (Class<?>) ReaderAppUI.class);
            intent.putExtra("type", 20);
            intent.setFlags(67108864);
            Context context2 = this.f247169e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/readerapp/ui/ContactWidgetReaderAppNews", "gotoViewReaderapp", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/readerapp/ui/ContactWidgetReaderAppNews", "gotoViewReaderapp", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(R.anim.e4, R.anim.ed);
            }
            ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).Ca();
            return true;
        }
        if (str.equals("contact_info_readerappnews_subscribe")) {
            Intent intent2 = new Intent(context, (Class<?>) ReaderAppSubscribeUI.class);
            Context context3 = this.f247169e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(context3, arrayList2.toArray(), "com/tencent/mm/plugin/readerapp/ui/ContactWidgetReaderAppNews", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context3, "com/tencent/mm/plugin/readerapp/ui/ContactWidgetReaderAppNews", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("contact_info_readerappnews_help")) {
            Intent intent3 = new Intent();
            intent3.putExtra("rawUrl", "https://ifeedback.qq.com/platform/feedback?app_id=1078&uin=test");
            intent3.putExtra("geta8key_scene", 79);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent3, null);
        }
        if (str.equals("contact_info_readerappnews_clear_data")) {
            e1.z(context, context.getString(R.string.bcv), "", context.getString(R.string.sl), context.getString(R.string.sg), new c(this), null);
            return true;
        }
        if (str.equals("contact_info_readerappnews_recv_remind")) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((h0) this.f247168d).h(str);
            boolean z17 = (w1.p() & 1024) == 0;
            if (z17) {
                g0.INSTANCE.c(15413, 6, "", "");
            } else {
                g0.INSTANCE.c(15413, 7, "", "");
            }
            if (checkBoxPreference != null) {
                checkBoxPreference.W(!z17);
            }
            a(!z17);
            return true;
        }
        if (str.equals("contact_info_readerappnews_top")) {
            if (((CheckBoxPreference) ((h0) this.f247168d).h(str)).V()) {
                g0.INSTANCE.c(15413, 13);
                b2.q0("newsapp", true, true);
                this.f247172h = true;
            } else {
                g0.INSTANCE.c(15413, 14);
                b2.y0("newsapp", true, true);
                this.f247172h = false;
            }
            if (this.f247172h) {
                this.f247173i |= 8192;
            } else {
                this.f247173i &= -8193;
            }
            j1.u().d().x(y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(this.f247173i));
            mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", this.f247173i);
            int i16 = this.f247172h ? 1 : 2;
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 82;
            pw2Var.f407715e = i16;
            ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            m2.j("MicroMsg.ContactWidgetReaderAppNews", "switch ext change : isTop open = " + this.f247172h + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d, null);
            return true;
        }
        if (!str.equals("contact_info_readerappnews_mute")) {
            if (str.equals("contact_info_readerappnews_install")) {
                g0.INSTANCE.c(15413, 5, "", "");
                d(context, true, null);
                return true;
            }
            if (str.equals("contact_info_readerappnews_uninstall")) {
                e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.sl), context.getString(R.string.sg), new d(this), null);
                return true;
            }
            m2.e("MicroMsg.ContactWidgetReaderAppNews", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        if (b2.N(this.f247170f)) {
            g0.INSTANCE.c(15413, 11);
            b2.v0(this.f247170f, true);
            this.f247171g = false;
        } else {
            g0.INSTANCE.c(15413, 12);
            b2.m0(this.f247170f, true);
            this.f247171g = true;
        }
        if (this.f247171g) {
            this.f247173i |= 4096;
        } else {
            this.f247173i &= -4097;
        }
        j1.u().d().x(y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(this.f247173i));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", this.f247173i);
        int i17 = this.f247171g ? 1 : 2;
        pw2 pw2Var2 = new pw2();
        pw2Var2.f407714d = 81;
        pw2Var2.f407715e = i17;
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var2));
        m2.j("MicroMsg.ContactWidgetReaderAppNews", "switch ext change : isMute open = " + this.f247171g + " item value = " + pw2Var2.f407715e + " functionId = " + pw2Var2.f407714d, null);
        return true;
    }

    public void d(Context context, boolean z16, r9 r9Var) {
        ((t0) t0.f344539d).j(new g(this, e1.P(context, context.getString(R.string.yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null), new f(this, z16, context, r9Var)), 5000L);
    }

    public final void e() {
        int i16 = (w1.o() & 524288) == 0 ? 1 : 0;
        ((h0) this.f247168d).t();
        ((h0) this.f247168d).g(R.xml.z);
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((h0) this.f247168d).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f247170f.h1(), this.f247170f.l2(), this.f247169e.getString(R.string.bgc));
        helperHeaderPreference.V(i16);
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((h0) this.f247168d).h("contact_info_readerappnews_recv_remind");
        boolean z16 = (w1.p() & 1024) == 0;
        if (checkBoxPreference != null) {
            checkBoxPreference.W(z16);
        }
        ((CheckBoxPreference) ((h0) this.f247168d).h("contact_info_readerappnews_mute")).W(b2.N(this.f247170f));
        ((CheckBoxPreference) ((h0) this.f247168d).h("contact_info_readerappnews_top")).W(this.f247170f.z2());
        if (i16 != 0) {
            ((h0) this.f247168d).w("contact_info_readerappnews_install");
            return;
        }
        ((h0) this.f247168d).w("contact_info_readerappnews_subscribe");
        ((h0) this.f247168d).w("contact_info_readerappnews_view");
        ((h0) this.f247168d).w("contact_info_readerappnews_help");
        ((h0) this.f247168d).w("contact_info_readerappnews_clear_data");
        ((h0) this.f247168d).w("contact_info_readerappnews_uninstall");
        ((h0) this.f247168d).w("contact_info_readerappnews_recv_remind");
        ((h0) this.f247168d).w("contact_info_readerappnews_mute");
        ((h0) this.f247168d).w("contact_info_readerappnews_top");
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        int iO1 = x8.o1(obj, 0);
        if (y0Var != j1.u().d() || iO1 <= 0) {
            m2.e("MicroMsg.ContactWidgetReaderAppNews", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (iO1 == 40 || iO1 == 34 || iO1 == 7) {
            e();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        j1.u().d().e(this);
        ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).Ca();
        return true;
    }
}
