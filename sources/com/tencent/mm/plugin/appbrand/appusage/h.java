package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.pointers.PInt;
import java.util.ArrayList;
import java.util.List;
import wq4.h06;
import wq4.i06;

/* loaded from: classes8.dex */
public final class h implements androidx.recyclerview.widget.o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PInt f72036a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f72037b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f72038c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f72039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f72040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f72041f;

    public h(PInt pInt, List list, List list2, f fVar, l lVar, ArrayList arrayList) {
        this.f72036a = pInt;
        this.f72037b = list;
        this.f72038c = list2;
        this.f72039d = fVar;
        this.f72040e = lVar;
        this.f72041f = arrayList;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        LocalUsageInfo localUsageInfo;
        this.f72036a.value += i17;
        StringBuilder sb6 = new StringBuilder("applyDiff, onInserted position=");
        sb6.append(i16);
        sb6.append(" count=");
        sb6.append(i17);
        sb6.append("  oldList.size=");
        List<LocalUsageInfo> list = this.f72037b;
        sb6.append(list.size());
        sb6.append("  newList.size=");
        List<LocalUsageInfo> list2 = this.f72038c;
        sb6.append(list2.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", sb6.toString(), null);
        int i18 = i17 + i16;
        if (i18 == list2.size()) {
            localUsageInfo = null;
        } else {
            try {
                localUsageInfo = (LocalUsageInfo) list2.get(i18);
            } catch (IndexOutOfBoundsException e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "print old list:" + list.size(), null);
                for (LocalUsageInfo localUsageInfo2 : list) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", localUsageInfo2.f71958h + ':' + localUsageInfo2.f71956f, null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "print new list:" + list2.size(), null);
                for (LocalUsageInfo localUsageInfo3 : list2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", localUsageInfo3.f71958h + ':' + localUsageInfo3.f71956f, null);
                }
                throw e16;
            }
        }
        int i19 = i18 - 1;
        if (i16 > i19) {
            return;
        }
        while (true) {
            LocalUsageInfo localUsageInfo4 = (LocalUsageInfo) list2.get(i16);
            LocalUsageInfo localUsageInfo5 = i16 == 0 ? null : (LocalUsageInfo) list2.get(i16 - 1);
            f fVar = this.f72039d;
            if (fVar != null) {
                fVar.b(localUsageInfo4);
            }
            l lVar = this.f72040e;
            h06 h06VarAa = l.aa(lVar, localUsageInfo4);
            kotlin.jvm.internal.o.d(h06VarAa);
            h06 h06VarAa2 = l.aa(lVar, localUsageInfo5);
            h06 h06VarAa3 = l.aa(lVar, localUsageInfo);
            i06 i06Var = new i06();
            i06Var.f401223d = h06VarAa;
            i06Var.f401227h = 1;
            i06Var.f401224e = h06VarAa2;
            i06Var.f401225f = h06VarAa3;
            lVar.fa(i06Var, l3.f72096e);
            if (i16 == i19) {
                return;
            } else {
                i16++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        this.f72036a.value += i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "applyDiff, onRemoved position=" + i16 + " count=" + i17, null);
        int i18 = i17 + i16 + (-1);
        if (i16 > i18) {
            return;
        }
        int i19 = i16;
        while (true) {
            LocalUsageInfo localUsageInfo = (LocalUsageInfo) this.f72041f.remove(i16);
            f fVar = this.f72039d;
            if (fVar != null) {
                kotlin.jvm.internal.o.d(localUsageInfo);
                fVar.a(localUsageInfo);
            }
            l lVar = this.f72040e;
            h06 h06VarAa = l.aa(lVar, localUsageInfo);
            kotlin.jvm.internal.o.d(h06VarAa);
            i06 i06Var = new i06();
            i06Var.f401223d = h06VarAa;
            i06Var.f401227h = 2;
            i06Var.f401224e = null;
            i06Var.f401225f = null;
            lVar.fa(i06Var, l3.f72096e);
            if (i19 == i18) {
                return;
            } else {
                i19++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        this.f72036a.value++;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "applyDiff, onMoved from " + i16 + " to " + i17, null);
        ArrayList arrayList = this.f72041f;
        arrayList.add(i17, (LocalUsageInfo) arrayList.remove(i16));
        Object obj = arrayList.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        LocalUsageInfo localUsageInfo = (LocalUsageInfo) obj;
        LocalUsageInfo localUsageInfo2 = i17 == 0 ? null : (LocalUsageInfo) arrayList.get(i17 - 1);
        int i18 = i17 + 1;
        LocalUsageInfo localUsageInfo3 = i18 != arrayList.size() ? (LocalUsageInfo) arrayList.get(i18) : null;
        l lVar = this.f72040e;
        h06 h06VarAa = l.aa(lVar, localUsageInfo);
        kotlin.jvm.internal.o.d(h06VarAa);
        h06 h06VarAa2 = l.aa(lVar, localUsageInfo2);
        h06 h06VarAa3 = l.aa(lVar, localUsageInfo3);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        i06 i06Var = new i06();
        i06Var.f401223d = h06VarAa;
        i06Var.f401227h = 3;
        i06Var.f401224e = h06VarAa2;
        i06Var.f401225f = h06VarAa3;
        lVar.fa(i06Var, l3.f72096e);
    }
}
