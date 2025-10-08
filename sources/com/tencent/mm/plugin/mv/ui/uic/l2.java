package com.tencent.mm.plugin.mv.ui.uic;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142453e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(MusicMvMainUIC musicMvMainUIC, int i16) {
        super(1);
        this.f142452d = musicMvMainUIC;
        this.f142453e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MusicMvMainUIC musicMvMainUIC = this.f142452d;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "requestSnapshot finished", null);
        ArrayList arrayList = musicMvMainUIC.f142162g;
        int i16 = this.f142453e;
        ((db3.e) arrayList.get(i16)).f209781d.getClass();
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new k2(musicMvMainUIC, i16, null), 2, null);
        musicMvMainUIC.G3().notifyItemChanged(i16, MusicMvMainUIC.f142158J);
        return oh5.f0.f319900a;
    }
}
