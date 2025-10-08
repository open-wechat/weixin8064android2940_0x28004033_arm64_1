package com.tencent.mm.mj_template.sns.compose.widget;

import com.tencent.maas.model.MJTemplateInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.gm6;

/* loaded from: classes6.dex */
public final class l7 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f65961a;

    /* renamed from: b, reason: collision with root package name */
    public final List f65962b;

    /* renamed from: c, reason: collision with root package name */
    public final List f65963c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f65964d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f65965e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f65966f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f65967g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f65968h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f65969i;

    /* renamed from: j, reason: collision with root package name */
    public di5.l f65970j;

    /* renamed from: k, reason: collision with root package name */
    public di5.p f65971k;

    /* renamed from: l, reason: collision with root package name */
    public ls0.d f65972l;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f65973m;

    /* renamed from: n, reason: collision with root package name */
    public final j1.u2 f65974n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f65975o;

    /* renamed from: p, reason: collision with root package name */
    public final List f65976p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f65977q;

    /* renamed from: r, reason: collision with root package name */
    public l5 f65978r;

    /* renamed from: s, reason: collision with root package name */
    public a7 f65979s;

    /* renamed from: t, reason: collision with root package name */
    public final int f65980t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f65981u;

    /* renamed from: v, reason: collision with root package name */
    public final HashSet f65982v;

    public l7(kotlinx.coroutines.x0 asyncJobScope, List defaultTemplateList, List topTemplate, boolean z16, boolean z17, boolean z18, boolean z19, int i16, kotlin.jvm.internal.i iVar) {
        int i17 = i16 & 4;
        ph5.p0 p0Var = ph5.p0.f327427d;
        topTemplate = i17 != 0 ? p0Var : topTemplate;
        z16 = (i16 & 8) != 0 ? true : z16;
        z17 = (i16 & 16) != 0 ? true : z17;
        z18 = (i16 & 32) != 0 ? false : z18;
        z19 = (i16 & 64) != 0 ? false : z19;
        kotlin.jvm.internal.o.g(asyncJobScope, "asyncJobScope");
        kotlin.jvm.internal.o.g(defaultTemplateList, "defaultTemplateList");
        kotlin.jvm.internal.o.g(topTemplate, "topTemplate");
        this.f65961a = asyncJobScope;
        this.f65962b = defaultTemplateList;
        this.f65963c = topTemplate;
        this.f65964d = z16;
        this.f65965e = z17;
        this.f65966f = z18;
        this.f65967g = z19;
        this.f65968h = j7.f65913d;
        this.f65969i = i7.f65892d;
        this.f65970j = k7.f65929d;
        this.f65971k = new d7(null);
        this.f65973m = c7.f65807d;
        this.f65974n = j1.r4.c(p0Var, null, 2, null);
        this.f65975o = new LinkedList();
        this.f65976p = new ArrayList();
        this.f65980t = 3;
        if (!defaultTemplateList.isEmpty()) {
            g(null);
        }
        this.f65982v = new HashSet();
    }

    public final String a() {
        String str;
        l5 l5Var = this.f65978r;
        return (l5Var == null || (str = l5Var.f65955a) == null) ? "" : str;
    }

    public final List b() {
        return (List) this.f65974n.getValue();
    }

    public final void c(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        if (list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsTemplate.SnsTemplateListState", "empty template list", null);
        } else {
            this.f65977q = true;
        }
        List list2 = this.f65976p;
        list2.clear();
        list2.addAll(list);
        g(null);
    }

    public final void d(List list) {
        Object next;
        boolean z16;
        kotlin.jvm.internal.o.g(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MJTemplateInfo mJTemplateInfo = (MJTemplateInfo) obj;
            List list2 = this.f65962b;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z16 = false;
            } else {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.o.b(((gm6) it.next()).f400051d, mJTemplateInfo.getTemplateID())) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            if (!z16) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            MJTemplateInfo mJTemplateInfo2 = (MJTemplateInfo) it5.next();
            Iterator it6 = ((ArrayList) this.f65976p).iterator();
            while (true) {
                if (it6.hasNext()) {
                    next = it6.next();
                    if (kotlin.jvm.internal.o.b(((j5) next).f65955a, mJTemplateInfo2.getTemplateID())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            j5 j5VarB = (j5) next;
            if (j5VarB == null) {
                j5VarB = j5.f65901m.b(mJTemplateInfo2, j5.f65902n);
            }
            arrayList2.add(j5VarB);
        }
        c(arrayList2);
    }

    public final void e(String templateId) {
        Object next;
        kotlin.jvm.internal.o.g(templateId, "templateId");
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "updateCurSelectTemplate: " + templateId + ", curSelectedId: " + a(), null);
        Iterator it = b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((l5) next).f65955a, a())) {
                    break;
                }
            }
        }
        l5 l5Var = (l5) next;
        r rVar = l5Var != null ? l5Var.f65956b : null;
        if (rVar != null) {
            rVar.b(false);
        }
        Iterator it5 = b().iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (kotlin.jvm.internal.o.b(((l5) next2).f65955a, templateId)) {
                obj = next2;
                break;
            }
        }
        l5 l5Var2 = (l5) obj;
        if (l5Var2 != null) {
            l5Var2.f65956b.b(true);
            this.f65978r = l5Var2;
        }
    }

    public final void f(String templateId) {
        Object next;
        kotlin.jvm.internal.o.g(templateId, "templateId");
        Iterator it = b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((l5) next).f65956b.a()) {
                    break;
                }
            }
        }
        l5 l5Var = (l5) next;
        r rVar = l5Var != null ? l5Var.f65956b : null;
        if (rVar != null) {
            rVar.b(false);
        }
        e(templateId);
    }

    public final void g(xs0.a aVar) {
        String str;
        j5 j5VarC;
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "updateTemplateList", null);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder("updateTemplateList defaultTemplateList: ");
        List<gm6> list = this.f65962b;
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", sb6.toString(), null);
        arrayList.addAll(this.f65963c);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        for (gm6 gm6Var : list) {
            if (aVar == null || !kotlin.jvm.internal.o.b(gm6Var.f400051d, aVar.f427283a)) {
                j5VarC = j5.f65901m.c(gm6Var);
            } else {
                j5VarC = j5.f65901m.c(gm6Var);
                j5VarC.f65911l = aVar.f427284b;
            }
            arrayList2.add(j5VarC);
        }
        arrayList.addAll(arrayList2);
        if (this.f65977q) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "add homepage item", null);
            arrayList.addAll(this.f65976p);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "add loading item", null);
            for (int i16 = 0; i16 < this.f65980t; i16++) {
                arrayList.add(new k5());
            }
        }
        LinkedList linkedList = this.f65975o;
        if (!linkedList.isEmpty()) {
            arrayList.add(new e5());
            arrayList.addAll(linkedList);
        }
        if (this.f65965e) {
            arrayList.add(g5.f65863e);
        }
        if (this.f65964d) {
            arrayList.add(f5.f65851e);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(((l5) obj2).f65955a)) {
                arrayList3.add(obj2);
            }
        }
        this.f65974n.setValue(arrayList3);
        if (a().length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "updateTemplateList curSelectedItemId is null", null);
            Iterator it = b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((l5) next).f65957c) {
                    obj = next;
                    break;
                }
            }
            l5 l5Var = (l5) obj;
            if (l5Var == null || (str = l5Var.f65955a) == null) {
                return;
            }
            e(str);
        }
    }
}
