package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class o1 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseChattingUIFragment f189807d;

    public o1(BaseChattingUIFragment baseChattingUIFragment) {
        this.f189807d = baseChattingUIFragment;
    }

    @Override // nx4.m
    public void a() {
        BaseChattingUIFragment baseChattingUIFragment = this.f189807d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[doDestroy] activity:%s isPreLoaded:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i));
        if (baseChattingUIFragment.o0(16) && !baseChattingUIFragment.o0(8)) {
            throw new RuntimeException(String.format("[doDestroy] never doPause, activity:%s isPreLoaded:%b isForeground:%b isFinishing:%b isNeverCreate:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i), Boolean.valueOf(baseChattingUIFragment.f186525f.f315261i), Boolean.valueOf(baseChattingUIFragment.isFinishing()), Boolean.valueOf(baseChattingUIFragment.o0(2))));
        }
        nx4.c cVar = baseChattingUIFragment.f186525f;
        cVar.f315261i = false;
        cVar.L(false);
        nx4.c cVar2 = baseChattingUIFragment.f186525f;
        cVar2.f315275w = false;
        cVar2.R(false);
        baseChattingUIFragment.f186533q = 0;
    }
}
