package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.dc2;
import wq4.hm2;

/* loaded from: classes2.dex */
public final class v30 {

    /* renamed from: a, reason: collision with root package name */
    public final dc2 f120537a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f120538b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f120539c;

    public v30(dc2 section) {
        List arrayList;
        kotlin.jvm.internal.o.g(section, "section");
        this.f120537a = section;
        LinkedList linkedList = new LinkedList();
        this.f120538b = linkedList;
        LinkedList list = section.getList(1);
        if (list != null) {
            ArrayList<FinderObject> arrayList2 = new ArrayList();
            for (Object obj : list) {
                FinderObject finderObject = (FinderObject) obj;
                if ((finderObject != null ? finderObject.getObjectDesc() : null) != null) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList();
            for (FinderObject finderObject2 : arrayList2) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject2);
                arrayList.add(dl2.t.f214868a.p(o30Var.a(finderObject2, 1)));
            }
        } else {
            arrayList = ph5.p0.f327427d;
        }
        linkedList.addAll(arrayList);
        this.f120539c = oh5.h.a(new u30(this));
    }

    public final int a() {
        return c().getInteger(4);
    }

    public final String b() {
        String string = c().getString(1);
        return string == null ? "" : string;
    }

    public final hm2 c() {
        hm2 hm2Var = (hm2) this.f120537a.getCustom(0);
        if (hm2Var != null) {
            return hm2Var;
        }
        hm2 hm2Var2 = new hm2();
        hm2Var2.set(0, "");
        hm2Var2.set(1, "");
        hm2Var2.set(2, "");
        hm2Var2.set(3, 0);
        hm2Var2.set(4, 0);
        hm2Var2.set(5, "");
        hm2Var2.set(6, "");
        hm2Var2.set(7, "");
        hm2Var2.set(8, 0);
        return hm2Var2;
    }

    public final String d() {
        String string = c().getString(0);
        return string == null ? "" : string;
    }
}
