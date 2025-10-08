package com.tencent.mm.plugin.mv.ui.uic;

import java.util.ArrayList;
import wq4.k72;

/* loaded from: classes9.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142669d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(MusicMvMainUIC musicMvMainUIC) {
        super(1);
        this.f142669d = musicMvMainUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MusicMvMainUIC musicMvMainUIC = this.f142669d;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "ret delete mv finished", null);
        int i16 = musicMvMainUIC.f142167o;
        ArrayList arrayList = musicMvMainUIC.f142162g;
        if (i16 < arrayList.size()) {
            xa3.u mv5 = ((db3.e) arrayList.get(musicMvMainUIC.f142167o)).f209781d;
            kotlin.jvm.internal.o.g(mv5, "mv");
            mv5.f421981r = true;
            mv5.f421973j = null;
            mv5.f421972i = null;
            for (k72 k72Var : mv5.f421970g) {
                k72Var.set(3, "");
                k72Var.set(2, 0L);
                k72Var.set(5, 0);
                k72Var.set(6, 0);
            }
            mv5.f421974k = 0;
            mv5.f421975l = 0;
            mv5.f421976m = 0;
            mv5.f421977n = false;
            mv5.f421980q = null;
            mv5.f421983t = null;
            mv5.f421984u.clear();
            ((db3.e) arrayList.get(musicMvMainUIC.f142167o)).f209781d.f421981r = true;
            ca3.t.g().a().c(0);
            musicMvMainUIC.G3().notifyItemRangeChanged(musicMvMainUIC.f142167o, 1, "NetSceneDeleteFinderObject");
        }
        return oh5.f0.f319900a;
    }
}
