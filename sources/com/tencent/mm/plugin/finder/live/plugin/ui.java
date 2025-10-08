package com.tencent.mm.plugin.finder.live.plugin;

import java.util.ArrayList;
import java.util.Iterator;
import wq4.yj1;

/* loaded from: classes3.dex */
public final class ui extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f108556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rk f108557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(ArrayList arrayList, rk rkVar) {
        super(1);
        this.f108556d = arrayList;
        this.f108557e = rkVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        z52.h it = (z52.h) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = !this.f108556d.contains(it.field_rewardProductId);
        rk rkVar = this.f108557e;
        Iterator it5 = ((ArrayList) ((h62.t) rkVar.P0(h62.t.class)).C3()).iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            if (kotlin.jvm.internal.o.b(((yj1) next).f415274e, it.field_rewardProductId)) {
                break;
            }
        }
        boolean z17 = next != null;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "getCacheGiftList remove:" + it.field_rewardProductId + ", notExistInTab", null);
        }
        return Boolean.valueOf(z16 && !z17);
    }
}
