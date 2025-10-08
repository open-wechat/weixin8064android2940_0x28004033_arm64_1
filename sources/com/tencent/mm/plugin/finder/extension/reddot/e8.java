package com.tencent.mm.plugin.finder.extension.reddot;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.ad0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import wq4.el2;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class e8 implements ea {

    /* renamed from: a, reason: collision with root package name */
    public final h9 f99674a;

    /* renamed from: b, reason: collision with root package name */
    public final pp2.v8 f99675b;

    /* renamed from: c, reason: collision with root package name */
    public final da f99676c;

    /* renamed from: d, reason: collision with root package name */
    public final String f99677d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f99678e;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f99679f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f99680g;

    public e8(h9 manager, pp2.v8 storage, da freqController) {
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(storage, "storage");
        kotlin.jvm.internal.o.g(freqController, "freqController");
        this.f99674a = manager;
        this.f99675b = storage;
        this.f99676c = freqController;
        this.f99677d = "Finder.RedDotManagerCrossPlatformNative";
        this.f99678e = new ConcurrentHashMap();
        this.f99679f = new ConcurrentHashMap();
        this.f99680g = oh5.h.a(new d8(this));
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public ra a(String path, String tipsUuid, boolean z16, boolean z17) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(tipsUuid, "tipsUuid");
        List list = (List) this.f99678e.get(path);
        Object obj = null;
        if (list != null) {
            synchronized (list) {
                arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    ra raVar = (ra) obj2;
                    boolean z18 = (raVar.I0(k12.b.f285577e.m0()) && kotlin.jvm.internal.o.b(raVar.field_tips_uuid, tipsUuid)) && f8.f99726a.a("getByTipsUuid", path);
                    if (z16) {
                        z18 = z18 && !((r4) this.f99676c).C(path, raVar);
                    }
                    if (z18) {
                        arrayList2.add(obj2);
                    }
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        List listC1 = this.f99674a.c1("getByTipsUuid", arrayList, path, z16, z17);
        if (listC1 == null) {
            return null;
        }
        synchronized (listC1) {
            ListIterator listIterator = listC1.listIterator(listC1.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object objPrevious = listIterator.previous();
                if (((ra) objPrevious).P0(path) != null) {
                    obj = objPrevious;
                    break;
                }
            }
        }
        return (ra) obj;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public boolean b(String path, List ctrlTypeList) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(ctrlTypeList, "ctrlTypeList");
        List list = (List) this.f99678e.get(path);
        int i16 = -1;
        if (list != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (ctrlTypeList.contains(Integer.valueOf(((ra) it.next()).field_ctrInfo.f404135e))) {
                        i16 = i17;
                        break;
                    }
                    i17++;
                }
            }
        }
        return i16 >= 0;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public ra c(String str) {
        ConcurrentHashMap concurrentHashMap = this.f99679f;
        if (str == null) {
            str = "";
        }
        return (ra) concurrentHashMap.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.HashMap d(java.lang.String r13, java.util.List r14) {
        /*
            r12 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.g(r13, r0)
            com.tencent.mm.plugin.finder.extension.reddot.m3 r0 = com.tencent.mm.plugin.finder.extension.reddot.r4.H
            java.util.List r0 = r0.e()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L12:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lae
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            java.util.concurrent.ConcurrentHashMap r4 = r12.f99678e
            java.lang.Object r4 = r4.get(r3)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L12
            monitor-enter(r4)
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lab
            r5.<init>()     // Catch: java.lang.Throwable -> Lab
            java.util.Iterator r6 = r4.iterator()     // Catch: java.lang.Throwable -> Lab
        L32:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> Lab
            r8 = 1
            r9 = 0
            if (r7 == 0) goto L70
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> Lab
            r10 = r7
            com.tencent.mm.plugin.finder.extension.reddot.ra r10 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r10     // Catch: java.lang.Throwable -> Lab
            boolean r11 = r10.I0(r13)     // Catch: java.lang.Throwable -> Lab
            if (r11 == 0) goto L69
            if (r14 == 0) goto L51
            boolean r11 = r14.contains(r3)     // Catch: java.lang.Throwable -> Lab
            if (r11 != r8) goto L51
            r11 = r8
            goto L52
        L51:
            r11 = r9
        L52:
            if (r11 != 0) goto L5e
            com.tencent.mm.plugin.finder.extension.reddot.da r11 = r12.f99676c     // Catch: java.lang.Throwable -> Lab
            com.tencent.mm.plugin.finder.extension.reddot.r4 r11 = (com.tencent.mm.plugin.finder.extension.reddot.r4) r11     // Catch: java.lang.Throwable -> Lab
            boolean r10 = r11.C(r3, r10)     // Catch: java.lang.Throwable -> Lab
            if (r10 != 0) goto L69
        L5e:
            com.tencent.mm.plugin.finder.extension.reddot.f8 r10 = com.tencent.mm.plugin.finder.extension.reddot.f8.f99726a     // Catch: java.lang.Throwable -> Lab
            java.lang.String r11 = "collectFindTabRedDot"
            boolean r10 = r10.a(r11, r3)     // Catch: java.lang.Throwable -> Lab
            if (r10 == 0) goto L69
            goto L6a
        L69:
            r8 = r9
        L6a:
            if (r8 == 0) goto L32
            r5.add(r7)     // Catch: java.lang.Throwable -> Lab
            goto L32
        L70:
            monitor-exit(r4)
            monitor-enter(r5)
            int r4 = r5.size()     // Catch: java.lang.Throwable -> La8
            java.util.ListIterator r4 = r5.listIterator(r4)     // Catch: java.lang.Throwable -> La8
        L7a:
            boolean r6 = r4.hasPrevious()     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto L93
            java.lang.Object r6 = r4.previous()     // Catch: java.lang.Throwable -> La8
            r7 = r6
            com.tencent.mm.plugin.finder.extension.reddot.ra r7 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r7     // Catch: java.lang.Throwable -> La8
            wq4.kr2 r7 = r7.P0(r3)     // Catch: java.lang.Throwable -> La8
            if (r7 == 0) goto L8f
            r7 = r8
            goto L90
        L8f:
            r7 = r9
        L90:
            if (r7 == 0) goto L7a
            goto L94
        L93:
            r6 = r1
        L94:
            monitor-exit(r5)
            com.tencent.mm.plugin.finder.extension.reddot.ra r6 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r6
            if (r6 == 0) goto L12
            if (r2 != 0) goto La0
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
        La0:
            java.lang.Object r3 = r2.put(r3, r6)
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r3
            goto L12
        La8:
            r13 = move-exception
            monitor-exit(r5)
            throw r13
        Lab:
            r13 = move-exception
            monitor-exit(r4)
            throw r13
        Lae:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.e8.d(java.lang.String, java.util.List):java.util.HashMap");
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public LinkedList e(int i16, String username) {
        kotlin.jvm.internal.o.g(username, "username");
        HashMap mapZ = z(i16, w7.f100190d, username);
        LinkedList linkedList = new LinkedList();
        Iterator it = mapZ.entrySet().iterator();
        while (it.hasNext()) {
            linkedList.addAll((Collection) ((Map.Entry) it.next()).getValue());
        }
        return linkedList;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void f(String groupId) throws Throwable {
        kotlin.jvm.internal.o.g(groupId, "groupId");
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = this.f99678e;
        synchronized (concurrentHashMap) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Iterable<ra> iterable = (Iterable) ((Map.Entry) it.next()).getValue();
                synchronized (iterable) {
                    for (ra raVar : iterable) {
                        if (kotlin.jvm.internal.o.b(raVar.field_ctrInfo.f404148u, groupId)) {
                            arrayList.add(raVar);
                        }
                    }
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            this.f99674a.b1((ra) it5.next());
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public HashSet g(int i16, String username, di5.l filter) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(filter, "filter");
        boolean zAa = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).aa();
        String str = this.f99677d;
        if (zAa && !m2.a(Integer.valueOf(i16))) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[clearCtrlInfo] \u9752\u5c11\u5e74\u6a21\u5f0f\u4e14\u53ea\u770b\u5173\u6ce8\u7684\u6a21\u5f0f\u4e0b\u53eaclear\u5173\u6ce8\u7684\u7ea2\u70b9\u5c55\u793a", null);
            return new HashSet();
        }
        HashMap mapZ = z(i16, filter, username);
        if (!mapZ.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[clearCtrlInfo] type=" + i16 + " removeRedDot clearMap=" + mapZ, null);
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : mapZ.entrySet()) {
            List list = (List) this.f99678e.get((String) entry.getKey());
            if (list != null) {
                ah0.v.F(list, new z7(entry));
            }
            for (ra raVar : (Iterable) entry.getValue()) {
                if (!hashSet.contains(raVar)) {
                    ht4.e0 e0Var = ra.Q;
                    raVar.J0(this.f99675b, true);
                    hashSet.add(raVar);
                }
            }
        }
        ArrayList arrayList = new ArrayList(mapZ.size());
        Iterator it = mapZ.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return ph5.n0.O0(arrayList);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public boolean h(ra ctrlInfo, String path, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(path, "path");
        boolean zU1 = ctrlInfo.u1(path, j16, z16);
        if (zU1) {
            ra.y1(ctrlInfo, this.f99675b, false, 2, null);
        }
        return zU1;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public ra i(String path, String str, boolean z16, boolean z17) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.o.g(path, "path");
        List list = (List) this.f99678e.get(path);
        Object obj = null;
        if (list != null) {
            synchronized (list) {
                arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    ra raVar = (ra) obj2;
                    boolean z18 = raVar.I0(str) && f8.f99726a.a("ctrlInfoAtPath", path) && !raVar.h1(path, "ctrlInfoAtPath_n");
                    if (z16) {
                        z18 = z18 && !((r4) this.f99676c).C(path, raVar);
                    }
                    if (z18) {
                        arrayList2.add(obj2);
                    }
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        List listC1 = this.f99674a.c1("ctrlInfoAtPath", arrayList, path, z16, z17);
        if (listC1 == null) {
            return null;
        }
        synchronized (listC1) {
            ListIterator listIterator = listC1.listIterator(listC1.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object objPrevious = listIterator.previous();
                if (((ra) objPrevious).P0(path) != null) {
                    obj = objPrevious;
                    break;
                }
            }
        }
        return (ra) obj;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void j() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f99677d, "onAccountChange", null);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void k(RecyclerView swipeView, int i16) {
        kotlin.jvm.internal.o.g(swipeView, "swipeView");
        ((u9) ((oh5.n) this.f99680g).getValue()).a(swipeView, i16);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public List l(String source, di5.l freqControl) {
        Object objM311constructorimpl;
        pp2.v8 v8Var;
        Object[] objArr;
        String str;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(freqControl, "freqControl");
        this.f99678e.clear();
        this.f99679f.clear();
        oh5.g gVar = this.f99680g;
        u9 u9Var = (u9) ((oh5.n) gVar).getValue();
        u9Var.getClass();
        ah0.v.V(new s9(u9Var));
        LinkedList linkedList = new LinkedList();
        pp2.v8 v8Var2 = this.f99675b;
        LinkedList<ra> linkedListA = v8Var2.a();
        int size = linkedListA.size();
        p2 p2Var = p2.f99977a;
        String str2 = this.f99677d;
        boolean z16 = false;
        p2Var.a(str2, v8Var2, linkedListA, false);
        int size2 = linkedListA.size();
        e1.f99664a.a(linkedListA);
        Object[] objArr2 = null;
        com.tencent.mm.sdk.platformtools.m2.j(str2, source + " loadCtrlInfo beforeCheckCount=" + size + " afterCheckCount=" + size2, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            for (ra raVar : linkedListA) {
                if (raVar.m1()) {
                    com.tencent.mm.sdk.platformtools.m2.s(str2, "[prepare] showInfo is empty! " + raVar, objArr2);
                    raVar.J0(v8Var2, z16);
                } else if (raVar.g1()) {
                    com.tencent.mm.sdk.platformtools.m2.s(str2, "[prepare] isExpired! " + raVar, objArr2);
                    raVar.J0(v8Var2, z16);
                } else {
                    lk2 field_ctrInfo = raVar.field_ctrInfo;
                    kotlin.jvm.internal.o.f(field_ctrInfo, "field_ctrInfo");
                    raVar.y0(field_ctrInfo);
                    lk2 lk2Var = raVar.field_ctrInfo;
                    String str3 = (lk2Var == null || (str = lk2Var.f404144q) == null) ? "" : str;
                    for (String str4 : raVar.Z0("loadCtrlInfoFromDB")) {
                        String str5 = str3;
                        n("disposeExposeExpiredPath_" + str4, raVar, str4, true, str5, x7.f100215d);
                        objArr2 = objArr2;
                        raVar = raVar;
                        str3 = str5;
                        v8Var2 = v8Var2;
                    }
                    String str6 = str3;
                    ra raVar2 = raVar;
                    v8Var = v8Var2;
                    objArr = objArr2;
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "[loadCtrlInfoFromDB] source=" + source + " username=" + str6 + ' ' + j42.n0.e(raVar2.field_ctrInfo) + " revokeId=" + raVar2.field_revokeId, objArr);
                    if (com.tencent.mm.sdk.platformtools.m2.k()) {
                        raVar2.c1().getString(5);
                        String str7 = raVar2.field_ctrInfo.f404147t;
                    }
                    if (!raVar2.K.isEmpty()) {
                        HashSet hashSetY = y(str6, raVar2, false);
                        freqControl.invoke(hashSetY);
                        ((u9) ((oh5.n) gVar).getValue()).b(raVar2);
                        linkedList.add(new oh5.l(raVar2, hashSetY));
                    }
                    objArr2 = objArr;
                    v8Var2 = v8Var;
                    z16 = false;
                }
                v8Var = v8Var2;
                objArr = objArr2;
                objArr2 = objArr;
                v8Var2 = v8Var;
                z16 = false;
            }
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.n(str2, thM314exceptionOrNullimpl, "", new Object[0]);
        }
        return linkedList;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public Set m(ra raVar, kr2 kr2Var, el2 revokeInfo) throws JSONException {
        kotlin.jvm.internal.o.g(revokeInfo, "revokeInfo");
        HashSet hashSet = new HashSet();
        int integer = revokeInfo.getInteger(1);
        g2 g2Var = h2.f99748c;
        fk2.q2 q2Var = fk2.q2.f230565a;
        h9 h9Var = this.f99674a;
        if (integer == 0) {
            if (kr2Var == null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20951, 0, 0, 3, "", revokeInfo.getString(0), Integer.valueOf(revokeInfo.getInteger(1)), "");
            } else if (raVar != null) {
                fk2.q2.j(q2Var, raVar, kr2Var, 1, revokeInfo.getInteger(1), null, null, 48, null);
            }
            String string = revokeInfo.getString(0);
            if (string == null) {
                string = "";
            }
            if (g2Var.a(string)) {
                h9 h9Var2 = this.f99674a;
                String string2 = revokeInfo.getString(0);
                for (ra raVar2 : pp2.c9.T0(h9Var2, "revokeRedDotPath#0", string2 == null ? "" : string2, null, 4, null)) {
                    h9Var.m0("revokeRedDotPath#0", raVar2);
                    hashSet.addAll(raVar2.Q0());
                }
            } else {
                String string3 = revokeInfo.getString(0);
                if (string3 == null) {
                    string3 = "";
                }
                h9Var.o0(string3, "revokeRedDotPath#0");
                String string4 = revokeInfo.getString(0);
                hashSet.addAll(h9Var.Q(string4 != null ? string4 : ""));
            }
        } else if (revokeInfo.getInteger(1) == 1) {
            StringBuilder sb6 = new StringBuilder();
            LinkedList list = revokeInfo.getList(2);
            kotlin.jvm.internal.o.f(list, "getTips_id_list(...)");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb6.append(((String) it.next()) + ';');
            }
            wk5.n0.S(sb6, ";");
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            c0Var.f292771d = true;
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            String string5 = revokeInfo.getString(0);
            if (string5 == null) {
                string5 = "";
            }
            if (g2Var.a(string5)) {
                String string6 = revokeInfo.getString(0);
                for (ra raVar3 : h9Var.L("revokeRedDotPath#1", string6 != null ? string6 : "", new b8(revokeInfo, c0Var2, c0Var))) {
                    hashSet.addAll(raVar3.Q0());
                    h9Var.m0("revokeRedDotPath#1", raVar3);
                }
            } else {
                h9 h9Var3 = this.f99674a;
                String string7 = revokeInfo.getString(0);
                hashSet.addAll(pp2.c9.B(h9Var3, string7 == null ? "" : string7, new c8(revokeInfo, c0Var, c0Var2, this), false, null, 12, null));
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f99677d, "[revokePathRedDot] isHasDisposed=" + c0Var2.f292771d + " isAllDisposed=" + c0Var.f292771d + " tipsList=" + ((Object) sb6), null);
            boolean z16 = c0Var2.f292771d;
            if (z16 && c0Var.f292771d) {
                if (raVar != null && kr2Var != null) {
                    int integer2 = revokeInfo.getInteger(1);
                    String string8 = sb6.toString();
                    kotlin.jvm.internal.o.f(string8, "toString(...)");
                    fk2.q2.j(q2Var, raVar, kr2Var, 1, integer2, string8, null, 32, null);
                }
            } else if (!z16 || c0Var.f292771d) {
                if (!z16 && raVar != null && kr2Var != null) {
                    int integer3 = revokeInfo.getInteger(1);
                    String string9 = sb6.toString();
                    kotlin.jvm.internal.o.f(string9, "toString(...)");
                    fk2.q2.j(q2Var, raVar, kr2Var, 4, integer3, string9, null, 32, null);
                }
            } else if (raVar != null && kr2Var != null) {
                int integer4 = revokeInfo.getInteger(1);
                String string10 = sb6.toString();
                kotlin.jvm.internal.o.f(string10, "toString(...)");
                fk2.q2.j(q2Var, raVar, kr2Var, 2, integer4, string10, null, 32, null);
            }
        }
        return hashSet;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public HashSet n(String source, ra ctrlInfo, String path, boolean z16, String username, di5.l call) {
        List list;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(call, "call");
        HashSet hashSet = new HashSet();
        if (!ctrlInfo.G0(path)) {
            return hashSet;
        }
        hashSet.add(path);
        if (((Boolean) call.invoke(ctrlInfo)).booleanValue()) {
            LinkedList linkedListC1 = ra.C1(ctrlInfo, path, z16, 0, username, 4, null);
            if (linkedListC1.size() > 0 && ctrlInfo.v1(this.f99675b, true)) {
                hashSet.addAll(linkedListC1);
            }
            if (ctrlInfo.m1() && (list = (List) this.f99678e.get(path)) != null) {
                ah0.v.F(list, new a8(ctrlInfo));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f99677d, source + " removeRedDotAtPath path=" + path + " removePathSet=" + hashSet + " hash=" + hashCode() + ' ' + j00.o.f275256a.b(), null);
        return hashSet;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public List o(String path, String finderUserName, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : this.f99678e.entrySet()) {
            synchronized (entry.getValue()) {
                for (ra raVar : (List) entry.getValue()) {
                    if (raVar.L0(finderUserName) && raVar.P0(path) != null && f8.f99726a.a("ctrlInfoListAtPath", path)) {
                        if (z16 ? !((r4) this.f99676c).C(path, raVar) : true) {
                            hashSet.add(raVar);
                        }
                    }
                }
            }
        }
        if ((!hashSet.isEmpty()) && z17 && ((r4) this.f99676c).m()) {
            HashMap mapD = d(finderUserName, null);
            Iterator it = hashSet.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                if (((r4) this.f99676c).E("getCtrlInfoByPath", path, (ra) next, mapD)) {
                    it.remove();
                }
            }
        }
        return ph5.n0.Q0(hashSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0052 A[EDGE_INSN: B:46:0x0052->B:26:0x0052 BREAK  A[LOOP:1: B:10:0x0027->B:49:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[LOOP:1: B:10:0x0027->B:49:?, LOOP_END, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean p(java.lang.String r9) {
        /*
            r8 = this;
            java.util.concurrent.ConcurrentHashMap r0 = r8.f99678e
            java.util.Collection r0 = r0.values()
            java.lang.String r1 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            monitor-enter(r0)
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L5c
        L12:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L5c
            r3 = 0
            if (r2 == 0) goto L5a
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L5c
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L5c
            kotlin.jvm.internal.o.d(r2)     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L5c
            java.util.Iterator r4 = r2.iterator()     // Catch: java.lang.Throwable -> L57
        L27:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L57
            r6 = 1
            if (r5 == 0) goto L51
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L57
            r7 = r5
            com.tencent.mm.plugin.finder.extension.reddot.ra r7 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r7     // Catch: java.lang.Throwable -> L57
            java.lang.String r7 = r7.field_tips_uuid     // Catch: java.lang.Throwable -> L57
            boolean r7 = kotlin.jvm.internal.o.b(r7, r9)     // Catch: java.lang.Throwable -> L57
            if (r7 == 0) goto L4d
            if (r9 == 0) goto L48
            int r7 = r9.length()     // Catch: java.lang.Throwable -> L57
            if (r7 != 0) goto L46
            goto L48
        L46:
            r7 = r3
            goto L49
        L48:
            r7 = r6
        L49:
            if (r7 != 0) goto L4d
            r7 = r6
            goto L4e
        L4d:
            r7 = r3
        L4e:
            if (r7 == 0) goto L27
            goto L52
        L51:
            r5 = 0
        L52:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5c
            if (r5 == 0) goto L12
            monitor-exit(r0)
            return r6
        L57:
            r9 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5c
            throw r9     // Catch: java.lang.Throwable -> L5c
        L5a:
            monitor-exit(r0)
            return r3
        L5c:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.e8.p(java.lang.String):boolean");
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public oh5.l q(String source, ra info) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(info, "info");
        lk2 field_ctrInfo = info.field_ctrInfo;
        kotlin.jvm.internal.o.f(field_ctrInfo, "field_ctrInfo");
        String strB = j42.n0.b(field_ctrInfo);
        HashSet hashSetG = g(info.field_ctrInfo.f404135e, strB, s7.f100124d);
        com.tencent.mm.sdk.platformtools.m2.j(this.f99677d, "[addNewRedDot] source=" + source + " username=" + strB + ' ' + j42.n0.e(info.field_ctrInfo) + " revokeId=" + info.field_revokeId, null);
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            info.c1().getString(5);
            String str = info.field_ctrInfo.f404147t;
        }
        HashSet hashSetY = y(strB, info, true);
        ((u9) ((oh5.n) this.f99680g).getValue()).b(info);
        return new oh5.l(hashSetY, hashSetG);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void r(ra ctrlInfo) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        ra.y1(ctrlInfo, this.f99675b, false, 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public HashSet s(ra ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        HashSet hashSet = new HashSet();
        for (String str : ctrInfo.Q0()) {
            List list = (List) this.f99678e.get(str);
            if (list != null) {
                ah0.v.F(list, new y7(ctrInfo));
            }
            hashSet.add(str);
        }
        ctrInfo.J0(this.f99675b, true);
        return hashSet;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void t(String removePath, ra ctrlInfo) {
        List list;
        kotlin.jvm.internal.o.g(removePath, "removePath");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        if (!ctrlInfo.m1() || (list = (List) this.f99678e.get(removePath)) == null) {
            return;
        }
        list.remove(ctrlInfo);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public Set u() {
        HashSet hashSet = new HashSet();
        ConcurrentHashMap concurrentHashMap = this.f99678e;
        synchronized (concurrentHashMap) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                hashSet.addAll((Collection) ((Map.Entry) it.next()).getValue());
            }
        }
        return hashSet;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void v() {
        ConcurrentHashMap concurrentHashMap = this.f99678e;
        kotlin.jvm.internal.o.g(concurrentHashMap, "<this>");
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            sb7.append(':');
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ra) it.next()).field_tips_uuid);
            }
            sb7.append(arrayList);
            sb7.append('\n');
            sb6.append(sb7.toString());
        }
        com.tencent.mm.sdk.platformtools.m2.j("[prepare] all ctrInfo:", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void w(ra raVar) {
        String str;
        if (raVar == null || (str = raVar.field_revokeId) == null) {
            return;
        }
        this.f99679f.put(str, raVar);
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public Map x() {
        ConcurrentHashMap concurrentHashMap = this.f99678e;
        Enumeration enumerationKeys = concurrentHashMap.keys();
        kotlin.jvm.internal.o.f(enumerationKeys, "keys(...)");
        ArrayList list = Collections.list(enumerationKeys);
        kotlin.jvm.internal.o.f(list, "list(...)");
        com.tencent.mm.sdk.platformtools.m2.j(this.f99677d, "removeAllCtrlInfo list:" + list, null);
        HashMap map = new HashMap(concurrentHashMap);
        concurrentHashMap.clear();
        return map;
    }

    public final HashSet y(String str, ra raVar, boolean z16) {
        HashSet hashSet = new HashSet();
        for (String str2 : raVar.Q0()) {
            ConcurrentHashMap concurrentHashMap = this.f99678e;
            List listSynchronizedList = (List) concurrentHashMap.get(str2);
            if (listSynchronizedList == null) {
                listSynchronizedList = Collections.synchronizedList(new LinkedList());
                kotlin.jvm.internal.o.d(listSynchronizedList);
                concurrentHashMap.put(str2, listSynchronizedList);
            }
            if (raVar.I0(str)) {
                ah0.v.F(listSynchronizedList, new t7(raVar));
                listSynchronizedList.add(raVar);
                ph5.g0.t(listSynchronizedList, rh5.a.a(u7.f100161d, v7.f100177d));
                hashSet.add(str2);
            }
        }
        if (z16) {
            ra.y1(raVar, this.f99675b, false, 2, null);
        }
        return hashSet;
    }

    public final HashMap z(int i16, di5.l lVar, String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f99677d, "getCtrlInfoMap type:" + i16 + " username=" + str, null);
        HashMap map = new HashMap();
        ConcurrentHashMap concurrentHashMap = this.f99678e;
        synchronized (concurrentHashMap) {
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterable<ra> iterable = (Iterable) entry.getValue();
                synchronized (iterable) {
                    for (ra raVar : iterable) {
                        if (raVar.L0(str) && (raVar.field_ctrInfo.f404135e == i16 || i16 == Integer.MIN_VALUE)) {
                            if (((Boolean) lVar.invoke(raVar)).booleanValue()) {
                                LinkedList linkedList = (LinkedList) map.get(str2);
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    map.put(str2, linkedList);
                                }
                                linkedList.add(raVar);
                            }
                        }
                    }
                }
            }
        }
        return map;
    }
}
