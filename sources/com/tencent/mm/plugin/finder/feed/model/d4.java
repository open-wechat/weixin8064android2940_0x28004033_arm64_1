package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import wq4.ad2;
import wq4.jp1;
import wq4.rv1;
import wq4.vq0;
import wq4.vt0;

/* loaded from: classes2.dex */
public final class d4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e4 f101905a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.h0 f101906b;

    public d4(e4 e4Var, kotlin.jvm.internal.h0 h0Var) {
        this.f101905a = e4Var;
        this.f101906b = h0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        char c16;
        oh5.f0 f0Var;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.h0 h0Var = this.f101906b;
        e4 e4Var = this.f101905a;
        String str = e4Var.f101955g;
        Vector vector = e4Var.f101959n;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[onCgiBack] errType=" + fVar.f66520a + " errCode=" + fVar.f66521b + " thread=" + Thread.currentThread(), null);
        int i16 = 0;
        try {
            if (fVar.f66520a == 0 && fVar.f66521b == 0 && fVar.f66523d != null) {
                StringBuilder sb6 = new StringBuilder("result [new] object_async_info_map.size = ");
                int i17 = 1;
                sb6.append(((vq0) fVar.f66523d).getList(1).size());
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                com.tencent.mm.sdk.platformtools.m2.j(str, "result [old] contact_async_info_map.size = " + ((vq0) fVar.f66523d).getList(2).size(), null);
                LinkedList list = ((vq0) fVar.f66523d).getList(1);
                kotlin.jvm.internal.o.f(list, "getObject_async_info_map(...)");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    e4Var.f101960o.add(Long.valueOf(((ad2) it.next()).getLong(0)));
                }
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                for (oh5.o oVar : (Iterable) h0Var.f292782d) {
                    j1 j1Var = j1.f102216a;
                    String userName = (String) oVar.f319917f;
                    kotlin.jvm.internal.o.g(userName, "userName");
                    ConcurrentHashMap concurrentHashMap = j1.f102218c;
                    synchronized (concurrentHashMap) {
                    }
                }
                if (((vq0) fVar.f66523d).getList(2).size() > 0) {
                    LinkedList<vt0> list2 = ((vq0) fVar.f66523d).getList(2);
                    kotlin.jvm.internal.o.f(list2, "getContact_async_info_map(...)");
                    for (vt0 vt0Var : list2) {
                        String string = vt0Var.getString(i16);
                        rv1 rv1Var = (rv1) vt0Var.getCustom(i17);
                        if (string != null && rv1Var != null) {
                            j1 j1Var2 = j1.f102216a;
                            if (j1Var2.d(string) == null) {
                                String string2 = rv1Var.getString(4);
                                if (((string2 == null || string2.length() == 0) ? 1 : i16) == 0) {
                                    String string3 = rv1Var.getString(4);
                                    j1Var2.a(string, string3 == null ? "" : string3, rv1Var);
                                    linkedList.add(new oh5.l(string, rv1Var));
                                    StringBuilder sb7 = new StringBuilder();
                                    sb7.append("response notice, noticeId: ");
                                    String string4 = rv1Var.getString(4);
                                    if (string4 == null) {
                                        string4 = "";
                                    }
                                    sb7.append(string4);
                                    com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                                }
                            }
                        }
                        String string5 = vt0Var.getString(0);
                        if (string5 != null) {
                            c16 = 2;
                            FinderObject finderObject = (FinderObject) vt0Var.getCustom(2);
                            if (finderObject != null) {
                                j1.f102216a.b(string5, finderObject);
                                linkedList2.add(new oh5.l(string5, finderObject));
                                StringBuilder sb8 = new StringBuilder();
                                sb8.append("response living tips, liveId: ");
                                jp1 liveInfo = finderObject.getLiveInfo();
                                sb8.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
                                com.tencent.mm.sdk.platformtools.m2.j(str, sb8.toString(), null);
                                f0Var = f0Var2;
                            } else {
                                f0Var = null;
                            }
                            if (f0Var == null) {
                                j1 j1Var3 = j1.f102216a;
                                ConcurrentHashMap concurrentHashMap2 = j1.f102218c;
                                synchronized (concurrentHashMap2) {
                                }
                            } else {
                                continue;
                            }
                        } else {
                            c16 = 2;
                        }
                        i16 = 0;
                        i17 = 1;
                    }
                }
                com.tencent.mm.sdk.platformtools.q3 q3VarT0 = e4Var.t0();
                int i18 = e4Var.f101966u;
                q3VarT0.removeMessages(i18);
                e4Var.t0().sendMessage(e4Var.t0().obtainMessage(i18, linkedList));
                com.tencent.mm.sdk.platformtools.q3 q3VarT02 = e4Var.t0();
                int i19 = e4Var.f101968w;
                q3VarT02.removeMessages(i19);
                e4Var.t0().sendMessage(e4Var.t0().obtainMessage(i19, linkedList2));
            }
        } catch (Throwable th6) {
            try {
                com.tencent.mm.sdk.platformtools.m2.n(str, th6, "preLoadFinderLiveNoticeInfo exception", new Object[0]);
                Iterable iterable = (Iterable) h0Var.f292782d;
                ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
                Iterator it5 = iterable.iterator();
                while (it5.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) ((oh5.o) it5.next()).f319915d).longValue()));
                }
            } finally {
                Iterable iterable2 = (Iterable) h0Var.f292782d;
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(iterable2, 10));
                Iterator it6 = iterable2.iterator();
                while (it6.hasNext()) {
                    arrayList2.add(Long.valueOf(((Number) ((oh5.o) it6.next()).f319915d).longValue()));
                }
                vector.removeAll(arrayList2);
            }
        }
        return f0Var2;
    }
}
