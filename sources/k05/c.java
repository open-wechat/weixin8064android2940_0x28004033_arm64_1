package k05;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextUtils;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetConvEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import dl.qf;
import iw.j;
import java.util.ArrayList;
import mx0.b0;
import nt0.n8;
import nt0.s1;
import nt0.x1;
import ox0.i2;
import p53.u0;
import ql.a0;
import qt1.s;
import r53.i3;
import rg0.j1;
import x90.x;

@cv4.b
/* loaded from: classes7.dex */
public class c extends w implements j {
    public final String Ba(p3 p3Var) {
        String strC;
        int iIntValue;
        if (x8.K0(p3Var.G0())) {
            return "";
        }
        if (x8.K0(p3Var.I0())) {
            return p3Var.G0();
        }
        if (p3Var.S0() == 0 && d3.E4(p3Var.l1())) {
            u0 u0Var = (u0) n0.c(u0.class);
            String strI0 = p3Var.I0();
            String strL1 = p3Var.l1();
            ((o53.a) u0Var).getClass();
            strC = x1.d(strI0, strL1);
        } else {
            u0 u0Var2 = (u0) n0.c(u0.class);
            String strI02 = p3Var.I0();
            ((o53.a) u0Var2).getClass();
            strC = x1.c(strI02);
        }
        try {
            return String.format(p3Var.G0(), strC);
        } catch (Exception unused) {
            int iS0 = p3Var.S0();
            String strL12 = p3Var.l1();
            String strJ = p3Var.j();
            String strY0 = p3Var.Y0();
            if (strY0 == null || strY0.length() <= 0) {
                iIntValue = 1;
            } else {
                try {
                    iIntValue = Integer.valueOf(strY0).intValue();
                } catch (NumberFormatException unused2) {
                    iIntValue = 1;
                    return a0.l(iS0, strL12, strJ, iIntValue, a3.f181960a);
                }
            }
            return a0.l(iS0, strL12, strJ, iIntValue, a3.f181960a);
        }
    }

