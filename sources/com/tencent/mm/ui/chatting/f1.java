package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class f1 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseChattingUIFragment f188517d;

    public f1(BaseChattingUIFragment baseChattingUIFragment) {
        this.f188517d = baseChattingUIFragment;
    }

    @Override // nx4.m
    public void a() {
        BaseChattingUIFragment baseChattingUIFragment = this.f188517d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[onExitBegin] activity:%s isPreLoaded:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i));
        baseChattingUIFragment.getClass();
        baseChattingUIFragment.f186525f.f315277y = true;
        baseChattingUIFragment.f186526g.H();
    }
}
