package com.tencent.mm.storage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class i4 {

    /* renamed from: a */
    public int f183481a;

    /* renamed from: b */
    public final LinkedList f183482b = new LinkedList();

    public final boolean a() {
        StringBuilder sb6 = new StringBuilder("hasNew: ");
        sb6.append(this.f183481a);
        sb6.append(", ");
        LinkedList linkedList = this.f183482b;
        sb6.append(linkedList.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiDesignerProductList", sb6.toString(), null);
        int iI1 = (int) com.tencent.mm.sdk.platformtools.x8.i1();
        if ((linkedList instanceof Collection) && linkedList.isEmpty()) {
            return false;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (((long) ((uu4.a) it.next()).field_syncTime) > ((long) iI1) - 2592000) {
                return true;
            }
        }
        return false;
    }
}
