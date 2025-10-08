package com.tencent.mm.sdk.platformtools;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public final class j3 extends o {

    /* renamed from: f, reason: collision with root package name */
    public final String f182295f;

    /* renamed from: g, reason: collision with root package name */
    public final long f182296g;

    /* renamed from: h, reason: collision with root package name */
    public final String f182297h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(String name, long j16) {
        super(j16, 0, 2, null);
        kotlin.jvm.internal.o.g(name, "name");
        this.f182295f = "MMFileSlotManager";
        this.f182296g = 1000L;
        this.f182297h = name + '/' + j16 + '/';
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public void b(long j16, Object obj) {
        ArrayList arrayList;
        HashMap map;
        com.tencent.mm.vfs.r6 slot = (com.tencent.mm.vfs.r6) obj;
        kotlin.jvm.internal.o.g(slot, "slot");
        try {
            String[] strArrD = slot.D(new g3(j16));
            if (strArrD != null) {
                arrayList = new ArrayList(strArrD.length);
                for (String str : strArrD) {
                    arrayList.add(slot.t() + '/' + str);
                }
            } else {
                arrayList = null;
            }
            long j17 = this.f182296g;
            String str2 = List.class.getCanonicalName() + "_batch";
            synchronized (fa.f182084a) {
                map = fa.f182085b;
                kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) map.get(str2);
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                HashMap map2 = fa.f182086c;
                if (!map2.containsKey(str2)) {
                    map2.put(str2, new LinkedList());
                }
                Object obj2 = map2.get(str2);
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type java.util.LinkedList<T of com.tencent.mm.sdk.platformtools.MMBatchRunKt.batchRun$lambda$1$lambda$0>");
                ((LinkedList) obj2).add(arrayList);
            }
            map.put(str2, kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new i3(j17, str2, null, this), 2, null));
        } catch (Exception e16) {
            m2.n(this.f182295f, e16, "clearSlot", new Object[0]);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public boolean c(Object obj, String key) {
        com.tencent.mm.vfs.r6 slot = (com.tencent.mm.vfs.r6) obj;
        kotlin.jvm.internal.o.g(slot, "slot");
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(slot.t() + '/' + key);
        return r6Var.m() && r6Var.z() > 0;
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public String f() {
        return this.f182297h;
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public Object g(String slotKey, long j16) {
        kotlin.jvm.internal.o.g(slotKey, "slotKey");
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(m(slotKey, j16));
        r6Var.t();
        if (!r6Var.m()) {
            r6Var.H();
            r6Var.toString();
        }
        return r6Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public void j(String slotKey, long j16) {
        kotlin.jvm.internal.o.g(slotKey, "slotKey");
    }

    @Override // com.tencent.mm.sdk.platformtools.o
    public boolean l(String slotKey, long j16) {
        kotlin.jvm.internal.o.g(slotKey, "slotKey");
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(m(slotKey, j16));
        return r6Var.m() && r6Var.z() > 0;
    }

    public final String m(String str, long j16) {
        String string;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.e());
        sb6.append("mmslot/");
        sb6.append(str);
        sb6.append('/');
        if (j16 > 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(j16);
            sb7.append('/');
            string = sb7.toString();
        } else {
            string = "";
        }
        sb6.append(string);
        return sb6.toString();
    }
}
