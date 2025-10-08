package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class xx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f128337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f128338e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx(t21.h hVar, qy qyVar) {
        super(0);
        this.f128337d = hVar;
        this.f128338e = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        t21.c cVar;
        t21.h hVar = this.f128337d;
        if (hVar != null && hVar.f360317a != null) {
            qy qyVar = this.f128338e;
            if (qyVar.H != 3) {
                ArrayList arrayListF3 = qyVar.F3();
                t21.h hVar2 = this.f128337d;
                synchronized (arrayListF3) {
                    int i17 = 0;
                    i16 = -1;
                    for (Object obj : arrayListF3) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        qw qwVar = (qw) obj;
                        t21.h hVar3 = qwVar.f127536a;
                        String str = (hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i;
                        t21.c cVar2 = hVar2.f360317a;
                        if (com.tencent.mm.sdk.platformtools.x8.D0(str, cVar2 != null ? cVar2.f360311i : null)) {
                            qwVar.f127536a = hVar2;
                            i16 = i17;
                        }
                        i17 = i18;
                    }
                }
                this.f128338e.L3(2);
                if (i16 != -1 && i16 > 0 && i16 < this.f128338e.F3().size()) {
                    this.f128338e.E3().notifyItemChanged(i16);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
