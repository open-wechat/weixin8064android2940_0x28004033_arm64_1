package q52;

import android.app.Activity;
import android.content.Intent;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import dz0.d2;
import dz0.pa;
import org.json.JSONException;
import ph5.c1;
import pp2.k9;
import wq4.wy0;
import wq4.yy0;
import wq4.zy0;

/* loaded from: classes2.dex */
public class o {
    public static final void a(o oVar, Activity context, int i16, wy0 wy0Var, int i17) {
        oVar.getClass();
        int integer = wy0Var.getInteger(3);
        if (integer != 2) {
            if (integer != 3) {
                oVar.e(i16, false, true);
                return;
            } else {
                oVar.e(i16, true, true);
                return;
            }
        }
        zy0 zy0Var = (zy0) wy0Var.getCustom(2);
        if (zy0Var != null) {
            String str = (String) oVar.c(zy0Var).f319908e;
            kotlin.jvm.internal.o.g(context, "context");
            if (str == null || str.length() == 0) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent, i17);
        }
    }

    public static /* synthetic */ void k(o oVar, Activity activity, View view, String str, int i16, int i17, int i18, String str2, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report");
        }
        oVar.j(activity, view, str, i16, i17, (i19 & 32) != 0 ? 8 : i18, (i19 & 64) != 0 ? null : str2);
    }

    public final zn2.a b(wy0 wy0Var, l3 l3Var) {
        return new zn2.a(wy0Var.getString(0), wy0Var.getInteger(1) == 0 ? 6 : 0, wy0Var.getInteger(3) == 1, l3Var);
    }

    public final oh5.l c(zy0 zy0Var) {
        String string;
        try {
            StringBuilder sb6 = new StringBuilder("[getExtConfig] ext_params:");
            boolean z16 = true;
            sb6.append(zy0Var != null ? zy0Var.getString(1) : null);
            m2.j("FinderJumpErrHelper", sb6.toString(), null);
            if (zy0Var == null || (string = zy0Var.getString(1)) == null) {
                string = "";
            }
            lf0.g gVar = new lf0.g(string);
            Integer numValueOf = zy0Var != null ? Integer.valueOf(zy0Var.getInteger(0)) : null;
            if (numValueOf == null || numValueOf.intValue() != 1) {
                if (numValueOf == null || numValueOf.intValue() != 2) {
                    z16 = false;
                }
            }
            if (z16) {
                String string2 = gVar.getString("h5_wording");
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = gVar.getString("h5_link");
                if (string3 == null) {
                    string3 = "";
                }
                return new oh5.l(string2, string3);
            }
        } catch (Exception e16) {
            m2.e("FinderJumpErrHelper", "[getExtConfig] catch exception:" + e16.getMessage(), null);
        }
        return new oh5.l("", "");
    }

    public final void d(Activity context, int i16, String str, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("FinderJumpErrHelper", "[handleJumpError] errMsg: " + str, null);
        if (x8.K0(str)) {
            e(2, true, false);
            return;
        }
        try {
            lf0.g gVar = new lf0.g(str);
            int iOptInt = gVar.optInt("show_type");
            if (iOptInt == 0) {
                lf0.g gVarA = gVar.a("toast_config");
                kotlin.jvm.internal.o.d(gVarA);
                yy0 yy0VarG = g(gVarA);
                if (yy0VarG != null) {
                    i();
                    l(context, i16, yy0VarG, i17);
                    return;
                }
            } else if (iOptInt == 1) {
                qp2.m.f338759a.a(context, str, i17);
                e(3, false, false);
                return;
            }
        } catch (Exception e16) {
            m2.e("FinderJumpErrHelper", "[handleJumpError] catch exception:" + e16.getMessage(), null);
        }
        e(0, true, false);
    }

    public void e(int i16, boolean z16, boolean z17) {
        m2.j("FinderJumpErrHelper", "[handleOnEndCheck] enterType:" + i16 + " confirm:" + z16 + " fromDialog:" + z17, null);
    }

    public final wy0 f(lf0.g gVar) {
        try {
            String strOptString = gVar.optString("content");
            int iOptInt = gVar.optInt("button_style");
            int iOptInt2 = gVar.optInt("jump_type");
            lf0.g gVarB = gVar.b("ext_config");
            if (!(strOptString == null || strOptString.length() == 0)) {
                wy0 wy0Var = new wy0();
                wy0Var.set(0, strOptString);
                wy0Var.set(1, Integer.valueOf(iOptInt));
                wy0Var.set(3, Integer.valueOf(iOptInt2));
                wy0Var.set(2, gVarB != null ? h(gVarB) : null);
                return wy0Var;
            }
        } catch (Exception e16) {
            m2.e("FinderJumpErrHelper", "[jsonToJumpButton] catch exception:" + e16.getMessage(), null);
        }
        return null;
    }

    public final yy0 g(lf0.g gVar) {
        try {
            String strOptString = gVar.optString("msg");
            String strOptString2 = gVar.optString("cancel");
            String strOptString3 = gVar.optString("confirm");
            lf0.g gVarB = gVar.b("ext_config");
            lf0.e eVarF = gVar.f("buttons");
            yy0 yy0Var = new yy0();
            yy0Var.set(0, strOptString);
            yy0Var.set(1, strOptString2);
            yy0Var.set(2, strOptString3);
            yy0Var.set(3, gVarB != null ? h(gVarB) : null);
            int length = eVarF != null ? eVarF.length() : 0;
            for (int i16 = 0; i16 < length; i16++) {
                if (eVarF != null) {
                    wy0 wy0VarF = f(eVarF.k(i16));
                    if (wy0VarF != null) {
                        yy0Var.getList(4).add(wy0VarF);
                    }
                }
            }
            return yy0Var;
        } catch (JSONException e16) {
            m2.e("FinderJumpErrHelper", "[jsonToToastConfig] catch exception:" + e16.getMessage(), null);
            return null;
        }
    }

    public final zy0 h(lf0.g gVar) {
        try {
            int i16 = gVar.getInt("ext_type");
            byte[] bArrDecode = Base64.decode(gVar.getString("ext_params"), 0);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            String str = new String(bArrDecode, wk5.c.f393260a);
            zy0 zy0Var = new zy0();
            zy0Var.set(0, Integer.valueOf(i16));
            zy0Var.set(1, str);
            return zy0Var;
        } catch (Exception e16) {
            m2.e("FinderJumpErrHelper", "[jsonToToastExtConfig] catch exception:" + e16.getMessage(), null);
            return null;
        }
    }

    public void i() {
    }

    public final void j(Activity activity, View view, String str, int i16, int i17, int i18, String str2) {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, str);
        aVar.ae(view, i18, 25496);
        aVar.Xd(view, str2 == null || str2.length() == 0 ? c1.j(new oh5.l("describe_type", Integer.valueOf(i16)), new oh5.l("describe_reason", Integer.valueOf(i17))) : c1.j(new oh5.l("behaviour_copywriting", str2), new oh5.l("describe_reason", Integer.valueOf(i17))));
        k9 k9VarWc = ((d2) ((pa) bv4.n0.c(pa.class))).Wc(activity);
        aVar.da(view, new k(k9VarWc != null ? ((jz) k9VarWc).J3() : null));
    }

    public final void l(Activity context, int i16, yy0 toastConfig, int i17) {
        View view;
        int i18;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(toastConfig, "toastConfig");
        m2.j("FinderJumpErrHelper", "[showTipsDialog] buttons.size:" + toastConfig.getList(4).size(), null);
        boolean z16 = toastConfig.getList(4).size() > 1;
        int i19 = z16 ? 2 : 1;
        int i26 = i16 != 1 ? i16 != 2 ? 0 : 2 : 1;
        String string = toastConfig.getString(0);
        zy0 zy0Var = (zy0) toastConfig.getCustom(3);
        View viewInflate = ad.b(context).inflate(R.layout.b8b, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.g1s);
        if (textView != null) {
            textView.setText(string);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.g1r);
        if (textView2 != null) {
            oh5.l lVarC = c(zy0Var);
            CharSequence charSequence = (CharSequence) lVarC.f319907d;
            if (charSequence.length() > 0) {
                textView2.setText(charSequence);
            }
            if (((CharSequence) lVarC.f319908e).length() > 0) {
                textView2.setOnClickListener(new j(context, lVarC, i17));
            }
            view = viewInflate;
            i18 = 0;
            k(this, context, textView2, "describe_standard", i19, i26, 0, null, 96, null);
        } else {
            view = viewInflate;
            i18 = 0;
        }
        k(this, context, view, "describe", i19, i26, 32, null, 64, null);
        wy0 wy0Var = (wy0) toastConfig.getList(4).get(i18);
        zn2.e eVar = zn2.e.f446370a;
        if (!z16) {
            kotlin.jvm.internal.o.d(wy0Var);
            Button button = eVar.d(context, view, b(wy0Var, new n(this, context, wy0Var, i17)), null).f198552x;
            kotlin.jvm.internal.o.f(button, "getBtnSingle(...)");
            j(context, button, "describe_general_button", i19, i26, 40, wy0Var.getString(i18));
            return;
        }
        kotlin.jvm.internal.o.d(wy0Var);
        zn2.a aVarB = b(wy0Var, new l(this, context, wy0Var, i17));
        wy0 wy0Var2 = (wy0) toastConfig.getList(4).get(1);
        kotlin.jvm.internal.o.d(wy0Var2);
        o3 o3VarC = eVar.c(context, view, aVarB, b(wy0Var2, new m(this, context, wy0Var2, i17)), null);
        Button button2 = o3VarC.f198548t;
        kotlin.jvm.internal.o.f(button2, "getBtnLeft(...)");
        int i27 = i19;
        int i28 = i26;
        j(context, button2, "describe_general_button", i27, i28, 40, wy0Var.getString(i18));
        Button button3 = o3VarC.f198549u;
        kotlin.jvm.internal.o.f(button3, "getBtnRight(...)");
        j(context, button3, "describe_general_button", i27, i28, 40, wy0Var2.getString(i18));
    }
}
