package aa4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import ht4.x0;
import ht4.y0;
import java.util.HashMap;
import nt0.w1;
import r53.i3;
import rg0.j1;
import tw4.e1;
import wq4.pw2;
import wq4.rw4;

/* loaded from: classes7.dex */
public class b implements vo4.a, x0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f2070d;

    /* renamed from: e, reason: collision with root package name */
    public d3 f2071e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f2072f;

    /* renamed from: g, reason: collision with root package name */
    public CheckBoxPreference f2073g;

    public b(Context context) {
        this.f2070d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, d3 d3Var, boolean z16, int i16) {
        this.f2072f = rVar;
        this.f2071e = d3Var;
        h0 h0Var = (h0) rVar;
        h0Var.g(R.xml.f50379a2);
        j1.u().d().a(this);
        this.f2073g = (CheckBoxPreference) h0Var.h("contact_info_top_story_not_disturb");
        d();
        return true;
    }

    public final void a(boolean z16) {
        int iO = w1.o();
        j1.u().d().w(34, Integer.valueOf(z16 ? iO & (-67108865) : iO | 67108864));
        rw4 rw4Var = new rw4();
        rw4Var.f409365d = 67108864;
        rw4Var.f409366e = !z16 ? 1 : 0;
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new s53.h0(39, rw4Var));
        d();
        if (!z16) {
            ((u1) ((i3) j1.s(i3.class))).ga().k("topstoryapp");
            return;
        }
        if (((u1) ((i3) j1.s(i3.class))).ga().p("topstoryapp") == null) {
            p3 p3Var = new p3();
            p3Var.e2("topstoryapp");
            p3Var.t1(this.f2070d.getString(R.string.f46967bj2));
            boolean z17 = x8.f182599a;
            p3Var.u1(System.currentTimeMillis());
            p3Var.P1(0);
            p3Var.b2(0);
            ((u1) ((i3) j1.s(i3.class))).ga().I(p3Var);
        }
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean zEquals = "contact_info_go_to_top_story".equals(str);
        Context context = this.f2070d;
        if (zEquals) {
            wu0.g gVar = o94.u.f317452a;
            o94.u.u(context, 0, new Bundle(), "", new HashMap());
        } else {
            if ("contact_info_top_story_install".equals(str)) {
                a(true);
            } else if ("contact_info_top_story_uninstall".equals(str)) {
                e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new a(this), null);
            } else if ("contact_info_top_story_not_disturb".equals(str)) {
                int iP = w1.p();
                j1.u().d().w(40, Integer.valueOf(this.f2073g.V() ? iP & (-16777217) : iP | TPMediaCodecProfileLevel.HEVCMainTierLevel62));
                pw2 pw2Var = new pw2();
                pw2Var.f407714d = 55;
                pw2Var.f407715e = this.f2073g.V() ? 2 : 1;
                ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new s53.h0(55, pw2Var));
            }
        }
        return false;
    }

    public final void d() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((h0) this.f2072f).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f2071e.h1(), this.f2071e.l2(), this.f2070d.getString(R.string.f46967bj2));
        if ((w1.o() & 67108864) == 0) {
            helperHeaderPreference.V(1);
            ((h0) this.f2072f).m("contact_info_top_story_install", true);
            ((h0) this.f2072f).m("contact_info_top_story_uninstall", false);
            ((h0) this.f2072f).m("contact_info_go_to_top_story", false);
            ((h0) this.f2072f).m("contact_info_top_story_not_disturb", false);
        } else {
            helperHeaderPreference.V(0);
            ((h0) this.f2072f).m("contact_info_top_story_install", false);
            ((h0) this.f2072f).m("contact_info_top_story_uninstall", true);
            ((h0) this.f2072f).m("contact_info_go_to_top_story", true);
            ((h0) this.f2072f).m("contact_info_top_story_not_disturb", true);
        }
        if ((w1.p() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0) {
            this.f2073g.W(true);
        } else {
            this.f2073g.W(false);
        }
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        int iO1 = x8.o1(obj, 0);
        if (y0Var != j1.u().d() || iO1 <= 0) {
            return;
        }
        if (iO1 == 40 || iO1 == 34 || iO1 == 7) {
            d();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        j1.u().d().e(this);
        return true;
    }
}
