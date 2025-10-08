package com.tencent.mm.chatroom.ui;

import android.graphics.Rect;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.ListIterator;

/* loaded from: classes12.dex */
public class wb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Collection f61609d;

    /* renamed from: e */
    public final /* synthetic */ bc f61610e;

    public wb(bc bcVar, Collection collection) {
        this.f61610e = bcVar;
        this.f61609d = collection;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        ArrayList arrayList;
        int i17;
        bc bcVar = this.f61610e;
        bc.a(bcVar);
        ArrayList arrayList2 = new ArrayList(this.f61609d);
        if (!arrayList2.isEmpty()) {
            int i18 = bc.f61132l1;
            int i19 = bcVar.H;
            int i26 = bcVar.f61138d;
            int i27 = bcVar.A;
            int i28 = (i19 - (i26 * 2)) / (i27 * 2);
            int i29 = bcVar.C;
            int i36 = bcVar.f61157z;
            if (i29 < i36) {
                i29 += i27;
            }
            int i37 = i29 - i36;
            ListIterator listIterator = arrayList2.listIterator();
            while (listIterator.hasNext()) {
                if (((km.a) listIterator.next()).f291345c != bcVar.D) {
                    listIterator.remove();
                }
            }
            Collections.sort(arrayList2, new xb(bcVar));
            int i38 = 1;
            int i39 = 1;
            int i46 = 0;
            while (i38 <= bcVar.B && i46 < arrayList2.size() && (i38 <= (i16 = bcVar.f61156y) || -1 == i16)) {
                int i47 = (i37 * 2 * i28) + i26;
                if (((km.a) arrayList2.get(i46)).f291344b == i38) {
                    arrayList = arrayList2;
                    i17 = i28;
                    ((HashMap) bcVar.W).put(Integer.valueOf(i39), new Pair((km.a) arrayList2.get(i46), new Rect(i47, i18, i47 + (i28 * 2), bcVar.F + i18)));
                    i46++;
                    i39++;
                } else {
                    arrayList = arrayList2;
                    i17 = i28;
                }
                i37++;
                if (i37 == i27) {
                    i18 += bcVar.F;
                    i37 = 0;
                }
                i38++;
                i28 = i17;
                arrayList2 = arrayList;
            }
        }
        bcVar.invalidate();
    }
}
