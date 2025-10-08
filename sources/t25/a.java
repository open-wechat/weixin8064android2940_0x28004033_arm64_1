package t25;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.p;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import es2.n;
import es2.s;
import es2.z;
import fs2.k;
import fs2.q;
import fs2.w;
import gl.v1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lt4.h0;
import nt0.s1;
import nt0.x1;
import oh5.f0;
import p53.u0;
import rg0.j1;
import wk5.i0;
import wk5.t;
import x90.x;

/* loaded from: classes.dex */
public final class a {
    public a(i iVar) {
    }

    public final e a(AppCompatActivity activity, d3 contact, k kVar, q qVar, e2 chatroomMember) {
        Object objD;
        CharSequence charSequence;
        String strL;
        Object objIa;
        CharSequence charSequenceConcat;
        o.g(activity, "activity");
        o.g(contact, "contact");
        o.g(chatroomMember, "chatroomMember");
        u0 u0Var = (u0) n0.c(u0.class);
        String strH1 = contact.h1();
        String str = chatroomMember.field_chatroomname;
        ((o53.a) u0Var).getClass();
        String strD = x1.d(strH1, str);
        f0 f0Var = null;
        String str2 = kVar != null ? kVar.f233084e : null;
        if (kVar == null || str2 == null) {
            objD = null;
            charSequence = null;
        } else {
            if (o.b(strD, kVar.f233085f)) {
                SpannableString spannableStringIa = ((w90.e) ((x) n0.c(x.class))).Ia(activity, strD, is4.a.h(activity, R.dimen.f36708ia));
                fs2.i iVar = new fs2.i();
                iVar.f233066a = spannableStringIa;
                iVar.f233067b = qVar;
                iVar.f233068c = kVar.f233088i;
                iVar.f233069d = kVar.f233089j;
                objIa = es2.q.d(iVar).f233078a;
                charSequenceConcat = null;
            } else {
                objIa = ((w90.e) ((x) n0.c(x.class))).Ia(activity, strD, is4.a.h(activity, R.dimen.f36708ia));
                SpannableString spannableStringIa2 = ((w90.e) ((x) n0.c(x.class))).Ia(activity, kVar.f233085f, is4.a.h(activity, R.dimen.f36665h2));
                fs2.i iVar2 = new fs2.i();
                iVar2.f233066a = spannableStringIa2;
                iVar2.f233067b = qVar;
                iVar2.f233068c = kVar.f233088i;
                iVar2.f233069d = kVar.f233089j;
                charSequenceConcat = TextUtils.concat(kVar.f233086g, es2.q.d(iVar2).f233078a);
            }
            charSequence = charSequenceConcat;
            objD = objIa;
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            objD = d(activity, strD, is4.a.h(activity, R.dimen.f36708ia));
            if (!o.b(strD, contact.S0())) {
                CharSequence charSequenceConcat2 = TextUtils.concat(a3.f181960a.getString(R.string.icz), d(activity, contact.S0(), is4.a.h(activity, R.dimen.f36742ja)));
                u0 u0Var2 = (u0) n0.c(u0.class);
                String strH12 = contact.h1();
                ((o53.a) u0Var2).getClass();
                if (strD.equals(x1.e(strH12)) && (strL = s1.l(contact.h1(), chatroomMember.field_chatroomname)) != null) {
                    if (strL.length() > 0) {
                        charSequenceConcat2 = TextUtils.concat(a3.f181960a.getString(R.string.ict), strL);
                    }
                }
                charSequence = charSequenceConcat2;
            }
        }
        e eVar = new e();
        eVar.f360366a = (CharSequence) objD;
        eVar.f360367b = charSequence;
        return eVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0044. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.CharSequence] */
    public final e b(AppCompatActivity activity, q qVar, d3 contact, w wVar, e2 e2Var) {
        CharSequence charSequence;
        f0 f0Var;
        Object objD;
        String string;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        CharSequence charSequenceIa;
        boolean z26;
        boolean z27;
        String strS0;
        o.g(activity, "activity");
        o.g(contact, "contact");
        if (wVar == null || qVar == null) {
            charSequence = null;
            f0Var = null;
            objD = null;
        } else {
            Resources resources = activity.getResources();
            u0 u0Var = (u0) n0.c(u0.class);
            String strH1 = contact.h1();
            ((o53.a) u0Var).getClass();
            String strA = x1.a(contact, strH1);
            int i16 = wVar.f233143c;
            if (i16 == 11) {
                List listC = ((p) ((d0) ((z) n0.c(z.class))).Ma()).c(contact.K0());
                StringBuffer stringBuffer = new StringBuffer();
                String[] phrases = qVar.f233101c;
                o.f(phrases, "phrases");
                for (String str : phrases) {
                    Iterator it = ((ArrayList) listC).iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        HashMap map = n.f223678a;
                        String strC = s.c(str2.toLowerCase());
                        o.d(strC);
                        o.d(str);
                        if (wk5.n0.y(strC, str, false)) {
                            stringBuffer.append(str2);
                            stringBuffer.append(",");
                        }
                    }
                }
                stringBuffer.trimToSize();
                String strSubstring = stringBuffer.length() == 0 ? "" : stringBuffer.substring(0, stringBuffer.length() - 1);
                string = resources.getString(R.string.f48737id4);
                z16 = false;
                z17 = false;
                z18 = false;
                strD = strSubstring;
                z19 = true;
                charSequenceIa = null;
            } else if (i16 != 38) {
                switch (i16) {
                    case 1:
                        z16 = false;
                        z26 = false;
                        z27 = true;
                        charSequenceIa = null;
                        z19 = false;
                        z17 = z27;
                        z18 = z26;
                        string = null;
                        break;
                    case 2:
                        z16 = false;
                        z26 = true;
                        z27 = true;
                        charSequenceIa = null;
                        z19 = false;
                        z17 = z27;
                        z18 = z26;
                        string = null;
                        break;
                    case 3:
                        z16 = true;
                        z26 = true;
                        z27 = true;
                        charSequenceIa = null;
                        z19 = false;
                        z17 = z27;
                        z18 = z26;
                        string = null;
                        break;
                    case 4:
                        strS0 = contact.f248410r1;
                        string = resources.getString(R.string.icv);
                        charSequenceIa = null;
                        z17 = false;
                        z18 = false;
                        z19 = true;
                        strD = strS0;
                        z16 = false;
                        break;
                    case 5:
                        strS0 = contact.S0();
                        string = resources.getString(R.string.icz);
                        charSequenceIa = null;
                        z17 = false;
                        z18 = false;
                        z19 = true;
                        strD = strS0;
                        z16 = false;
                        break;
                    case 6:
                        String strS02 = contact.S0();
                        string = resources.getString(R.string.icz);
                        charSequenceIa = null;
                        z17 = false;
                        z19 = true;
                        z18 = true;
                        strD = strS02;
                        z16 = false;
                        break;
                    case 7:
                        String strS03 = contact.S0();
                        string = resources.getString(R.string.icz);
                        charSequenceIa = null;
                        z17 = false;
                        z19 = true;
                        z18 = true;
                        strD = strS03;
                        z16 = true;
                        break;
                    default:
                        switch (i16) {
                            case 15:
                                strS0 = contact.y0();
                                if (x8.K0(strS0)) {
                                    strS0 = contact.h1();
                                }
                                string = resources.getString(R.string.f48738id5);
                                charSequenceIa = null;
                                z17 = false;
                                z18 = false;
                                z19 = true;
                                strD = strS0;
                                z16 = false;
                                break;
                            case 16:
                                strS0 = wVar.f233148h;
                                if (!x8.K0(strS0)) {
                                    String[] strArr = (String[]) new t("\u200b").e(strS0, 0).toArray(new String[0]);
                                    int length = strArr.length;
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < length) {
                                            String str3 = strArr[i17];
                                            String originQuery = qVar.f233099a;
                                            o.f(originQuery, "originQuery");
                                            if (i0.x(str3, originQuery, false, 2, null)) {
                                                strS0 = str3;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                }
                                string = resources.getString(R.string.icy);
                                charSequenceIa = null;
                                z17 = false;
                                z18 = false;
                                z19 = true;
                                strD = strS0;
                                z16 = false;
                                break;
                            case 17:
                            case 18:
                                strS0 = wVar.f233148h;
                                string = resources.getString(R.string.icw);
                                charSequenceIa = null;
                                z17 = false;
                                z18 = false;
                                z19 = true;
                                strD = strS0;
                                z16 = false;
                                break;
                            default:
                                z16 = false;
                                z26 = false;
                                z27 = false;
                                charSequenceIa = null;
                                z19 = false;
                                z17 = z27;
                                z18 = z26;
                                string = null;
                                break;
                        }
                }
            } else {
                lt4.i0 i0Var = v1.M;
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                LinkedList linkedList3 = new LinkedList();
                linkedList.add(v1.Q);
                lt4.a aVar = v1.P;
                String strH12 = contact.h1();
                o.f(strH12, "getUsername(...)");
                h0 h0VarJ = aVar.j(strH12);
                lt4.d0 d0VarG = v1.M.g(linkedList);
                d0VarG.f300465d = h0VarJ;
                d0VarG.f300467f = linkedList2;
                d0VarG.f300468g = linkedList3;
                d0VarG.c(1, 0);
                String strP = d0VarG.a().p(j1.u().f345459f);
                strD = strP != null ? e3.d(activity, wVar.f233154n, (String[]) wk5.n0.b0(strP, new String[]{";"}, false, 0, 6, null).toArray(new String[0]), qVar, com.tencent.mm.plugin.fts.ui.d.f129728e, contact.h1()) : null;
                string = resources.getString(R.string.icx);
                charSequenceIa = strD;
                z16 = false;
                z18 = false;
                strD = "";
                z19 = true;
                z17 = true;
            }
            Object objIa = z17 ? es2.q.d(fs2.i.c(((w90.e) ((x) n0.c(x.class))).Ia(activity, strA, is4.a.h(activity, R.dimen.f36708ia)), qVar, z18, z16)).f233078a : ((w90.e) ((x) n0.c(x.class))).Ia(activity, strA, is4.a.h(activity, R.dimen.f36708ia));
            if (!z19) {
                charSequenceIa = ((w90.e) ((x) n0.c(x.class))).Ia(activity, strD, is4.a.h(activity, R.dimen.f36665h2));
            } else if (charSequenceIa == null) {
                charSequenceIa = es2.q.d(fs2.i.c(((w90.e) ((x) n0.c(x.class))).Ia(activity, strD, is4.a.h(activity, R.dimen.f36665h2)), qVar, z18, z16)).f233078a;
            }
            CharSequence charSequenceConcat = (x8.K0(string) || charSequenceIa == null) ? charSequenceIa : TextUtils.concat(string, charSequenceIa);
            objD = objIa;
            CharSequence charSequence2 = charSequenceConcat;
            f0Var = f0.f319900a;
            charSequence = charSequence2;
        }
        if (f0Var == null) {
            objD = d(activity, ((o53.a) ((u0) n0.c(u0.class))).aa(contact), is4.a.h(activity, R.dimen.f36708ia));
        }
        e eVar = new e();
        eVar.f360366a = (CharSequence) objD;
        eVar.f360367b = charSequence;
        return eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final t25.d c(int r12, com.tencent.mm.storage.d3 r13, com.tencent.mm.storage.e2 r14) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t25.a.c(int, com.tencent.mm.storage.d3, com.tencent.mm.storage.e2):t25.d");
    }

    public final SpannableString d(Context context, String str, int i16) {
        return ((w90.e) ((x) n0.c(x.class))).Ia(context, str, i16);
    }
}