    public void Ca(p3 p3Var, boolean z16, boolean z17) {
        if (p3Var != null && z17) {
            p3Var.W1("conversationboxservice");
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3Var, p3Var.l1());
        }
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p("conversationboxservice");
        String strL1 = p3Var != null ? p3Var.l1() : "";
        Object[] objArr = new Object[4];
        objArr[0] = Boolean.valueOf(p3VarP != null);
        objArr[1] = strL1;
        objArr[2] = Boolean.valueOf(z16);
        objArr[3] = Boolean.valueOf(z17);
        m2.j("MicroMsg.ConvBoxConversationService", "updateConvBoxConversation() called with boxConv:%s childCvsUserName = %s, needRefreshTime = %s, updateChildConv = %s", objArr);
        if (p3VarP == null) {
            p3 p3Var2 = new p3("conversationboxservice");
            p3Var2.i2();
            if (p3Var != null) {
                Ma(p3Var2, p3Var);
            }
            ya(p3Var2, strL1, false);
            return;
        }
        p3VarP.W1(null);
        if (p3Var != null) {
            Ma(p3VarP, p3Var);
        }
        if (z16) {
            ya(p3VarP, p3Var != null ? p3Var.l1() : "", true);
        } else {
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, "conversationboxservice");
        }
    }

    public void Fa(boolean z16) {
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p("conversationboxservice");
        if (p3VarP != null) {
            p3 p3VarSa = sa();
            if (p3VarSa == null || TextUtils.isEmpty(p3VarSa.G0())) {
                p3VarP.v1(a3.f181960a.getString(R.string.bkz));
            } else {
                int iFa = fa();
                if (z16) {
                    p3VarP.d2(iFa);
                    p3VarP.b2(iFa);
                }
                p3VarP.v1(a3.f181960a.getString(R.string.bl0, ga(p3VarSa), (p3VarSa.Y0() == null || !(p3VarSa.Y0().equals(String.valueOf(47)) || p3VarSa.Y0().equals(String.valueOf(1048625)))) ? (p3VarSa.G0() == null || !p3VarSa.G0().contains(":")) ? Ba(p3VarSa) : p3VarSa.G0().substring(p3VarSa.G0().indexOf(":") + 1).replace(" ", "").replace("\n", "") : ma(p3VarSa)));
            }
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, "conversationboxservice");
        }
    }

    public void Ia(String str, d3 d3Var) {
        p3 p3VarP;
        ((hw.a) ((iw.i) n0.c(iw.i.class))).getClass();
        if (s1.y(str)) {
            p3 p3VarP2 = ((u1) ((i3) j1.s(i3.class))).ga().p(str);
            if (p3VarP2 != null) {
                ((c) ((j) n0.c(j.class))).Ca(p3VarP2, false, true);
                return;
            }
            return;
        }
        if (!d3Var.y2() || (p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(str)) == null) {
            return;
        }
        ((c) ((j) n0.c(j.class))).Ka(p3VarP);
    }

    public void Ka(p3 p3Var) {
        if (p3Var != null) {
            p3Var.W1(null);
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3Var, p3Var.l1());
            int iDa = da();
            if (iDa == 0) {
                ((q3) n8.b().s()).k("conversationboxservice");
            } else {
                Fa(false);
            }
            m2.j("MicroMsg.ConvBoxConversationService", "updateForChildConversationUnSet childCvs:%s convBoxCnt:%s", p3Var.l1(), Integer.valueOf(iDa));
        }
    }

    public void Ma(p3 p3Var, p3 p3Var2) {
        p3 p3VarSa = sa();
        if (p3VarSa == null || TextUtils.isEmpty(p3VarSa.G0())) {
            String string = a3.f181960a.getString(R.string.bkz);
            if (p3Var != null) {
                p3Var.v1(string);
                return;
            }
            return;
        }
        String string2 = a3.f181960a.getString(R.string.bl0, ga(p3VarSa), (p3VarSa.Y0() == null || !(p3VarSa.Y0().equals(String.valueOf(47)) || p3VarSa.Y0().equals(String.valueOf(1048625)))) ? (p3VarSa.G0() == null || !p3VarSa.G0().contains(":")) ? Ba(p3VarSa) : p3VarSa.G0().substring(p3VarSa.G0().indexOf(":") + 1).replace(" ", "").replace("\n", "") : ma(p3VarSa));
        if (p3Var != null) {
            p3Var.v1(string2);
        }
        i8 i8Var = new i8();
        try {
            i8Var.setType(Integer.parseInt(p3Var2.Y0()));
        } catch (Exception unused) {
        }
        if (i8Var.m2()) {
            p3Var.b2(0);
        } else {
            p3Var.b2(fa());
        }
    }

    public final String aa(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        return ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).u(str);
    }

    public int da() {
        int i16;
        Cursor cursorS = ((q3) n8.b().s()).s(1, new ArrayList(), "conversationboxservice", -1);
        int i17 = 0;
        try {
            try {
                if (cursorS.moveToFirst()) {
                    i16 = 0;
                    do {
                        i16++;
                        try {
                        } catch (Exception e16) {
                            e = e16;
                            m2.n("MicroMsg.ConvBoxConversationService", e, "getConvBoxCount", new Object[0]);
                            cursorS.close();
                            return i16;
                        }
                    } while (cursorS.moveToNext());
                    i17 = i16;
                }
                return i17;
            } finally {
                cursorS.close();
            }
        } catch (Exception e17) {
            e = e17;
            i16 = 0;
        }
    }

    public int fa() {
        Cursor cursorS = ((q3) n8.b().s()).s(1, new ArrayList(), "conversationboxservice", -1);
        int i16 = 0;
        if (cursorS.moveToFirst()) {
            do {
                p3 p3Var = new p3();
                p3Var.convertFrom(cursorS);
                if (p3Var.g1() != 0 || p3Var.i1() != 0) {
                    i16++;
                }
            } while (cursorS.moveToNext());
        }
        cursorS.close();
        return i16;
    }

    public final SpannableString ga(p3 p3Var) {
        SpannableString spannableStringIa;
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(p3Var.l1(), true);
        SpannableString spannableStringValueOf = SpannableString.valueOf(a3.f181960a.getString(R.string.bl7));
        if (d3VarN != null) {
            u0 u0Var = (u0) n0.c(u0.class);
            String strL1 = p3Var.l1();
            ((o53.a) u0Var).getClass();
            String strB = x1.b(d3VarN, strL1, true);
            if (d3.d4(d3VarN.h1())) {
                b0 b0Var = (b0) n0.c(b0.class);
                Context context = a3.f181960a;
                is4.a.h(a3.f181960a, R.dimen.ia);
                ((i2) b0Var).getClass();
                spannableStringIa = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strB);
            } else {
                x xVar = (x) n0.c(x.class);
                Context context2 = a3.f181960a;
                spannableStringIa = ((w90.e) xVar).Ia(context2, strB, is4.a.h(context2, R.dimen.ia));
            }
            spannableStringValueOf = spannableStringIa;
        } else {
            m2.e("MicroMsg.ConvBoxConversationService", "contact is null !", null);
        }
        if (spannableStringValueOf.length() <= 0) {
            return new SpannableString(a3.f181960a.getString(R.string.bl7));
        }
        if (spannableStringValueOf.length() <= 10) {
            return spannableStringValueOf;
        }
        return SpannableString.valueOf(((Object) spannableStringValueOf.subSequence(0, 10)) + "...");
    }

    public final String ma(p3 p3Var) {
        String strAa;
        String strAa2 = aa(p3Var.G0());
        if (strAa2 != null) {
            return a3.f181960a.getString(R.string.tf) + " " + strAa2;
        }
        if (p3Var.G0() == null || !p3Var.G0().contains(":") || (strAa = aa(p3Var.G0().substring(p3Var.G0().indexOf(":") + 1).replace(" ", ""))) == null) {
            return a3.f181960a.getString(R.string.tf);
        }
        return a3.f181960a.getString(R.string.tf) + " " + strAa;
    }

    public p3 sa() {
        p3 p3Var;
        Exception e16;
        Cursor cursorS = ((q3) n8.b().s()).s(1, new ArrayList(), "conversationboxservice", -1);
        p3 p3Var2 = null;
        try {
            try {
                if (cursorS.moveToFirst()) {
                    while (true) {
                        p3Var = new p3();
                        try {
                            p3Var.convertFrom(cursorS);
                            if (!TextUtils.isEmpty(p3Var.G0()) || !cursorS.moveToNext()) {
                                break;
                            }
                            p3Var2 = p3Var;
                        } catch (Exception e17) {
                            e16 = e17;
                            m2.n("MicroMsg.ConvBoxConversationService", e16, "getConvBoxLatestConv", new Object[0]);
                            cursorS.close();
                            return p3Var;
                        }
                    }
                    p3Var2 = p3Var;
                }
                return p3Var2;
            } catch (Exception e18) {
                p3Var = p3Var2;
                e16 = e18;
            }
        } finally {
            cursorS.close();
        }
    }

    public final void ya(p3 p3Var, String str, boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.ConvBoxConversationService", "refreshBoxConversationTime() called with: callTime = %s child_username = %s, isUpdate = %s", Long.valueOf(jCurrentTimeMillis), str, Boolean.valueOf(z16));
        GetConvEvent getConvEvent = new GetConvEvent();
        qf qfVar = getConvEvent.f51735g;
        qfVar.f213913b = str;
        qfVar.f213914c = 0;
        qfVar.f213912a = new b(this, p3Var, z16, str, jCurrentTimeMillis);
        getConvEvent.b(Looper.getMainLooper());
    }
}
