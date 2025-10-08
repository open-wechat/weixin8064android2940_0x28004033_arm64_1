package com.tencent.mm.plugin.label.ui.searchContact;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import es2.x;
import es2.z;
import fs2.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import nt0.n8;
import rg0.j1;
import zk5.k0;

/* loaded from: classes.dex */
public final class f extends qb3.a implements x {

    /* renamed from: d */
    public final String f134869d;

    /* renamed from: e */
    public final q3 f134870e;

    /* renamed from: f */
    public HashSet f134871f;

    /* renamed from: g */
    public ContactDataItemList f134872g;

    /* renamed from: h */
    public x f134873h;

    /* renamed from: i */
    public final String f134874i;

    /* renamed from: m */
    public final ArrayList f134875m;

    /* renamed from: n */
    public final ArrayList f134876n;

    /* renamed from: o */
    public final ArrayList f134877o;

    /* renamed from: p */
    public final ArrayList f134878p;

    public f(String query, q3 handler) {
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f134869d = "";
        this.f134869d = query;
        this.f134870e = handler;
        this.f134871f = new HashSet();
        Object objL = j1.u().d().l(2, null);
        kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.String");
        boolean z16 = x8.f182599a;
        this.f134874i = (String) objL;
        this.f134875m = new ArrayList();
        this.f134876n = new ArrayList();
        this.f134877o = new ArrayList();
        this.f134878p = new ArrayList();
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        m2.j("MicroMsg.Mvvm.ContactDataSource", "ftsResult = " + uVar, null);
        if (uVar == null) {
            return;
        }
        ArrayList arrayList = this.f134875m;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.f134877o;
        arrayList4.clear();
        ArrayList arrayList5 = this.f134876n;
        arrayList5.clear();
        ArrayList arrayList6 = this.f134878p;
        arrayList6.clear();
        List list = uVar.f233130e;
        if (list != null && list.size() == 0) {
            ContactDataItemList contactDataItemList = this.f134872g;
            if (contactDataItemList != null) {
                MvvmList.v(contactDataItemList, arrayList, false, 2, null);
            }
            ContactDataItemList contactDataItemList2 = this.f134872g;
            if (contactDataItemList2 != null) {
                contactDataItemList2.A = arrayList2;
            }
            ContactDataItemList contactDataItemList3 = this.f134872g;
            if (contactDataItemList3 != null) {
                contactDataItemList3.B = arrayList3;
            }
            x xVar = this.f134873h;
            if (xVar != null) {
                xVar.H0(uVar);
                return;
            }
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        HashMap map = new HashMap();
        ArrayList arrayList8 = new ArrayList();
        int iE = 0;
        for (w wVar : uVar.f233130e) {
            arrayList7.add(wVar.f233145e);
            arrayList8.add(wVar.f233145e);
            map.put(wVar.f233145e, wVar);
            if (arrayList7.size() > 300) {
                HashMap map2 = map;
                iE = e(arrayList7, arrayList2, uVar, iE, arrayList3, map2);
                arrayList8 = arrayList8;
                map = map2;
                arrayList7 = arrayList7;
            }
        }
        ArrayList arrayList9 = arrayList8;
        HashMap map3 = map;
        ArrayList arrayList10 = arrayList7;
        if (arrayList10.size() > 0) {
            e(arrayList10, arrayList2, uVar, iE, arrayList3, map3);
        }
        arrayList5.addAll(arrayList9);
        Iterator it = arrayList5.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!arrayList4.contains(str)) {
                arrayList6.add(((o3) n8.b().r()).n(str, true).k2());
                if (arrayList6.size() >= 2) {
                    break;
                }
            }
        }
        ContactDataItemList contactDataItemList4 = this.f134872g;
        if (contactDataItemList4 != null) {
            contactDataItemList4.A = arrayList2;
        }
        ContactDataItemList contactDataItemList5 = this.f134872g;
        if (contactDataItemList5 != null) {
            contactDataItemList5.B = arrayList3;
        }
        x xVar2 = this.f134873h;
        if (xVar2 != null) {
            xVar2.H0(uVar);
        }
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        ArrayList arrayList = this.f134875m;
        int size = arrayList.size();
        int i16 = request.f335199b;
        if (i16 < size) {
            int size2 = arrayList.size();
            int size3 = request.f335200c + i16;
            if (size2 > size3) {
                dVar.f335203b = true;
            } else {
                size3 = arrayList.size();
            }
            while (i16 < size3) {
                dVar.f335204c.add(arrayList.get(i16));
                i16++;
            }
        }
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    public final void d(String query) {
        kotlin.jvm.internal.o.g(query, "query");
        if (x8.K0(query)) {
            return;
        }
        HashSet hashSet = this.f134871f;
        if (hashSet != null) {
            hashSet.add(this.f134874i);
        }
        fs2.t tVar = new fs2.t();
        tVar.f233111c = query;
        tVar.f233115g = new int[]{131072, 131081};
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233118j = this.f134871f;
        tVar.f233121m = this;
        tVar.f233122n = this.f134870e;
        tVar.f233110b = 16;
        ((d0) ((z) n0.c(z.class))).ob(2, tVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int e(java.util.ArrayList r10, java.util.List r11, fs2.u r12, int r13, java.util.ArrayList r14, java.util.HashMap r15) {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            nt0.e r1 = nt0.n8.b()
            com.tencent.mm.storage.h7 r1 = r1.r()
            r2 = 0
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.Object[] r3 = r10.toArray(r3)
            java.lang.String[] r3 = (java.lang.String[]) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.tencent.mm.storage.o3 r1 = (com.tencent.mm.storage.o3) r1
            java.lang.String r5 = "@all.contact.android"
            r6 = 0
            android.database.Cursor r1 = r1.W(r3, r5, r6, r4)
            java.util.ArrayList r3 = r9.f134875m
            if (r1 == 0) goto L9a
            int r4 = r1.getCount()
            if (r4 <= 0) goto L9a
        L2e:
            boolean r4 = r1.moveToNext()
            if (r4 == 0) goto L97
            com.tencent.mm.storage.d3 r4 = new com.tencent.mm.storage.d3
            r4.<init>()
            r4.convertFrom(r1)
            com.tencent.mm.plugin.label.ui.searchContact.d r5 = new com.tencent.mm.plugin.label.ui.searchContact.d
            r5.<init>(r13)
            r5.f134865m = r4
            java.lang.String r7 = r4.h1()
            java.lang.Object r7 = r15.get(r7)
            fs2.w r7 = (fs2.w) r7
            r5.f134860e = r7
            java.lang.String r7 = r9.f134869d
            r5.f134866n = r7
            if (r12 == 0) goto L58
            fs2.q r7 = r12.f233129d
            goto L59
        L58:
            r7 = r6
        L59:
            r5.f134867o = r7
            com.tencent.mm.storage.d3 r7 = r5.f134865m
            if (r7 == 0) goto L62
            r0.add(r7)
        L62:
            r3.add(r5)
            com.tencent.mm.plugin.label.ui.searchContact.ContactDataItemList r7 = r9.f134872g
            if (r7 == 0) goto L79
            java.util.List r7 = r7.A
            if (r7 == 0) goto L79
            java.lang.String r8 = r4.h1()
            boolean r7 = r7.contains(r8)
            r8 = 1
            if (r7 != r8) goto L79
            goto L7a
        L79:
            r8 = r2
        L7a:
            if (r8 == 0) goto L8b
            java.lang.String r7 = r4.h1()
            java.lang.String r8 = "getUsername(...)"
            kotlin.jvm.internal.o.f(r7, r8)
            r11.add(r7)
            r14.add(r5)
        L8b:
            int r13 = r13 + 1
            java.util.ArrayList r5 = r9.f134877o
            java.lang.String r4 = r4.h1()
            r5.add(r4)
            goto L2e
        L97:
            r1.close()
        L9a:
            com.tencent.mm.plugin.label.ui.searchContact.ContactDataItemList r11 = r9.f134872g
            if (r11 == 0) goto La2
            r12 = 2
            com.tencent.mm.plugin.mvvmlist.MvvmList.v(r11, r3, r2, r12, r6)
        La2:
            r10.clear()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.label.ui.searchContact.f.e(java.util.ArrayList, java.util.List, fs2.u, int, java.util.ArrayList, java.util.HashMap):int");
    }

    @Override // qb3.f
    public int getPriority() {
        return 1;
    }

    @Override // qb3.f
    public void onCreate() {
        this.f134875m.clear();
        d(this.f134869d);
    }
}
