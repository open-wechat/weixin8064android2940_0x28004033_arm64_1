package gx2;

import android.content.Context;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.l8;
import com.tencent.wcdb.core.Database;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Pattern;
import nt0.kc;
import nt0.w1;
import p53.o1;
import p53.p1;
import qt1.r;
import r53.g3;
import r53.i3;
import rd5.t0;
import rg0.j1;
import rn0.q;
import sn0.g0;
import wq4.e24;
import wq4.f24;

/* loaded from: classes7.dex */
public abstract class g {

    /* renamed from: a */
    public static final rj.j f256781a = new mn0.i(32);

    public static hx2.a A(hx2.a aVar, hx2.a aVar2, String str, int i16) {
        if (aVar != null && aVar2 != null) {
            if (i16 == 1) {
                if (!x8.D0(str, aVar2.field_creator) || aVar.N.size() > 1) {
                    return aVar2;
                }
            } else if (i16 != 2 && (i16 != 3 || !aVar.M)) {
                return aVar2;
            }
            hx2.c cVarFa = ((cx2.e) n0.c(cx2.e.class)).fa();
            cVarFa.getClass();
            boolean zDelete = cVarFa.delete(aVar2.systemRowid);
            m2.j("MicroMsg.groupsolitaire.GroupSolitatireStorage", "deleteSolitatire ret:%s deleteRet:%s", Boolean.valueOf(zDelete), Integer.valueOf(cVarFa.f265594d.delete("GroupSolitatire", "username=? and key=?", new String[]{aVar2.field_username, aVar2.field_key})));
            if (zDelete) {
                ((cx2.e) n0.c(cx2.e.class)).aa().b(aVar2.field_username, aVar2.field_key);
            }
            m2.j("MicroMsg.groupsolitaire.GroupSolitatireHelp", "handleSolitatireLossEfficacy key:%s result:%s", aVar2.field_key, Boolean.valueOf(zDelete));
            return null;
        }
        return aVar2;
    }

    public static boolean B(Context context, String str) {
        if (x8.K0(str) || context == null) {
            return false;
        }
        String strTrim = str.trim();
        return x8.D0(strTrim, context.getString(R.string.fsk)) || x8.D0(strTrim, context.getString(R.string.fsl));
    }

