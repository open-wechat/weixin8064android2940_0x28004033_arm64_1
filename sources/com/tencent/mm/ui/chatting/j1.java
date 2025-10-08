package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class j1 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseChattingUIFragment f189640d;

    public j1(BaseChattingUIFragment baseChattingUIFragment) {
        this.f189640d = baseChattingUIFragment;
    }

    @Override // nx4.m
    public void a() {
        BaseChattingUIFragment baseChattingUIFragment = this.f189640d;
        nx4.c cVar = baseChattingUIFragment.f186525f;
        cVar.f315261i = true;
        cVar.L(true);
        nx4.c cVar2 = baseChattingUIFragment.f186525f;
        cVar2.f315275w = false;
        cVar2.R(false);
        baseChattingUIFragment.f186525f.f315277y = false;
        baseChattingUIFragment.f186526g.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[doCreate] activity:%s isPreLoaded:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i));
    }
}
