package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p7 implements kt4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f95652d;

    public p7(q7 q7Var) {
        this.f95652d = q7Var;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        kt4.c event = (kt4.c) obj;
        kotlin.jvm.internal.o.g(event, "event");
        a02.a aVar = (a02.a) event.f294028d;
        if (aVar != null) {
            kt4.b bVar = kt4.b.f294022e;
            kt4.b bVar2 = event.f294025a;
            boolean zB = kotlin.jvm.internal.o.b(bVar2, bVar);
            q7 q7Var = this.f95652d;
            if (zB) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[favTagStorageListener] fav tag remove", null);
                p8 p8Var = q7Var.f95688o;
                if (p8Var != null) {
                    String field_name = aVar.field_name;
                    kotlin.jvm.internal.o.f(field_name, "field_name");
                    kotlinx.coroutines.l.d(p8Var.f95655f, null, null, new k8(p8Var, field_name, null), 3, null);
                }
            }
            if (kotlin.jvm.internal.o.b(bVar2, kt4.b.f294020c)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[favTagStorageListener] fav tag insert", null);
                ArrayList arrayList = new ArrayList();
                arrayList.add(aVar);
                p8 p8Var2 = q7Var.f95688o;
                if (p8Var2 != null) {
                    s65.a1.f(new x7(arrayList, p8Var2));
                }
            }
            if (kotlin.jvm.internal.o.b(bVar2, kt4.b.f294021d)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[favTagStorageListener] fav tag update", null);
                p8 p8Var3 = q7Var.f95688o;
                if (p8Var3 != null) {
                    s65.a1.f(new o8(p8Var3, aVar));
                }
            }
        }
    }
}