    public static boolean C(hx2.a aVar) {
        if (aVar == null) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        if (aVar.L == 1) {
            sb6.append(aVar.H);
        }
        sb6.append(aVar.I);
        sb6.append(aVar.f265583J);
        return Pattern.compile(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_solitaire_keyword_regex, "(\u63a5\u9f99|\u62a5\u540d|\u53c2\u52a0|\u53c2\u4e0e|\u6d3b\u52a8|\u7ec4\u7ec7|\u6295\u7968|\u56de\u590d|\u7edf\u8ba1)", true)).matcher(sb6.toString()).find();
    }

    public static boolean D(Context context, String str) {
        if (x8.K0(str) || context == null) {
            return false;
        }
        String strTrim = str.trim();
        return strTrim.startsWith(context.getString(R.string.fsk)) || strTrim.startsWith(context.getString(R.string.fsl));
    }

    public static boolean E(String str) {
        return y(str) > v() * 2;
    }

    public static boolean F(String str) {
        return y(str) > u() * 2;
    }

    public static boolean G(i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        String strV0 = i8Var.V0();
        String strZ1 = i8Var.Z1();
        if (!((dx2.e) ((g3) n0.c(g3.class))).da(strV0)) {
            return false;
        }
        hx2.a aVarF = ((cx2.e) n0.c(cx2.e.class)).aa().f(strV0, strZ1);
        a aVarC = ((cx2.e) n0.c(cx2.e.class)).aa().c(strV0);
        return aVarF != null && aVarC != null && aVarF.field_active == 1 && aVarF.field_lastActiveTime >= aVarC.f256776b && aVarF.N.size() < w() && i8Var.getMsgId() >= aVarF.field_firstMsgId;
    }

    public static boolean H(hx2.a aVar, hx2.a aVar2, long j16, boolean z16, String str, boolean z17, boolean z18, long j17, String str2) {
        hx2.a aVarI = I(aVar, aVar2, str, z17, z18);
        if (aVarI != null && aVarI.field_firstMsgId == 0) {
            aVarI.field_firstMsgId = j16;
        }
        aVarI.field_lastActiveTime = j17;
        boolean zK = K(aVarI, aVar2 != null, z16);
        if (j16 != 0 && zK) {
            i8 i8VarCh = g0.ch(str2, j16);
            if (i8VarCh != null) {
                i8VarCh.p3(aVar.field_key);
                ((u1) ((i3) j1.s(i3.class))).Ka().vb(j16, i8VarCh, true);
            }
            if (z16 && aVar2 != null && aVar2.field_active == 0 && aVarI.N.size() > 1) {
                p pVarDa = ((cx2.e) n0.c(cx2.e.class)).da();
                if (i8VarCh == null) {
                    str = "";
                }
                pVarDa.b(aVarI, str, str2);
            }
            if (aVar2 == null && i8VarCh != null) {
                hx2.a aVarR0 = ((cx2.e) n0.c(cx2.e.class)).fa().R0(aVarI.field_username, aVarI.field_key, true);
                if (aVarR0.field_msgSvrId == 0) {
                    aVarR0.field_msgSvrId = i8VarCh.P0();
                    ((cx2.e) n0.c(cx2.e.class)).fa().e1(aVarR0, true);
                }
            }
        }
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireHelp", "mergeAndSaveGroupSolitatire() key:%s msgId:%s ret:%s", aVarI.field_key, Long.valueOf(j16), Boolean.valueOf(zK));
        return zK;
    }

    public static hx2.a I(hx2.a aVar, hx2.a aVar2, String str, boolean z16, boolean z17) {
        if (aVar == null && aVar2 == null) {
            return null;
        }
        if (aVar == null && aVar2 != null) {
            return aVar2;
        }
        if ((aVar != null && aVar2 == null) || !x8.D0(aVar.field_key, aVar2.field_key)) {
            return aVar;
        }
        hx2.a aVarClone = aVar2.clone();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z17) {
            for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
                hx2.b bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
                if (!linkedHashSet.contains(bVar)) {
                    linkedHashSet.add(bVar);
                }
            }
        } else {
            HashSet hashSet = new HashSet();
            HashMap map = new HashMap();
            for (int i17 = 1; i17 <= aVar2.N.size(); i17++) {
                hx2.b bVar2 = (hx2.b) aVar2.N.get(Integer.valueOf(i17));
                if (x8.D0(bVar2.f265584a, str)) {
                    hashSet.add(bVar2);
                    map.put(bVar2.f265588e, bVar2);
                } else {
                    linkedHashSet.add(bVar2);
                }
            }
            for (int i18 = 1; i18 <= aVar.N.size(); i18++) {
                hx2.b bVar3 = (hx2.b) aVar.N.get(Integer.valueOf(i18));
                if (!linkedHashSet.contains(bVar3) && x8.D0(bVar3.f265584a, str)) {
                    if (z16) {
                        linkedHashSet.add(bVar3);
                    } else {
                        hx2.b bVar4 = (hx2.b) map.get(bVar3.f265588e);
                        if (bVar4 == null) {
                            linkedHashSet.add(bVar3);
                        } else {
                            linkedHashSet.add(bVar4);
                        }
                    }
                }
            }
        }
        aVarClone.N.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add((hx2.b) it.next());
        }
        Collections.sort(arrayList, new d());
        Iterator it5 = arrayList.iterator();
        int i19 = 0;
        while (it5.hasNext()) {
            i19++;
            aVarClone.N.put(Integer.valueOf(i19), (hx2.b) it5.next());
        }
        aVarClone.Q = aVar.Q;
        return aVarClone;
    }

    public static hx2.a J(hx2.a aVar, hx2.a aVar2, hx2.a aVar3) {
        int i16;
        hx2.b bVar;
        if (aVar == null && aVar3 == null) {
            return null;
        }
        if (aVar == null && aVar3 != null) {
            return aVar3;
        }
        if ((aVar != null && aVar3 == null) || !x8.D0(aVar.field_key, aVar3.field_key)) {
            return aVar;
        }
        hx2.a aVarClone = aVar3.clone();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet<hx2.b> linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (int i17 = 1; i17 <= aVar3.N.size(); i17++) {
            hx2.b bVarClone = ((hx2.b) aVar3.N.get(Integer.valueOf(i17))).clone();
            if (x8.D0(bVarClone.f265584a, w1.s())) {
                linkedHashSet2.add(bVarClone);
                map.put(bVarClone.f265588e, bVarClone);
                arrayList.add(bVarClone);
            } else {
                linkedHashSet.add(bVarClone);
            }
        }
        if (aVar2 != null) {
            for (int i18 = 1; i18 <= aVar2.N.size(); i18++) {
                linkedHashSet4.add(((hx2.b) aVar2.N.get(Integer.valueOf(i18))).clone());
            }
        }
        for (int i19 = 1; i19 <= aVar.N.size(); i19++) {
            hx2.b bVar2 = (hx2.b) aVar.N.get(Integer.valueOf(i19));
            if (!linkedHashSet.contains(bVar2) && (!linkedHashSet4.contains(bVar2) || linkedHashSet2.contains(bVar2))) {
                linkedHashSet3.add(bVar2);
            }
        }
        for (hx2.b bVar3 : linkedHashSet3) {
            if (linkedHashSet2.contains(bVar3)) {
                arrayList.remove(bVar3);
            }
        }
        Iterator it = linkedHashSet3.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            hx2.b bVar4 = (hx2.b) it.next();
            if (linkedHashSet2.contains(bVar4)) {
                hx2.b bVar5 = (hx2.b) map.get(bVar4.f265588e);
                if (bVar5 == null) {
                    linkedHashSet.add(bVar4);
                } else {
                    linkedHashSet.add(bVar5);
                }
            } else {
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        bVar = null;
                        break;
                    }
                    bVar = (hx2.b) it5.next();
                    if (bVar.f265589f == bVar4.f265589f) {
                        break;
                    }
                }
                if (bVar == null) {
                    linkedHashSet.add(bVar4);
                } else {
                    arrayList.remove(bVar);
                    bVar.f265588e = bVar4.f265588e;
                    linkedHashSet.add(bVar);
                }
            }
        }
        aVarClone.N.clear();
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = linkedHashSet.iterator();
        while (it6.hasNext()) {
            arrayList2.add((hx2.b) it6.next());
        }
        Collections.sort(arrayList2, new c());
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            i16++;
            aVarClone.N.put(Integer.valueOf(i16), (hx2.b) it7.next());
        }
        aVarClone.Q = aVar.Q;
        return aVarClone;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean K(hx2.a r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gx2.g.K(hx2.a, boolean, boolean):boolean");
    }

    public static void L(long j16, String str, hx2.a aVar, String str2) {
        String strJ;
        String str3;
        LinkedList linkedList;
        if (aVar == null) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "setLocalSolitaireFoldInfoFromMsg: groupSolitatire is null", null);
            return;
        }
        if (j16 == 0) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "setLocalSolitaireFoldInfoFromMsg msgId == 0", null);
            return;
        }
        i8 i8VarCh = g0.ch(str2, j16);
        if (i8VarCh == null) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "setLocalSolitaireFoldInfoFromMsg: msg is null", null);
            return;
        }
        hx2.a aVarR0 = ((cx2.e) n0.c(cx2.e.class)).fa().R0(aVar.field_username, aVar.field_key, false);
        e24 e24Var = new e24();
        if (i8VarCh.a3()) {
            strJ = i8VarCh.j();
        } else if (i8VarCh.J2()) {
            q qVarU = q.u(i8VarCh.j());
            if (qVarU == null) {
                m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "setLocalSolitaireFoldInfoFromMsg: amc is null", null);
                return;
            }
            strJ = qVarU.f347423f;
        } else {
            strJ = "";
        }
        if (x8.K0(strJ)) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "setLocalSolitaireFoldInfoFromMsg: content is null", null);
            return;
        }
        if (aVarR0 != null) {
            str3 = aVarR0.K;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i16 = 1; i16 <= aVarR0.N.size(); i16++) {
                hx2.b bVar = (hx2.b) aVarR0.N.get(Integer.valueOf(i16));
                if (bVar != null && x8.D0(bVar.f265584a, str)) {
                    linkedHashSet.add(bVar);
                }
            }
            for (int i17 = 1; i17 <= aVar.N.size(); i17++) {
                hx2.b bVar2 = (hx2.b) aVar.N.get(Integer.valueOf(i17));
                if (bVar2 != null) {
                    if (linkedHashSet.contains(bVar2)) {
                        bVar2.f265584a = str;
                    } else {
                        bVar2.f265584a = "";
                    }
                }
            }
        } else {
            str3 = aVar.K;
        }
        int i18 = aVar.L == 0 ? 2 : 1;
        while (true) {
            int size = aVar.N.size();
            linkedList = e24Var.f397855e;
            if (i18 > size) {
                break;
            }
            hx2.b bVar3 = (hx2.b) aVar.N.get(Integer.valueOf(i18));
            if (!x8.K0(bVar3.f265588e) && !x8.K0(bVar3.f265588e.trim())) {
                bVar3.f265588e = bVar3.f265588e.trim();
                if (x8.D0(bVar3.f265584a, str)) {
                    linkedList.add(q(strJ, str3, bVar3, i18));
                }
            }
            i18++;
        }
        if (linkedList.size() <= 0) {
            HashMap map = aVar.N;
            linkedList.add(q(strJ, str3, (hx2.b) map.get(Integer.valueOf(map.size())), aVar.N.size()));
        }
        if ((aVar.L == 0 ? (aVar.N.size() - linkedList.size()) - 1 : aVar.N.size() - linkedList.size()) < 2) {
            return;
        }
        e24Var.f397857g = aVar.L;
        e24Var.f397858h = aVar.N.size() - linkedList.size();
        e24Var.f397859i = aVar.field_msgSvrId;
        e24Var.f397860m = aVar.field_key;
        int i19 = aVar.L;
        LinkedList linkedList2 = e24Var.f397854d;
        if (i19 == 0) {
            linkedList2.add(q(strJ, str3, (hx2.b) aVar.N.get(1), 1));
        } else {
            String str4 = aVar.H;
            if (str4 != null && !x8.K0(str4.trim())) {
                f24 f24Var = new f24();
                d(f24Var, strJ, aVar.H.trim());
                linkedList2.add(f24Var);
            }
            String str5 = aVar.I;
            if (str5 != null && !x8.K0(str5.trim())) {
                Pair pairX = x(strJ, aVar.I.trim());
                f24 f24Var2 = new f24();
                if (pairX == null) {
                    f24Var2.f398723e = 0;
                    f24Var2.f398724f = 0;
                } else {
                    if (linkedList2.size() > 0) {
                        f24Var2.f398722d = "\n";
                    }
                    f24Var2.f398723e = ((Integer) pairX.first).intValue();
                    f24Var2.f398724f = ((Integer) pairX.first).intValue() + ((Integer) pairX.second).intValue();
                }
                linkedList2.add(f24Var2);
            }
        }
        String str6 = aVar.f265583J;
        if (str6 != null && !x8.K0(str6.trim())) {
            f24 f24Var3 = new f24();
            d(f24Var3, strJ, aVar.f265583J.trim());
            e24Var.f397856f = f24Var3;
        }
        if (g0.U0.g()) {
            l8 l8VarD = o1.f324448a.d(i8VarCh);
            l8VarD.f183607g = e24Var;
            p1.a(l8VarD, i8VarCh);
        }
        i8VarCh.A1(e24Var);
        try {
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
        } catch (Exception e16) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    public static String a(String str, hx2.a aVar, boolean z16) {
        if (aVar == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("<solitaire><tt>");
        sb6.append(i(str, aVar.H));
        sb6.append("</tt><ex>");
        sb6.append(i(str, aVar.I));
        sb6.append("</ex><tl>");
        sb6.append(i(str, aVar.f265583J));
        sb6.append("</tl><s>");
        sb6.append(x8.p(aVar.K));
        sb6.append("</s><au>");
        sb6.append(aVar.field_creator);
        sb6.append("</au><hrt>");
        sb6.append(aVar.L + "");
        sb6.append("</hrt><loss>");
        sb6.append(z16 ? 1 : 0);
        sb6.append("</loss><content><s>");
        sb6.append(aVar.N.size());
        sb6.append("</s>");
        for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
            hx2.b bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
            if (bVar != null) {
                sb6.append("<i><u>");
                sb6.append(bVar.f265584a);
                sb6.append("</u><h>");
                sb6.append(bVar.f265585b);
                sb6.append("</h><s>");
                sb6.append(x8.p(bVar.f265586c));
                sb6.append("</s><t>");
                sb6.append(bVar.f265587d);
                sb6.append("</t>");
                Pair pairX = x(str, bVar.f265588e);
                if (pairX == null) {
                    sb6.append("<c>");
                    sb6.append(x8.p(bVar.f265588e));
                    sb6.append("</c>");
                } else {
                    sb6.append("<r>");
                    sb6.append(pairX.first + "-" + pairX.second);
                    sb6.append("</r>");
                }
                sb6.append("</i>");
            }
        }
        sb6.append("</content></solitaire>");
        return sb6.toString();
    }

    public static String b(hx2.a aVar) {
        if (aVar == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("<solitaire><tt>");
        sb6.append(x8.p(aVar.H));
        sb6.append("</tt><ex>");
        sb6.append(x8.p(aVar.I));
        sb6.append("</ex><tl>");
        sb6.append(x8.p(aVar.f265583J));
        sb6.append("</tl><s>");
        sb6.append(x8.p(aVar.K));
        sb6.append("</s><au>");
        sb6.append(aVar.field_creator);
        sb6.append("</au><hrt>");
        sb6.append(aVar.L + "");
        sb6.append("</hrt><content><s>");
        sb6.append(aVar.N.size());
        sb6.append("</s>");
        for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
            hx2.b bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
            if (bVar != null) {
                sb6.append("<i><u>");
                sb6.append(bVar.f265584a);
                sb6.append("</u><h>");
                sb6.append(bVar.f265585b);
                sb6.append("</h><s>");
                sb6.append(x8.p(bVar.f265586c));
                sb6.append("</s><t>");
                sb6.append(bVar.f265587d);
                sb6.append("</t><c>");
                sb6.append(x8.p(bVar.f265588e));
                sb6.append("</c><o>");
                sb6.append(bVar.f265589f);
                sb6.append("</o></i>");
            }
        }
        sb6.append("</content></solitaire>");
        return sb6.toString();
    }

    public static void c(String str) {
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireHelp", "deleteExpireGroupSolitatire() batch delete expire data!! (%s)", str);
        if (x8.K0(str) || !d3.E4(str)) {
            return;
        }
        ((t0) t0.f344539d).k(new b(str), 1000L, "deleteExpireGroupSolitatire");
    }

    public static void d(f24 f24Var, String str, String str2) {
        Pair pairX = x(str, str2);
        if (pairX == null) {
            f24Var.f398723e = 0;
            f24Var.f398724f = 0;
        } else {
            f24Var.f398723e = ((Integer) pairX.first).intValue();
            f24Var.f398724f = ((Integer) pairX.first).intValue() + ((Integer) pairX.second).intValue();
        }
    }

    public static void e(String str, hx2.a aVar) {
        if (aVar == null) {
            return;
        }
        String strS = w1.s();
        if (x8.K0(aVar.field_creator)) {
            aVar.field_creator = strS;
        }
        if (x8.K0(aVar.field_username)) {
            aVar.field_username = str;
        }
        for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
            hx2.b bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
            if (x8.K0(bVar.f265584a)) {
                bVar.f265584a = strS;
            }
        }
    }

    public static void f(String str, String str2, hx2.a aVar, long j16, boolean z16) {
        if (aVar == null) {
            return;
        }
        aVar.field_key = o(aVar);
        aVar.field_lastActiveTime = j16;
        if (z16) {
            aVar.field_active = 1;
        } else {
            aVar.field_active = 0;
        }
        if (x8.K0(aVar.field_username)) {
            aVar.field_username = str;
        }
        if (x8.K0(aVar.field_creator)) {
            aVar.field_creator = str2;
        }
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        aVar.P = false;
        aVar.H = aVar.H.trim();
        aVar.I = aVar.I.trim();
        aVar.f265583J = aVar.f265583J.trim();
        for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
            hx2.b bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
            if (!x8.K0(bVar.f265588e) && !x8.K0(bVar.f265588e.trim())) {
                bVar.f265588e = bVar.f265588e.trim();
                if (hashSet.contains(((nt1.b) ((r) n0.c(r.class))).aa(bVar.f265588e))) {
                    aVar.P = true;
                }
                hashSet.add(((nt1.b) ((r) n0.c(r.class))).aa(bVar.f265588e));
                map.put(Integer.valueOf(map.size() + 1), bVar);
                if (bVar.f265587d == Database.DictDefaultMatchValue) {
                    bVar.f265587d = j16;
                }
                if (x8.K0(bVar.f265584a)) {
                    bVar.f265584a = str2;
                }
            }
        }
        aVar.N = map;
    }

    public static void g(String str, String str2, hx2.a aVar, long j16, boolean z16, String str3) {
        i8 i8VarCh;
        long jE = kc.e();
        if (j16 != 0 && (i8VarCh = g0.ch(str3, j16)) != null) {
            jE = i8VarCh.getCreateTime() / 1000;
        }
        f(str, str2, aVar, jE, z16);
    }

    public static void h(hx2.a aVar, String str) {
        i8 i8VarCh;
        if (aVar == null || aVar.field_msgSvrId != 0 || (i8VarCh = g0.ch(str, aVar.field_firstMsgId)) == null) {
            return;
        }
        aVar.field_msgSvrId = i8VarCh.P0();
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireHelp", "fixMsgSvrId ret:%s", Boolean.valueOf(((cx2.e) n0.c(cx2.e.class)).fa().e1(aVar, true)));
    }

    public static String i(String str, String str2) {
        Pair pairX = x(str, str2);
        if (pairX == null) {
            return str2;
        }
        return pairX.first + "-" + pairX.second;
    }

    public static String j(hx2.a aVar) {
        if (aVar == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        String str = aVar.H;
        if (str != null && !x8.K0(str.trim()) && aVar.L == 1) {
            String strTrim = aVar.H.trim();
            aVar.H = strTrim;
            sb6.append(strTrim);
            sb6.append("\n");
        }
        String str2 = aVar.I;
        if (str2 != null && !x8.K0(str2.trim())) {
            String strTrim2 = aVar.I.trim();
            aVar.I = strTrim2;
            sb6.append(strTrim2);
            sb6.append("\n");
        }
        if (!x8.K0(sb6.toString())) {
            sb6.append("\n");
        }
        if (aVar.N.size() > 0) {
            for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
                hx2.b bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
                sb6.append(i16);
                sb6.append(aVar.K);
                sb6.append(" ");
                sb6.append(bVar.f265588e);
                if (i16 < aVar.N.size()) {
                    sb6.append("\n");
                }
            }
        }
        String str3 = aVar.f265583J;
        if (str3 != null && !x8.K0(str3.trim())) {
            aVar.f265583J = aVar.f265583J.trim();
            sb6.append("\n\n");
            sb6.append(aVar.f265583J);
        }
        return sb6.toString();
    }

    public static String k(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return "";
        }
        String[] strArrSplit = str2.split("-");
        if (strArrSplit != null && strArrSplit.length == 2) {
            int iO = x8.O(strArrSplit[0], 0);
            int iO2 = x8.O(strArrSplit[1], 0) + iO;
            if (iO >= 0 && iO2 <= str.length()) {
                return str.substring(iO, iO2);
            }
        }
        return str2;
    }

    public static int l(String str, int i16) {
        int length = str.length();
        int i17 = 0;
        while (i17 <= length) {
            int i18 = (i17 + length) / 2;
            int iY = y(str.substring(0, i18));
            if (iY == i16) {
                return i18;
            }
            if (iY > i16) {
                length = i18 - 1;
            }
            if (iY < i16) {
                i17 = i18 + 1;
            }
        }
        return length;
    }

    public static hx2.a m(String str, String str2, String str3) {
        String str4;
        String str5;
        if (x8.K0(str3)) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "xml is null", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str3);
        sb6.append(str2 == null ? "" : str2);
        int iHashCode = sb6.toString().hashCode();
        rj.j jVar = f256781a;
        hx2.a aVar = (hx2.a) ((on0.f) jVar).get(Integer.valueOf(iHashCode));
        if (aVar != null) {
            return aVar;
        }
        if (!str3.trim().contains("<solitaire>")) {
            return null;
        }
        Map mapC = da.c(str3, "solitaire", null);
        if (mapC == null) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "newValues is null: %s", str3);
            return null;
        }
        hx2.a aVar2 = new hx2.a();
        aVar2.H = k(str2, (String) mapC.get(".solitaire.tt"));
        aVar2.I = k(str2, (String) mapC.get(".solitaire.ex"));
        aVar2.f265583J = k(str2, (String) mapC.get(".solitaire.tl"));
        aVar2.K = (String) mapC.get(".solitaire.s");
        aVar2.field_creator = (String) mapC.get(".solitaire.au");
        aVar2.field_username = str;
        aVar2.L = x8.O((String) mapC.get(".solitaire.hrt"), 1);
        aVar2.M = x8.O((String) mapC.get(".solitaire.loss"), 0) == 1;
        if (mapC.containsKey(".solitaire.content.s")) {
            int iO = x8.O((String) mapC.get(".solitaire.content.s"), 0);
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < iO; i16++) {
                hx2.b bVar = new hx2.b();
                if (i16 == 0) {
                    bVar.f265584a = (String) mapC.get(".solitaire.content.i.u");
                    bVar.f265585b = x8.O((String) mapC.get(".solitaire.content.i.h"), 0);
                    bVar.f265586c = (String) mapC.get(".solitaire.content.i.s");
                    bVar.f265587d = x8.U((String) mapC.get(".solitaire.content.i.t"), 0L);
                    str4 = (String) mapC.get(".solitaire.content.i.c");
                    str5 = (String) mapC.get(".solitaire.content.i.r");
                } else {
                    bVar.f265584a = (String) mapC.get(".solitaire.content.i" + i16 + ".u");
                    bVar.f265585b = x8.O((String) mapC.get(".solitaire.content.i" + i16 + ".h"), 0);
                    bVar.f265586c = (String) mapC.get(".solitaire.content.i" + i16 + ".s");
                    bVar.f265587d = x8.U((String) mapC.get(".solitaire.content.i" + i16 + ".t"), 0L);
                    str4 = (String) mapC.get(".solitaire.content.i" + i16 + ".c");
                    str5 = (String) mapC.get(".solitaire.content.i" + i16 + ".r");
                }
                if (!x8.K0(str4)) {
                    bVar.f265588e = str4;
                } else if (!x8.K0(str5)) {
                    bVar.f265588e = k(str2, str5);
                }
                arrayList.add(bVar);
            }
            Collections.sort(arrayList, new f());
            for (int i17 = 0; i17 < iO; i17++) {
                HashMap map = aVar2.N;
                map.put(Integer.valueOf(map.size() + 1), (hx2.b) arrayList.get(i17));
            }
        }
        aVar2.field_key = o(aVar2);
        ((on0.f) jVar).put(Integer.valueOf(iHashCode), aVar2);
        return aVar2;
    }

    public static void n(hx2.a aVar) {
        if (aVar == null) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "groupSolitatire is null", null);
            return;
        }
        String str = aVar.field_content;
        if (x8.K0(str)) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "xml is null", null);
            return;
        }
        if (!str.trim().contains("<solitaire>")) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "<solitaire> no contains", null);
            return;
        }
        Map mapC = da.c(str, "solitaire", null);
        if (mapC == null) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireHelp", "newValues is null: %s", str);
            return;
        }
        aVar.H = (String) mapC.get(".solitaire.tt");
        aVar.I = (String) mapC.get(".solitaire.ex");
        aVar.f265583J = (String) mapC.get(".solitaire.tl");
        aVar.K = (String) mapC.get(".solitaire.s");
        aVar.field_creator = (String) mapC.get(".solitaire.au");
        aVar.L = x8.O((String) mapC.get(".solitaire.hrt"), 1);
        if (mapC.containsKey(".solitaire.content.s")) {
            int iO = x8.O((String) mapC.get(".solitaire.content.s"), 0);
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < iO; i16++) {
                hx2.b bVar = new hx2.b();
                if (i16 == 0) {
                    bVar.f265584a = (String) mapC.get(".solitaire.content.i.u");
                    bVar.f265585b = x8.O((String) mapC.get(".solitaire.content.i.h"), 0);
                    bVar.f265586c = (String) mapC.get(".solitaire.content.i.s");
                    bVar.f265587d = x8.U((String) mapC.get(".solitaire.content.i.t"), 0L);
                    bVar.f265588e = (String) mapC.get(".solitaire.content.i.c");
                    bVar.f265589f = x8.O((String) mapC.get(".solitaire.content.i.o"), 0);
                } else {
                    bVar.f265584a = (String) mapC.get(".solitaire.content.i" + i16 + ".u");
                    bVar.f265585b = x8.O((String) mapC.get(".solitaire.content.i" + i16 + ".h"), 0);
                    bVar.f265586c = (String) mapC.get(".solitaire.content.i" + i16 + ".s");
                    bVar.f265587d = x8.U((String) mapC.get(".solitaire.content.i" + i16 + ".t"), 0L);
                    bVar.f265588e = (String) mapC.get(".solitaire.content.i" + i16 + ".c");
                    bVar.f265589f = x8.O((String) mapC.get(".solitaire.content.i" + i16 + ".o"), 0);
                }
                arrayList.add(bVar);
            }
            Collections.sort(arrayList, new e());
            for (int i17 = 0; i17 < iO; i17++) {
                HashMap map = aVar.N;
                map.put(Integer.valueOf(map.size() + 1), (hx2.b) arrayList.get(i17));
            }
        }
    }

    public static String o(hx2.a aVar) {
        if (x8.K0(aVar.H) && x8.K0(aVar.I) && x8.K0(aVar.f265583J) && aVar.L == 1) {
            aVar.L = 0;
            if (aVar.N.size() >= 1) {
                aVar.H = ((hx2.b) aVar.N.get(1)).f265588e;
                ((hx2.b) aVar.N.get(1)).f265585b = 1;
            }
        }
        return rj.k.g(a3.f181960a.getString(R.string.fsq, aVar.H.trim(), aVar.L + "", aVar.I.trim(), aVar.f265583J.trim()).getBytes());
    }

    public static int p() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_solitaire_match_duration, 24);
    }

    public static f24 q(String str, String str2, hx2.b bVar, int i16) {
        f24 f24Var = new f24();
        f24Var.f398722d = i16 + str2 + " ";
        d(f24Var, str, bVar.f265588e);
        return f24Var;
    }

    public static int r() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_solitaire_active_max_count, 20);
    }

    public static int s() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_solitaire_match_max_count, 10);
    }

    public static int t() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_solitaire_end_word_maxcount, 500);
    }

    public static int u() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_solitaire_header_word_maxcount, 500);
    }

    public static int v() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_solitaire_body_item_word_maxcount, 150);
    }

    public static int w() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_solitaire_content_max_count, 500);
    }

    public static Pair x(String str, String str2) {
        int iIndexOf;
        if ((((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_solitaire_xml_use_c_tag_sw, 0) == 1) || x8.K0(str) || (iIndexOf = str.indexOf(str2)) <= -1) {
            return null;
        }
        return new Pair(Integer.valueOf(iIndexOf), Integer.valueOf(str2.length()));
    }

    public static int y(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return str.getBytes("GBK").length;
        } catch (Exception e16) {
            e16.getMessage();
            return str.getBytes().length;
        }
    }

    public static void z(hx2.a aVar) {
        if (aVar == null || !aVar.P) {
            return;
        }
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        aVar.P = false;
        for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
            hx2.b bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
            if (!hashSet.contains(bVar.f265588e)) {
                hashSet.add(bVar.f265588e);
                map.put(Integer.valueOf(map.size() + 1), bVar);
            }
        }
        aVar.N = map;
    }
}
