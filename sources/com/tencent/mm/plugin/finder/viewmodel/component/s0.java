package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.jo0;
import wq4.lo0;

/* loaded from: classes2.dex */
public abstract class s0 {
    public static final y a(com.tencent.mm.modelbase.f fVar) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        com.tencent.mm.protobuf.f resp = fVar.f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        y yVar = new y(i16, i17, str, (lo0) resp);
        yVar.setHasMore(((lo0) fVar.f66523d).getInteger(2) != 0);
        yVar.setLastBuffer(((lo0) fVar.f66523d).getByteString(3));
        LinkedList list = ((lo0) fVar.f66523d).getList(1);
        if (list != null) {
            ArrayList<jo0> arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!(((FinderContact) ((jo0) obj).getCustom(0)) == null)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(ph5.d0.q(arrayList2, 10));
            for (jo0 jo0Var : arrayList2) {
                FinderContact finderContact = (FinderContact) jo0Var.getCustom(0);
                kotlin.jvm.internal.o.d(finderContact);
                String string = jo0Var.getString(2);
                if (string == null) {
                    string = "";
                }
                LinkedList list2 = jo0Var.getList(1);
                kotlin.jvm.internal.o.f(list2, "getObject(...)");
                arrayList.add(new x(finderContact, string, list2));
            }
        } else {
            arrayList = null;
        }
        yVar.setIncrementList(arrayList);
        return yVar;
    }
}
