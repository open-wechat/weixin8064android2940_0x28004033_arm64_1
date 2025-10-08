package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class m1 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseChattingUIFragment f189717d;

    public m1(BaseChattingUIFragment baseChattingUIFragment) {
        this.f189717d = baseChattingUIFragment;
    }

    @Override // nx4.m
    public void a() {
        BaseChattingUIFragment baseChattingUIFragment = this.f189717d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[doPause] activity:%s isPreLoaded:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i));
        baseChattingUIFragment.f186526g.x();
        baseChattingUIFragment.f186531o += System.currentTimeMillis() - baseChattingUIFragment.f186532p;
        baseChattingUIFragment.f186525f.f315277y = true;
    }
}
