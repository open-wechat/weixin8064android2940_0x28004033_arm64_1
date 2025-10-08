package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class p1 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseChattingUIFragment f189827d;

    public p1(BaseChattingUIFragment baseChattingUIFragment) {
        this.f189827d = baseChattingUIFragment;
    }

    @Override // nx4.m
    public void a() {
        BaseChattingUIFragment baseChattingUIFragment = this.f189827d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[onEnterBegin] activity:%s isPreLoaded:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i));
        baseChattingUIFragment.getClass();
        nx4.c cVar = baseChattingUIFragment.f186525f;
        cVar.f315261i = true;
        cVar.L(true);
        nx4.c cVar2 = baseChattingUIFragment.f186525f;
        cVar2.f315275w = false;
        cVar2.R(false);
        baseChattingUIFragment.f186526g.y();
        baseChattingUIFragment.f186531o = 0L;
    }
}
