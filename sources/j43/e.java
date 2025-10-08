package j43;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.r9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import nt0.n8;

/* loaded from: classes7.dex */
public class e implements vo4.a, ht4.x0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f276665d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f276666e;

    /* renamed from: f, reason: collision with root package name */
    public d3 f276667f;

    public e(Context context) {
        new HashMap();
        this.f276666e = context;
    }

    public static void a() {
        h43.z zVarDa = h43.k0.da();
        if (zVarDa.f259068d.i("massendinfo", "delete from massendinfo")) {
            zVarDa.doNotify();
        }
        ((q3) n8.b().s()).k("masssendapp");
    }

    public static void d(Context context, boolean z16, r9 r9Var) {
        ((rd5.t0) rd5.t0.f344539d).j(new d(tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null), new c(z16, r9Var)), 1500L);
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, d3.W3(d3Var.h1()));
        n8.b().q().a(this);
        this.f276667f = d3Var;
        this.f276665d = rVar;
        ((com.tencent.mm.ui.base.preference.h0) rVar).g(R.xml.f50370u);
        e();
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_masssend_view");
        Context context = this.f276666e;
        if (zEquals) {
            Intent intent = new Intent(context, (Class<?>) MassSendHistoryUI.class);
            Context context2 = this.f276666e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/masssend/ui/ContactWidgetMassSend", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/masssend/ui/ContactWidgetMassSend", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("contact_info_masssend_clear_data")) {
            Context context3 = this.f276666e;
            tw4.e1.z(context3, context3.getString(R.string.bcu), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new a(this), null);
            return true;
        }
        if (str.equals("contact_info_masssend_install")) {
            d(context, true, null);
            return true;
        }
        if (!str.equals("contact_info_masssend_uninstall")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetMassSend", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        Context context4 = this.f276666e;
        tw4.e1.z(context4, context4.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new b(this), null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void e() {
        ?? r06 = (nt0.w1.o() & 65536) == 0 ? 1 : 0;
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f276665d).h("contact_info_masssend_header_helper");
        helperHeaderPreference.T(this.f276667f.h1(), this.f276667f.l2(), this.f276666e.getString(R.string.bex));
        helperHeaderPreference.V(r06);
        ((com.tencent.mm.ui.base.preference.h0) this.f276665d).m("contact_info_masssend_install", r06);
        ((com.tencent.mm.ui.base.preference.h0) this.f276665d).m("contact_info_masssend_view", r06 ^ 1);
        ((com.tencent.mm.ui.base.preference.h0) this.f276665d).m("contact_info_masssend_clear_data", r06 ^ 1);
        ((com.tencent.mm.ui.base.preference.h0) this.f276665d).m("contact_info_masssend_uninstall", r06 ^ 1);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = x8.o1(obj, 0);
        if (y0Var != n8.b().q() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetMassSend", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (iO1 == 40 || iO1 == 34 || iO1 == 7) {
            e();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        n8.b().q().e(this);
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
        return true;
    }
}
