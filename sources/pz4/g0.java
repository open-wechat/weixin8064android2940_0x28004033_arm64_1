package pz4;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.HashMap;
import java.util.Map;
import mh4.d2;
import mh4.l2;
import nt0.kc;
import org.json.JSONException;
import sb0.e3;
import tw4.g4;

/* loaded from: classes7.dex */
public abstract class g0 {
    public static void a(o55.r rVar, g4 g4Var, Resources resources, CharSequence charSequence, String str, String str2, long j16, int i16) throws JSONException {
        String string;
        if (g4Var == null || rVar == null || x8.J0(charSequence)) {
            return;
        }
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        if (l2.l()) {
            return;
        }
        g4Var.c(0, 101, 0, resources.getString(R.string.b44), R.raw.icons_filled_search_logo);
        String strDa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).da(charSequence.toString());
        if (!x8.K0(strDa)) {
            rVar.X = new e0(resources, strDa);
        }
        if (x8.K0(strDa)) {
            rVar.X = null;
        }
        if (2 == i16 || 1 == i16) {
            StringBuilder sb6 = new StringBuilder();
            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
            sb6.append(es2.n.k(34));
            sb6.append("_");
            string = sb6.toString();
        } else if (3 == i16 || 4 == i16) {
            StringBuilder sb7 = new StringBuilder();
            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
            sb7.append(es2.n.k(34));
            sb7.append("_");
            string = sb7.toString();
        } else {
            string = "";
        }
        c(str, str2, j16, 1, !x8.K0(strDa), charSequence.toString(), string + kc.c(), i16);
    }

    public static void b(Context context, CharSequence charSequence, String str, String str2, long j16, int i16, boolean z16) throws JSONException {
        String str3;
        int i17;
        if (x8.J0(charSequence)) {
            return;
        }
        if (3 == i16 || 4 == i16) {
            str3 = "65_" + kc.c();
            i17 = 65;
        } else {
            str3 = "34_" + kc.c();
            i17 = 34;
        }
        String str4 = str3;
        String string = charSequence.toString();
        String strDa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).da(string);
        boolean z17 = !x8.K0(strDa);
        c(str, str2, j16, 2, z17, string, str4, i16);
        d2 d2Var = new d2();
        d2Var.f305075a = context;
        d2Var.f305076b = i17;
        d2Var.f305078d = string;
        d2Var.f305079e = str4;
        d2Var.f305080f = true;
        if (z16) {
            d2Var.f305082h = true;
            d2Var.f305083i = false;
            d2Var.f305095u = true;
            d2Var.f305089o = is4.a.d(context, R.color.aaw);
            d2Var.f305090p = true;
            d2Var.f305081g.put("chatSearch", "1");
        } else {
            d2Var.f305083i = false;
        }
        if (z17) {
            String strMa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).ma(strDa);
            String strYa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).ya(strDa, string);
            boolean zIsEmpty = TextUtils.isEmpty(strMa);
            Map map = d2Var.f305096v;
            if (!zIsEmpty) {
                ((HashMap) map).put("exposedFingerWord", strMa);
            }
            if (!TextUtils.isEmpty(strYa)) {
                ((HashMap) map).put("matchedFingerWord", strYa);
            }
        }
        ((d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
    }

    public static void c(String str, String str2, long j16, int i16, boolean z16, String str3, String str4, int i17) {
        int i18 = d3.E4(str) ? 2 : 1;
        String str5 = d3.E4(str) ? str : "0";
        String str6 = j16 + "";
        String strBa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).Ba();
        ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).getClass();
        long jMax = Math.max(kj1.v.f290546n, 1);
        int i19 = (2 == i17 || 1 == i17) ? 34 : 65;
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).g(new f0(str3, i16, str4, i19, strBa, str6, str2, i18, str5, jMax, i17));
        } else {
            mh4.e3.d(i16, str4, i19, 0, "", strBa, str6, str2, i18, str5, jMax, str3.length(), i17, "", "", -1, 0);
        }
    }
}
