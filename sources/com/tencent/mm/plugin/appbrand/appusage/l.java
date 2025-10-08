package com.tencent.mm.plugin.appbrand.appusage;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.app.h9;
import java.util.LinkedList;
import java.util.List;
import wq4.h06;
import wq4.i06;
import wq4.p7;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes8.dex */
public final class l extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f72092d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f72093e = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new i(this), false);

    public static final h06 aa(l lVar, LocalUsageInfo localUsageInfo) {
        lVar.getClass();
        if (localUsageInfo == null) {
            return null;
        }
        h06 h06Var = new h06();
        h06Var.f400448d = localUsageInfo.f71954d;
        h06Var.f400449e = localUsageInfo.f71956f;
        return h06Var;
    }

    public static final void da(l lVar, List list) {
        lVar.getClass();
        if (list.isEmpty()) {
            return;
        }
        lVar.requireAccountInitialized();
        synchronized (lVar.f72092d) {
            lVar.requireAccountInitialized();
            lVar.f72092d.addAll(0, list);
        }
    }

    public final void fa(i06 op5, l3 reason) {
        kotlin.jvm.internal.o.g(op5, "op");
        kotlin.jvm.internal.o.g(reason, "reason");
        requireAccountInitialized();
        synchronized (this.f72092d) {
            requireAccountInitialized();
            this.f72092d.addLast(op5);
        }
        if (g.f72031a[reason.ordinal()] == 1) {
            this.f72093e.c(30000L, 30000L);
        } else {
            ga(reason);
        }
    }

    public final void ga(l3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "triggerRequest reason = " + reason.name(), null);
        this.f72093e.d();
        LinkedList linkedList = new LinkedList();
        requireAccountInitialized();
        synchronized (this.f72092d) {
            requireAccountInitialized();
            linkedList.addAll(this.f72092d);
            requireAccountInitialized();
            this.f72092d.clear();
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "run cgi reason=[" + reason.f72103d + "], queue_size=" + linkedList.size(), null);
            new m3(linkedList, reason.f72103d).j().H(new k(reason, this, linkedList));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "triggerRequest reason=[" + reason.f72103d + "], queue empty", null);
        if (reason == l3.f72098g) {
            t5.a(v5.f72193a, 2, 0, new j(), 2, null);
        } else if (reason == l3.f72099h) {
            t5.a(v5.f72193a, 2, 0, null, 6, null);
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        h9.aa().getClass();
        h9.Ra();
        byte[] bArrG0 = ((gc1.b) h9.Ma(gc1.b.class)).G0("AppBrandCollectionModifyQueue");
        if (bArrG0 != null) {
            if (bArrG0.length == 0) {
                return;
            }
            ((gc1.b) h9.Ma(gc1.b.class)).x0("AppBrandCollectionModifyQueue");
            try {
                p7 p7Var = new p7();
                p7Var.parseFrom(bArrG0);
                requireAccountInitialized();
                synchronized (this.f72092d) {
                    requireAccountInitialized();
                    this.f72092d.addAll(p7Var.f407158d);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCollectionModifyQueue[collection]", "deserializeFromDisk, read kv failed, e = " + e16, null);
            }
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        p7 p7Var = new p7();
        requireAccountInitialized();
        synchronized (this.f72092d) {
            LinkedList linkedList = p7Var.f407158d;
            requireAccountInitialized();
            linkedList.addAll(this.f72092d);
        }
        if (p7Var.f407158d.isEmpty()) {
            return;
        }
        try {
            ((gc1.b) h9.Ma(gc1.b.class)).O0("AppBrandCollectionModifyQueue", p7Var.toByteArray());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCollectionModifyQueue[collection]", "serializeToDisk, write kv failed, e = " + e16, null);
        }
    }
}
