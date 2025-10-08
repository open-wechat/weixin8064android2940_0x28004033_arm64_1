package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class gb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderPostAtUI f121610d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(FinderPostAtUI finderPostAtUI) {
        super(1);
        this.f121610d = finderPostAtUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList linkedList = (LinkedList) obj;
        FinderPostAtUI finderPostAtUI = this.f121610d;
        com.tencent.mm.protobuf.g gVar = finderPostAtUI.f120991t;
        if (gVar != null) {
            return gVar;
        }
        if (linkedList == null) {
            return null;
        }
        ArrayList arrayList = finderPostAtUI.f120988q;
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList2.add(b32.d.h((FinderContact) it.next(), null, false, 3, null));
            }
            arrayList.addAll(arrayList2);
        }
        return oh5.f0.f319900a;
    }
}
