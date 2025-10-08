package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class n1 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseChattingUIFragment f189773d;

    public n1(BaseChattingUIFragment baseChattingUIFragment) {
        this.f189773d = baseChattingUIFragment;
    }

    @Override // nx4.m
    public void a() {
        BaseChattingUIFragment baseChattingUIFragment = this.f189773d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[doStop] activity:%s isPreLoaded:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i));
        baseChattingUIFragment.f186525f.f315277y = true;
    }
}
