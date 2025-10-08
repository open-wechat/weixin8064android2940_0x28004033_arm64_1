package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class rx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f127704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f127705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx(t21.h hVar, qy qyVar) {
        super(0);
        this.f127704d = hVar;
        this.f127705e = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj;
        t21.c cVar;
        t21.h hVar = this.f127704d;
        if (hVar != null && hVar.f360317a != null) {
            qy qyVar = this.f127705e;
            if (qyVar.H != 3) {
                ArrayList arrayListF3 = qyVar.F3();
                t21.h hVar2 = this.f127704d;
                synchronized (arrayListF3) {
                    Iterator it = arrayListF3.iterator();
                    while (true) {
                        obj = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        t21.h hVar3 = ((qw) next).f127536a;
                        String str = (hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i;
                        t21.c cVar2 = hVar2.f360317a;
                        if (com.tencent.mm.sdk.platformtools.x8.D0(str, cVar2 != null ? cVar2.f360311i : null)) {
                            obj = next;
                            break;
                        }
                    }
                }
                qw qwVar = (qw) obj;
                this.f127705e.L3(2);
                if (qwVar == null) {
                    this.f127705e.F3().add(new qw(this.f127704d));
                    this.f127705e.E3().notifyItemInserted(this.f127705e.F3().size() - 1);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
