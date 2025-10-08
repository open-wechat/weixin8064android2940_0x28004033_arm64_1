package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class l1 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseChattingUIFragment f189687d;

    public l1(BaseChattingUIFragment baseChattingUIFragment) {
        this.f189687d = baseChattingUIFragment;
    }

    @Override // nx4.m
    public void a() {
        BaseChattingUIFragment baseChattingUIFragment = this.f189687d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[doResume] activity:%s isPreLoaded:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i));
        baseChattingUIFragment.f186526g.w();
        baseChattingUIFragment.f186532p = System.currentTimeMillis();
        baseChattingUIFragment.f186525f.f315277y = false;
    }
}
