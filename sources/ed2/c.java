package ed2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.Map;
import nt0.w1;
import pp2.f5;
import rn0.q;
import ux1.o;
import v52.f1;
import wq4.if2;
import wq4.jp1;
import wq4.s12;
import wq4.zg0;
import wq4.zx3;
import xb5.z;
import zb5.e0;

/* loaded from: classes7.dex */
public final class c extends l44.c {
    public static final void l(c cVar, l44.a aVar, s12 s12Var) {
        String string;
        cVar.getClass();
        m2.j("Finder.FinderLiveAuthorizationFiller", "handleCellClick", null);
        Context context = aVar.f295740g.getContext();
        long jY = v.Y(s12Var.getString(2));
        long jY2 = v.Y(s12Var.getString(0));
        String strLc = ((w6) ((f5) n0.c(f5.class))).lc(3, 2, 65);
        Intent intent = new Intent();
        intent.putExtra("CURRENT_FEED_ID", jY);
        String str = o.f376765h;
        if (str == null) {
            str = "";
        }
        intent.putExtra("key_enter_live_param_share_username", str);
        intent.putExtra("key_enter_live_param_from_share_scene", 0);
        intent.putExtra("key_enter_live_param_from_share_scene_new", 1);
        intent.putExtra("key_enter_live_param_visitor_enter_scene", 1);
        intent.putExtra("key_enter_live_param_bind_type", s12Var.getInteger(19));
        String string2 = s12Var.getString(20);
        if (string2 == null) {
            string2 = "";
        }
        intent.putExtra("key_enter_live_param_by_biz_username", string2);
        String string3 = s12Var.getString(21);
        if (string3 == null) {
            string3 = "";
        }
        intent.putExtra("key_enter_live_param_by_biz_nickname", string3);
        String string4 = s12Var.getString(5);
        if (string4 == null || string4.length() == 0) {
            String string5 = s12Var.getString(11);
            string = !(string5 == null || string5.length() == 0) ? s12Var.getString(11) : "";
        } else {
            string = s12Var.getString(5);
        }
        intent.putExtra("key_enter_live_cover_url", string);
        int i16 = z.f422320a;
        intent.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_SOURCE", 7);
        String string6 = s12Var.getString(28);
        if (!(string6 == null || string6.length() == 0)) {
            String string7 = s12Var.getString(31);
            if (!(string7 == null || string7.length() == 0) && kotlin.jvm.internal.o.b(s12Var.getString(31), "1")) {
                if2 if2Var = new if2();
                if2Var.f401529e = s12Var.getString(28);
                if2Var.f401528d = s12Var.getString(27);
                if2Var.f401531g = s12Var.getString(30);
                if2Var.f401530f = s12Var.getString(29);
                intent.putExtra("KEY_ENTER_LIVE_PARAM_OLYMPIC_FIRE_AUTHOR_INFO", if2Var.toByteArray());
            }
        }
        if (((jp1) s12Var.getCustom(24)) != null) {
            g0.INSTANCE.B(1552L, 93L, 1L);
        } else {
            g0.INSTANCE.B(1552L, 94L, 1L);
        }
        zx3 zx3Var = new zx3();
        zx3Var.set(0, Long.valueOf(jY));
        zx3Var.set(1, Long.valueOf(jY2));
        String string8 = s12Var.getString(12);
        if (string8 == null) {
            string8 = "";
        }
        zx3Var.set(2, string8);
        String string9 = s12Var.getString(1);
        if (string9 == null) {
            string9 = "";
        }
        zx3Var.set(3, string9);
        zx3Var.set(4, "");
        zx3Var.set(5, s12Var.getString(4));
        zx3Var.set(6, (jp1) s12Var.getCustom(24));
        zg0 zg0Var = new zg0();
        zg0Var.set(0, strLc);
        zg0Var.set(1, "");
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        e0 e0Var = (e0) n0.c(e0.class);
        kotlin.jvm.internal.o.d(context);
        ((f1) e0Var).sa(context, intent, zx3Var, false, zg0Var, null);
    }

    @Override // l44.c
    public String b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = context.getString(R.string.egj);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // l44.c
    public void f(Context context, l44.b state, l44.a aVar) {
        Map mapC;
        String str;
        q qVarU;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(state, "state");
        if (aVar == null) {
            return;
        }
        tn0.e eVar = (tn0.e) aVar.f295734a.x(tn0.e.class);
        boolean zEquals = w1.s().equals(aVar.f295739f);
        if (eVar == null || (mapC = da.c(eVar.f365978e, "content", null)) == null || (str = (String) mapC.get(".content")) == null || (qVarU = q.u(str)) == null) {
            return;
        }
        pp2.c cVar = (pp2.c) qVarU.x(pp2.c.class);
        s12 s12Var = cVar != null ? cVar.f329411b : null;
        m2.j("FinderAuthorizationFiller", "onFill, state:" + state + ", isWard:" + zEquals + ", piece.referMsg:" + eVar.f365978e, null);
        if (zEquals) {
            Context context2 = aVar.f295740g.getContext();
            int iOrdinal = state.ordinal();
            if (iOrdinal == 0) {
                aVar.f295741h.setText(context2.getResources().getString(R.string.f7e));
                n(aVar, s12Var, false);
                return;
            }
            if (iOrdinal == 1) {
                aVar.f295741h.setText(context2.getResources().getString(R.string.f76));
                n(aVar, s12Var, false);
                return;
            } else if (iOrdinal == 2) {
                aVar.f295741h.setText(context2.getResources().getString(R.string.f7a));
                n(aVar, s12Var, true);
                return;
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                aVar.f295741h.setText(context2.getResources().getString(R.string.f79));
                n(aVar, s12Var, false);
                return;
            }
        }
        Context context3 = aVar.f295740g.getContext();
        int iOrdinal2 = state.ordinal();
        if (iOrdinal2 == 0) {
            aVar.f295740g.setText(context3.getResources().getString(R.string.egc));
            aVar.f295741h.setText(context3.getResources().getString(R.string.f7c));
        } else if (iOrdinal2 == 1) {
            aVar.f295741h.setText(context3.getResources().getString(R.string.f76));
        } else if (iOrdinal2 == 2) {
            aVar.f295741h.setText(context3.getResources().getString(R.string.f7_));
        } else if (iOrdinal2 == 3) {
            aVar.f295741h.setText(context3.getResources().getString(R.string.f78));
        }
        if (s12Var != null) {
            vu0.a aVarB = vu0.a.b();
            String string = s12Var.getString(11);
            if (string == null) {
                string = "";
            }
            aVarB.g(string, aVar.f295743j);
            aVar.f295745l.setText(s12Var.getString(4));
            aVar.f295742i.setOnClickListener(new a(this, aVar, s12Var));
            aVar.f295744k.setVisibility(8);
        }
    }

    public final void n(l44.a aVar, s12 s12Var, boolean z16) {
        if (s12Var != null) {
            vu0.a aVarB = vu0.a.b();
            String string = s12Var.getString(11);
            if (string == null) {
                string = "";
            }
            aVarB.g(string, aVar.f295743j);
            aVar.f295745l.setText(s12Var.getString(4));
            aVar.f295744k.setVisibility(8);
            if (z16) {
                aVar.f295742i.setOnClickListener(new b(this, aVar, s12Var));
            }
        }
    }
}
