package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class ux extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f128046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f128047e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux(t21.h hVar, qy qyVar) {
        super(0);
        this.f128046d = hVar;
        this.f128047e = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        t21.c cVar;
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "onLinkingDevice mrDevice:" + this.f128046d, null);
        t21.h hVar = this.f128046d;
        if (hVar != null && hVar.f360317a != null) {
            ArrayList arrayListF3 = this.f128047e.F3();
            t21.h hVar2 = this.f128046d;
            synchronized (arrayListF3) {
                int i17 = 0;
                i16 = -1;
                for (Object obj : arrayListF3) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    t21.h hVar3 = ((qw) obj).f127536a;
                    String str = (hVar3 == null || (cVar = hVar3.f360317a) == null) ? null : cVar.f360311i;
                    t21.c cVar2 = hVar2.f360317a;
                    if (com.tencent.mm.sdk.platformtools.x8.D0(str, cVar2 != null ? cVar2.f360311i : null)) {
                        i16 = i17;
                    }
                    i17 = i18;
                }
            }
            if (i16 != -1 && i16 > 0 && i16 < this.f128047e.F3().size()) {
                this.f128047e.E3().notifyItemChanged(i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
