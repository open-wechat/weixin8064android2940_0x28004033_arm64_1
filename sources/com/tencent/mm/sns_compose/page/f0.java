package com.tencent.mm.sns_compose.page;

import j1.a2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f182975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lu4.g f182976e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(androidx.lifecycle.y yVar, lu4.g gVar) {
        super(1);
        this.f182975d = yVar;
        this.f182976e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        final lu4.g gVar = this.f182976e;
        androidx.lifecycle.v vVar = new androidx.lifecycle.v() { // from class: com.tencent.mm.sns_compose.page.ListItemsKt$VideoContent$1$observer$1
            @Override // androidx.lifecycle.v
            public final void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m event) {
                d74.d dVar;
                kotlin.jvm.internal.o.g(yVar, "<anonymous parameter 0>");
                kotlin.jvm.internal.o.g(event, "event");
                if (event != androidx.lifecycle.m.ON_START) {
                    androidx.lifecycle.m mVar = androidx.lifecycle.m.ON_PAUSE;
                    lu4.g gVar2 = gVar;
                    if (event == mVar) {
                        d74.d dVar2 = gVar2.f300777m;
                        if (dVar2 != null) {
                            dVar2.pause();
                            return;
                        }
                        return;
                    }
                    if (event != androidx.lifecycle.m.ON_DESTROY) {
                        if (event == androidx.lifecycle.m.ON_RESUME && gVar2.f300778n && (dVar = gVar2.f300777m) != null) {
                            dVar.start();
                            return;
                        }
                        return;
                    }
                    d74.d dVar3 = gVar2.f300777m;
                    if (dVar3 != null) {
                        dVar3.stop();
                    }
                    gVar2.f300777m = null;
                    List list = lu4.g.f300770p;
                    List list2 = lu4.g.f300770p;
                    kotlin.jvm.internal.o.f(list2, "access$getPlayerRecycler$cp(...)");
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        ((d74.d) it.next()).stop();
                    }
                    lu4.g.f300770p.clear();
                }
            }
        };
        androidx.lifecycle.y yVar = this.f182975d;
        yVar.getLifecycle().a(vVar);
        return new e0(yVar, vVar);
    }
}
