package com.tencent.mm.plugin.finder.extension.reddot;

import android.content.ContentValues;
import android.util.Base64;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import gf5.po;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import nt0.kc;
import org.json.JSONObject;
import wq4.hq2;
import wq4.kq2;
import wq4.kr2;
import wq4.lk2;
import wq4.lr2;
import wq4.mr2;
import wq4.nk2;
import wq4.q10;

/* loaded from: classes9.dex */
public final class ra extends gl.u4 {
    public static final ht4.e0 Q = gl.u4.initAutoDBInfo(ra.class);
    public final ConcurrentHashMap K = new ConcurrentHashMap();
    public final ConcurrentHashMap L = new ConcurrentHashMap();
    public final oh5.g M = oh5.h.a(ga.f99744d);
    public final nk2 N = new nk2();
    public final List P = ph5.c0.i(new oh5.l(ia.f99802d, ja.f99815d), new oh5.l(ka.f99898d, la.f99922d));

    public static LinkedList C1(ra raVar, String path, boolean z16, int i16, String str, int i17, Object obj) {
        LinkedList linkedListR1;
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            str = "";
        }
        raVar.getClass();
        kotlin.jvm.internal.o.g(path, "path");
        if (!raVar.S0()) {
            return raVar.r1(path, z16, i16, str);
        }
        synchronized (raVar) {
            linkedListR1 = raVar.r1(path, z16, i16, str);
        }
        return linkedListR1;
    }

    public static /* synthetic */ boolean y1(ra raVar, pp2.v8 v8Var, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        return raVar.v1(v8Var, z16);
    }

    public final void A1(String str) {
        LinkedList linkedList;
        LinkedList show_infos = this.field_ctrInfo.f404137g;
        kotlin.jvm.internal.o.f(show_infos, "show_infos");
        ph5.h0.A(show_infos, new qa(str));
        lr2 lr2Var = this.field_exposeInfo;
        if (lr2Var == null || (linkedList = lr2Var.f404337d) == null) {
            return;
        }
        ah0.v.H(linkedList, new na(str));
    }

    public final boolean D0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        kr2 kr2VarP0 = P0(path);
        if ((kr2VarP0 != null ? kr2VarP0.f403382q : null) != null && kr2VarP0.f403387v > 0) {
            q10 q10Var = kr2VarP0.f403382q;
            kotlin.jvm.internal.o.d(q10Var);
            if (q10Var.f407914p == 0 && kc.e() - (this.field_time / 1000) > kr2VarP0.f403387v) {
                q10 q10Var2 = kr2VarP0.f403382q;
                kotlin.jvm.internal.o.d(q10Var2);
                q10Var2.f407914p = 1;
                return true;
            }
        }
        return false;
    }

    public final JSONObject E0() {
        String string = this.field_tipsShowEntranceExtInfo.getString(5);
        if (string == null || string.length() == 0) {
            string = this.field_ctrInfo.f404147t;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            try {
                byte[] bArrDecode = Base64.decode(string, 0);
                kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
                return new JSONObject(new String(bArrDecode, wk5.c.f393260a));
            } catch (Exception unused) {
            }
        }
        return new JSONObject();
    }

    public final ra F0() {
        Object objM311constructorimpl;
        ra raVar = new ra();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(convertTo());
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        ContentValues contentValuesConvertTo = (ContentValues) objM311constructorimpl;
        if (contentValuesConvertTo == null) {
            contentValuesConvertTo = convertTo();
        }
        raVar.convertFrom(contentValuesConvertTo, true);
        if ((raVar.field_ctrInfo == null && this.field_ctrInfo != null) || (raVar.field_tipsShowEntranceExtInfo == null && this.field_tipsShowEntranceExtInfo != null)) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "[cloneInstance] error! " + this.field_tipsId, null);
            ah0.z.a(np2.b.f313277b, "CtrInfoCloneInstance", false, null, null, false, false, new ha(this), 60, null);
        }
        return raVar;
    }

    public final boolean G0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return this.K.get(path) != null;
    }

    public final gf5.o G1() {
        lk2 lk2Var = this.field_ctrInfo;
        if (lk2Var == null) {
            return null;
        }
        byte[] byteArray = lk2Var.toByteArray();
        po poVar = new po();
        poVar.parseFrom(byteArray);
        gf5.o oVar = new gf5.o();
        oVar.f242860d = poVar;
        boolean[] zArr = oVar.f242862f;
        zArr[1] = true;
        oVar.f242861e = this.field_time;
        zArr[2] = true;
        return oVar;
    }

    public final boolean I0(String str) {
        Object next;
        di5.l lVar;
        try {
            Iterator it = this.P.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Boolean) ((di5.l) ((oh5.l) next).f319907d).invoke(this)).booleanValue()) {
                    break;
                }
            }
            oh5.l lVar2 = (oh5.l) next;
            if (!((lVar2 == null || (lVar = (di5.l) lVar2.f319908e) == null) ? true : ((Boolean) lVar.invoke(this)).booleanValue())) {
                return false;
            }
            if (str == null) {
                str = "";
            }
            return L0(str);
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "ctrlInfoAtPathFilter " + e16.getMessage(), null);
            ah0.z.a(np2.b.f313277b, "ctrlInfoAtPathErr_state", false, null, null, false, false, null, 124, null);
            return false;
        } catch (nt0.c e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "ctrlInfoAtPathFilter " + e17.getMessage(), null);
            ah0.z.a(np2.b.f313277b, "ctrlInfoAtPathErr_acc", false, null, null, false, false, null, 124, null);
            return false;
        }
    }

    public final boolean J0(pp2.v8 storage, boolean z16) {
        kotlin.jvm.internal.o.g(storage, "storage");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "delete", null);
        this.field_ctrInfo.f404137g.clear();
        this.K.clear();
        this.L.clear();
        return v1(storage, z16);
    }

    public final kq2 K0() {
        com.tencent.mm.protobuf.g gVar;
        com.tencent.mm.protobuf.g byteString = this.N.getByteString(7);
        if (byteString == null && (gVar = this.field_ctrInfo.f404136f) != null) {
            com.tencent.mm.protobuf.f from = new nk2().parseFrom(gVar.g());
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderRedDotExtInfo");
            byteString = ((nk2) from).getByteString(7);
        }
        if (byteString == null) {
            return null;
        }
        com.tencent.mm.protobuf.f from2 = new kq2().parseFrom(byteString.g());
        kotlin.jvm.internal.o.e(from2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderTabTipsByPassInfo");
        return (kq2) from2;
    }

    public final boolean L0(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        if (kotlin.jvm.internal.o.b(this.field_username, username)) {
            return true;
        }
        String str = this.field_username;
        return str == null || str.length() == 0;
    }

    public final mr2 O0(String str) {
        LinkedList linkedList;
        lr2 lr2Var = this.field_exposeInfo;
        Object obj = null;
        if (lr2Var == null || (linkedList = lr2Var.f404337d) == null) {
            return null;
        }
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.o.b(((mr2) next).f405109d, str)) {
                    obj = next;
                    break;
                }
            }
        }
        return (mr2) obj;
    }

    public final kr2 P0(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return (kr2) this.K.get(path);
    }

    public final List Q0() {
        Enumeration enumerationKeys = this.K.keys();
        kotlin.jvm.internal.o.f(enumerationKeys, "keys(...)");
        ArrayList list = Collections.list(enumerationKeys);
        kotlin.jvm.internal.o.f(list, "list(...)");
        return list;
    }

    public final List R0() {
        Collection collectionValues = this.K.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        return ph5.n0.Q0(collectionValues);
    }

    public final boolean S0() {
        return ((Boolean) ((oh5.n) this.M).getValue()).booleanValue();
    }

    public final int V0(boolean z16) {
        int i16 = this.field_businessType;
        if (i16 == 0 || z16) {
            int i17 = this.field_ctrType;
            if (i17 >= 100001 && i17 < 199999) {
                return 4;
            }
            if (i17 >= 400000 && i17 < 499999) {
                return 8;
            }
            if (i17 >= 300000 && i17 < 399999) {
                return 6;
            }
            if (i17 >= 500000 && i17 < 599999) {
                return 9;
            }
            if (i17 >= 600000 && i17 < 699999) {
                return (!z16 || i17 < 630000 || i17 >= 659999) ? 10 : 14;
            }
        }
        return i16;
    }

    public final int W0(String str) {
        return V0(kotlin.jvm.internal.o.b(str, "Listen.Entrance"));
    }

    public final int Y0() {
        if (P0("TLWxPrivateMsgBubble") != null || P0("TLWxBubble") != null) {
            return 4;
        }
        kr2 kr2VarP0 = P0("TLFollow");
        nk2 nk2Var = this.N;
        if (kr2VarP0 != null) {
            return nk2Var.getInteger(9) != -1 ? nk2Var.getInteger(9) : l9.b("TLFollow");
        }
        if (P0("TLRecommendTab") != null) {
            return nk2Var.getInteger(9) != -1 ? nk2Var.getInteger(9) : l9.b("TLRecommendTab");
        }
        if (P0("finder_tl_hot_tab") != null) {
            return nk2Var.getInteger(9) != -1 ? nk2Var.getInteger(9) : l9.b("finder_tl_hot_tab");
        }
        if (P0("finder_tl_nearby_tab") != null) {
            return l9.b("finder_tl_nearby_tab");
        }
        if (P0("NearbyFeedTab") != null) {
            return l9.b("NearbyFeedTab");
        }
        if (P0("NearbyLiveTab") != null) {
            return l9.b("NearbyLiveTab");
        }
        if (P0("NearbyPeopleTab") != null) {
            return l9.b("NearbyPeopleTab");
        }
        if (P0("NewLife.SquareTab") != null) {
            return l9.b("NewLife.SquareTab");
        }
        if (P0("K1k.Tab1") != null) {
            return l9.b("K1k.Tab1");
        }
        if (P0("K1k.Tab2") != null) {
            return l9.b("K1k.Tab2");
        }
        if (P0("K1k.Tab3") != null) {
            return l9.b("K1k.Tab3");
        }
        int integer = nk2Var.getInteger(9);
        if (integer != 0) {
            return integer;
        }
        return -1;
    }

    public final List Z0(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        LinkedList linkedList = new LinkedList();
        for (Map.Entry entry : this.K.entrySet()) {
            if (h1((String) entry.getKey(), source)) {
                linkedList.add(entry.getKey());
            }
        }
        return linkedList;
    }

    public final FinderTipsShowEntranceExtInfo c1() {
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = this.field_tipsShowEntranceExtInfo;
        return finderTipsShowEntranceExtInfo == null ? new FinderTipsShowEntranceExtInfo() : finderTipsShowEntranceExtInfo;
    }

    public final boolean d1(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        kr2 kr2VarP0 = P0(path);
        return kr2VarP0 != null && kr2VarP0.f403384s == 1;
    }

    public final int e1(String str) {
        q10 q10Var;
        q10 q10Var2;
        long jE = kc.e();
        kr2 kr2VarP0 = P0(str);
        if ((kr2VarP0 != null ? kr2VarP0.f403382q : null) == null) {
            if (kr2VarP0 != null) {
                kr2VarP0.f403382q = new q10();
            }
            q10 q10Var3 = kr2VarP0 != null ? kr2VarP0.f403382q : null;
            kotlin.jvm.internal.o.d(q10Var3);
            q10Var3.f407907f = kc.e();
        }
        int i16 = 0;
        if ((kr2VarP0 == null || (q10Var2 = kr2VarP0.f403382q) == null || q10Var2.f407907f != 0) ? false : true) {
            q10 q10Var4 = kr2VarP0 != null ? kr2VarP0.f403382q : null;
            if (q10Var4 != null) {
                q10Var4.f407907f = jE;
            }
        }
        q10 q10Var5 = kr2VarP0 != null ? kr2VarP0.f403382q : null;
        if (q10Var5 != null) {
            q10Var5.f407915q = jE;
        }
        q10 q10Var6 = kr2VarP0 != null ? kr2VarP0.f403382q : null;
        if (q10Var6 != null) {
            q10Var6.f407910i = kc.c();
        }
        q10 q10Var7 = kr2VarP0 != null ? kr2VarP0.f403382q : null;
        kotlin.jvm.internal.o.d(q10Var7);
        q10 q10Var8 = kr2VarP0 != null ? kr2VarP0.f403382q : null;
        kotlin.jvm.internal.o.d(q10Var8);
        q10Var7.f407905d = q10Var8.f407905d + 1;
        if (kr2VarP0 != null && (q10Var = kr2VarP0.f403382q) != null) {
            i16 = q10Var.f407905d;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "increase reddot expose path = " + str + ", exposeCount = " + i16 + ", tipsId=[" + this.field_tipsId + ']', null);
        return i16;
    }

    public final boolean f1(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        kr2 kr2VarP0 = P0(path);
        return kr2VarP0 != null && kr2VarP0.I;
    }

    public final boolean g1() {
        long j16 = this.field_expiredTime;
        return j16 > 0 && (j16 * 1000) + this.field_time <= kc.c();
    }

    @Override // gl.u4, ht4.f0
    public ht4.e0 getDBInfo() {
        return Q;
    }

    public final boolean h1(String path, String source) {
        kr2 kr2VarP0;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(source, "source");
        mr2 mr2VarO0 = O0(path);
        if (mr2VarO0 == null || (kr2VarP0 = P0(path)) == null) {
            return false;
        }
        long j16 = mr2VarO0.f405110e;
        int i16 = kr2VarP0.G * 1000;
        if (j16 <= 0 || i16 <= 0) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotCtrInfo", "isExposeExpired " + source + ' ' + path + " exposeTimeMs=" + j16 + " exposeExpiredTimeMs=" + i16 + ':' + this, null);
            }
            return false;
        }
        boolean z16 = j16 + ((long) i16) <= kc.c();
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotCtrInfo", "isExposeExpired " + source + ' ' + path + " expose expired:" + this, null);
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotCtrInfo", "isExposeExpired " + source + ' ' + path + " expose not expired:" + this, null);
            }
        }
        return z16;
    }

    public final boolean i1() {
        return V0(false) == 6;
    }

    public final boolean l1() {
        return V0(false) == 8;
    }

    public final boolean m1() {
        LinkedList linkedList = this.field_ctrInfo.f404137g;
        return linkedList == null || linkedList.isEmpty();
    }

    public final void p1(String str, String str2) {
        List list;
        kr2 kr2Var = (kr2) this.K.get(str);
        if (kr2Var == null || kr2Var.f403376h != 2 || (list = (List) this.L.get(str)) == null) {
            return;
        }
        ah0.v.F(list, new ma(str2));
    }

    public final LinkedList r1(String str, boolean z16, int i16, String str2) {
        String strB;
        boolean z17;
        List list;
        int i17;
        StringBuilder sb6 = new StringBuilder("removeShowInfoWithPath (");
        sb6.append(Thread.currentThread().getName());
        sb6.append(") path:");
        sb6.append(str);
        sb6.append(" isForceRemove:");
        sb6.append(z16);
        sb6.append(" count:");
        sb6.append(i16);
        sb6.append(" username:");
        sb6.append(str2);
        sb6.append(' ');
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z18 = true;
        if (vs4.c.a()) {
            boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            strB = com.tencent.mm.sdk.platformtools.c4.b(true);
            kotlin.jvm.internal.o.d(strB);
        } else {
            strB = "";
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", sb6.toString(), null);
        LinkedList linkedList = new LinkedList();
        kr2 kr2Var = (kr2) this.K.get(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(kr2Var != null ? kr2Var.f403391z : null)) {
            if (!kotlin.jvm.internal.o.b(str2, kr2Var != null ? kr2Var.f403391z : null)) {
                StringBuilder sb7 = new StringBuilder("removeShowInfoWithPath error. path:");
                sb7.append(str);
                sb7.append(" username=");
                sb7.append(str2);
                sb7.append(" showInfo.username=");
                sb7.append(kr2Var != null ? kr2Var.f403391z : null);
                com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", sb7.toString(), null);
                return linkedList;
            }
        }
        if (kr2Var != null && kr2Var.f403376h == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "removeShowInfoWithPath INDEPENDENT removePath:" + str + " isForceRemove:" + z16 + " count:" + i16 + " parent:" + kr2Var.f403378m, null);
            kr2 kr2Var2 = (kr2) this.K.remove(str);
            if (kr2Var2 != null) {
                linkedList.add(str);
                String str4 = kr2Var2.f403378m;
                if (str4 != null && str4.length() != 0) {
                    z18 = false;
                }
                if (!z18) {
                    String str5 = kr2Var2.f403378m;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = kr2Var2.f403377i;
                    if (str6 == null) {
                        str6 = "";
                    }
                    p1(str5, str6);
                    if (kr2Var2.f403372d == 2 && i16 == 0) {
                        i16 = kr2Var2.f403373e;
                    }
                    String str7 = kr2Var2.f403378m;
                    if (str7 == null) {
                        str7 = "";
                    }
                    linkedList.addAll(r1(str7, false, i16, str2));
                }
                A1(str);
            }
            return linkedList;
        }
        if (kr2Var != null && kr2Var.f403376h == 2) {
            List list2 = (List) this.L.get(str);
            if (list2 != null) {
                synchronized (list2) {
                    Iterator it = list2.iterator();
                    z17 = false;
                    while (it.hasNext()) {
                        if (this.K.containsKey((String) it.next())) {
                            z17 = true;
                        }
                    }
                }
            } else {
                z17 = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "removeShowInfoWithPath isDependentExist:" + z17 + " removePath:" + str + " isForceRemove:" + z16 + " count:" + i16, null);
            if (!z17 || z16) {
                kr2 kr2Var3 = (kr2) this.K.remove(str);
                if (kr2Var3 != null) {
                    linkedList.add(str);
                    if (z16 && z17 && (list = (List) this.L.get(str)) != null) {
                        synchronized (list) {
                            Iterator it5 = list.iterator();
                            while (it5.hasNext()) {
                                kr2 kr2Var4 = (kr2) this.K.get((String) it5.next());
                                if (kr2Var4 != null) {
                                    kr2Var4.f403378m = "";
                                }
                            }
                        }
                    }
                    String str8 = kr2Var3.f403378m;
                    if (str8 != null && str8.length() != 0) {
                        z18 = false;
                    }
                    if (!z18) {
                        String str9 = kr2Var3.f403378m;
                        if (str9 == null) {
                            str9 = "";
                        }
                        String str10 = kr2Var3.f403377i;
                        if (str10 == null) {
                            str10 = "";
                        }
                        p1(str9, str10);
                        if (kr2Var3.f403372d == 2 && i16 == 0) {
                            i16 = kr2Var3.f403373e;
                        }
                        String str11 = kr2Var3.f403378m;
                        if (str11 == null) {
                            str11 = "";
                        }
                        linkedList.addAll(r1(str11, z16, i16, str2));
                    }
                    A1(str);
                }
            } else if (kr2Var.f403372d == 2 && i16 != 0 && (i17 = kr2Var.f403373e - i16) >= 0) {
                kr2Var.f403373e = i17;
                if (i17 <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotCtrInfo", "removeShowInfoWithPath remove showInfo removePath:" + str + " count:" + i16 + '!', null);
                    kr2 kr2Var5 = (kr2) this.K.remove(str);
                    if (kr2Var5 != null) {
                        linkedList.add(str);
                        String str12 = kr2Var5.f403378m;
                        if (str12 != null && str12.length() != 0) {
                            z18 = false;
                        }
                        if (!z18) {
                            String str13 = kr2Var5.f403378m;
                            if (str13 == null) {
                                str13 = "";
                            }
                            String str14 = kr2Var5.f403377i;
                            if (str14 == null) {
                                str14 = "";
                            }
                            p1(str13, str14);
                            String str15 = kr2Var5.f403378m;
                            if (str15 == null) {
                                str15 = "";
                            }
                            linkedList.addAll(r1(str15, false, i16, str2));
                        }
                        A1(str);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "removeShowInfoWithPath by count removePath:" + str + " count:" + i16, null);
                    String str16 = kr2Var.f403378m;
                    if (str16 == null) {
                        str16 = "";
                    }
                    r1(str16, z16, i16, str2);
                }
            }
        }
        return linkedList;
    }

    public final boolean t1(String str, long j16, int i16) {
        if (j16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "setExpose fail,path=" + str + " exposeTime=" + j16 + " exposeExpiredTime=" + i16, null);
            return false;
        }
        long jC = kc.c();
        if (jC >= i16 + j16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "setExpose time out,path=" + str + " exposeTime=" + j16 + " exposeExpiredTime=" + i16 + ",now=" + jC, null);
            return false;
        }
        mr2 mr2VarO0 = O0(str);
        if (mr2VarO0 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "setExpose path=" + str + " modify exposeTime from " + mr2VarO0.f405110e + " to " + j16 + " ,exposeExpiredTime=" + i16 + ",now=" + jC, null);
            mr2VarO0.f405110e = j16;
            mr2VarO0.f405109d = str;
            return true;
        }
        mr2 mr2Var = new mr2();
        mr2Var.f405110e = j16;
        mr2Var.f405109d = str;
        this.field_exposeInfo.f404337d.add(mr2Var);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "setExpose path=" + str + " exposeTime=" + j16 + " exposeExpiredTime=" + i16 + ",now=" + jC, null);
        return true;
    }

    public String toString() {
        LinkedList<mr2> linkedList;
        StringBuilder sb6 = new StringBuilder("{hash=");
        sb6.append(hashCode());
        sb6.append(" tipsId=");
        sb6.append(this.field_tipsId);
        sb6.append(" tips_uuid=");
        sb6.append(this.field_tips_uuid);
        sb6.append(" revokeId=");
        sb6.append(this.field_revokeId);
        sb6.append(" time=");
        sb6.append(this.field_time);
        sb6.append(" type=");
        lk2 lk2Var = this.field_ctrInfo;
        ArrayList arrayList = null;
        sb6.append(lk2Var != null ? Integer.valueOf(lk2Var.f404135e) : null);
        sb6.append(" businessType=");
        sb6.append(this.field_businessType);
        sb6.append(" priority=");
        lk2 lk2Var2 = this.field_ctrInfo;
        sb6.append(lk2Var2 != null ? Integer.valueOf(lk2Var2.f404134d) : null);
        sb6.append(" tab_type=");
        nk2 nk2Var = this.N;
        sb6.append(nk2Var.getInteger(9));
        sb6.append(" object_id=");
        sb6.append(ah0.v.t(nk2Var.getLong(3)));
        sb6.append(" tab_tips_object_id=");
        hq2 hq2Var = (hq2) nk2Var.getCustom(23);
        sb6.append(ah0.v.t(hq2Var != null ? hq2Var.f400963g : 0L));
        sb6.append(" exposeInfo=");
        lr2 lr2Var = this.field_exposeInfo;
        if (lr2Var != null && (linkedList = lr2Var.f404337d) != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (mr2 mr2Var : linkedList) {
                arrayList.add(mr2Var.f405109d + ',' + mr2Var.f405110e);
            }
        }
        sb6.append(arrayList);
        sb6.append(" username=");
        sb6.append(this.field_username);
        sb6.append('}');
        return sb6.toString();
    }

    public final boolean u1(String path, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", "setExposeExpiredInfo path=" + path + " exposeTime=" + j16 + ' ' + this, null);
        if ((path.length() == 0) || j16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "setExposeExpiredInfo but path=" + path + " exposeTime=" + j16, null);
            return false;
        }
        synchronized (this) {
            kr2 kr2VarP0 = P0(path);
            if (kr2VarP0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "setExposeExpiredInfo path=" + path + " exposeTime=" + j16 + ", but showInfo is null!", null);
                return false;
            }
            int i16 = kr2VarP0.G * 1000;
            if (i16 <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "setExposeExpiredInfo path=" + path + " but exposeExpiredTime=" + i16 + '!', null);
                return false;
            }
            mr2 mr2VarO0 = O0(path);
            long j17 = mr2VarO0 != null ? mr2VarO0.f405110e : 0L;
            if (j17 <= 0) {
                return t1(path, j16, i16);
            }
            if (z16) {
                return t1(path, j16, i16);
            }
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", "setExposeExpiredInfo path=" + path + " but have set exposeTime:" + j17, null);
            return false;
        }
    }

    public final boolean v1(pp2.v8 storage, boolean z16) {
        String strB;
        ra raVarF0;
        kotlin.jvm.internal.o.g(storage, "storage");
        String str = this.field_ctrInfo.f404138h;
        if (!(!(str == null || str.length() == 0))) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfo", this.field_tipsId + " is inValid", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("[store](");
        sb6.append(Thread.currentThread().getName());
        sb6.append(") ");
        sb6.append(this);
        sb6.append(" apiWithSync=");
        sb6.append(S0());
        sb6.append(' ');
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            strB = com.tencent.mm.sdk.platformtools.c4.b(true);
            kotlin.jvm.internal.o.d(strB);
        } else {
            strB = "";
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (S0()) {
            synchronized (this) {
                raVarF0 = F0();
            }
        } else {
            raVarF0 = F0();
        }
        pa paVar = new pa(this, storage, raVarF0, jCurrentTimeMillis);
        if (z16) {
            ah0.v.N("Finder.RedDotCtrInfo", new oa(paVar));
        } else {
            paVar.invoke();
        }
        return true;
    }

    public final ra y0(lk2 proto) {
        boolean z16;
        ConcurrentHashMap concurrentHashMap;
        List list;
        nk2 nk2Var = this.N;
        kotlin.jvm.internal.o.g(proto, "proto");
        this.field_ctrInfo = proto;
        this.field_ctrType = proto.f404135e;
        int iV0 = V0(false);
        this.field_businessType = iV0;
        if (iV0 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotCtrInfo", "build fixBusinessType from " + this.field_businessType + " to " + proto.f404153z + '!', null);
            this.field_businessType = proto.f404153z;
        }
        this.field_expiredTime = proto.f404139i;
        this.field_tipsId = proto.f404138h;
        this.field_tips_uuid = proto.f404151x;
        if (this.field_time <= 0) {
            this.field_time = kc.c();
        }
        String str = proto.f404144q;
        if (str == null) {
            str = "";
        }
        this.field_username = str;
        if (this.field_exposeInfo == null) {
            this.field_exposeInfo = new lr2();
        }
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = new FinderTipsShowEntranceExtInfo();
        LinkedList show_infos = proto.f404137g;
        kotlin.jvm.internal.o.f(show_infos, "show_infos");
        Iterator it = show_infos.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                break;
            }
            kr2 kr2Var = (kr2) it.next();
            if (kr2Var.f403379n == 1) {
                com.tencent.mm.protobuf.g gVar = kr2Var.f403380o;
                finderTipsShowEntranceExtInfo.parseFrom(gVar != null ? gVar.f181696a : null);
            }
        }
        this.field_tipsShowEntranceExtInfo = finderTipsShowEntranceExtInfo;
        try {
            com.tencent.mm.protobuf.g gVar2 = this.field_ctrInfo.f404136f;
            if (gVar2 != null) {
                nk2Var.parseFrom(gVar2.f181696a);
            }
            if (nk2Var.getInteger(9) == 0) {
                FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo2 = this.field_tipsShowEntranceExtInfo;
                nk2Var.set(7, finderTipsShowEntranceExtInfo2.getByteString(6));
                nk2Var.set(1, finderTipsShowEntranceExtInfo2.getString(3));
                nk2Var.set(9, Integer.valueOf(finderTipsShowEntranceExtInfo2.getInteger(2) == 0 ? -1 : finderTipsShowEntranceExtInfo2.getInteger(2)));
                nk2Var.set(3, Long.valueOf(finderTipsShowEntranceExtInfo2.getLong(0)));
                nk2Var.set(8, finderTipsShowEntranceExtInfo2.getString(1));
                StringBuilder sb6 = new StringBuilder("[parseRedDotExtInfo] use old logic username=");
                sb6.append(nk2Var.getString(1));
                sb6.append(" object_id=");
                sb6.append(nk2Var.getLong(3));
                sb6.append(" tabTipsByPassInfo=");
                if (nk2Var.getByteString(7) == null) {
                    z16 = false;
                }
                sb6.append(z16);
                sb6.append(" tipsId=");
                sb6.append(this.field_tipsId);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", sb6.toString(), null);
            } else {
                StringBuilder sb7 = new StringBuilder("[parseRedDotExtInfo] username=");
                sb7.append(nk2Var.getString(1));
                sb7.append(" object_id=");
                sb7.append(nk2Var.getLong(3));
                sb7.append(" tabTipsByPassInfo=");
                if (nk2Var.getByteString(7) == null) {
                    z16 = false;
                }
                sb7.append(z16);
                sb7.append(" tipsId=");
                sb7.append(this.field_tipsId);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfo", sb7.toString(), null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("Finder.RedDotCtrInfo", "", e16);
        }
        this.field_revokeId = nk2Var.getString(0);
        proto.C = nk2Var.getLong(3);
        LinkedList<kr2> linkedList = new LinkedList();
        LinkedList show_infos2 = this.field_ctrInfo.f404137g;
        kotlin.jvm.internal.o.f(show_infos2, "show_infos");
        Iterator it5 = show_infos2.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            concurrentHashMap = this.L;
            if (!zHasNext) {
                break;
            }
            kr2 kr2Var2 = (kr2) it5.next();
            if (com.tencent.mm.sdk.platformtools.x8.K0(kr2Var2.f403391z)) {
                kr2Var2.f403391z = this.field_username;
            }
            ConcurrentHashMap concurrentHashMap2 = this.K;
            String str2 = kr2Var2.f403377i;
            if (str2 == null) {
                str2 = "";
            }
            concurrentHashMap2.put(str2, kr2Var2);
            if (kr2Var2.f403376h == 2) {
                String str3 = kr2Var2.f403377i;
                if (str3 == null) {
                    str3 = "";
                }
                List listSynchronizedList = Collections.synchronizedList(new LinkedList());
                kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
                concurrentHashMap.put(str3, listSynchronizedList);
                linkedList.add(kr2Var2);
            }
        }
        for (kr2 kr2Var3 : linkedList) {
            LinkedList<kr2> show_infos3 = this.field_ctrInfo.f404137g;
            kotlin.jvm.internal.o.f(show_infos3, "show_infos");
            for (kr2 kr2Var4 : show_infos3) {
                if (kotlin.jvm.internal.o.b(kr2Var4.f403378m, kr2Var3.f403377i) && (list = (List) concurrentHashMap.get(kr2Var3.f403377i)) != null) {
                    String str4 = kr2Var4.f403377i;
                    if (str4 == null) {
                        str4 = "";
                    }
                    list.add(str4);
                }
            }
        }
        return this;
    }
}
