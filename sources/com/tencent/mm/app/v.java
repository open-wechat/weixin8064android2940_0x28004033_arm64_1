package com.tencent.mm.app;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f51218a = new LinkedList();

    public v(String str, l lVar) {
        a(str, lVar);
    }

    public boolean a(String str, l lVar) {
        String str2 = str + "#" + lVar;
        LinkedList linkedList = this.f51218a;
        if (linkedList.contains(str2)) {
            return false;
        }
        l lVar2 = l.RESUMED;
        if (lVar == lVar2) {
            linkedList.add(str2);
            return true;
        }
        if (lVar != l.PAUSED) {
            return true;
        }
        linkedList.remove(str + "#" + lVar2);
        return true;
    }
}
