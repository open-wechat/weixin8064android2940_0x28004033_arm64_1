package com.tencent.mm.ui.chatting;

import android.os.Looper;
import com.tencent.mm.autogen.events.OnChattingUIActionEvent;
import dl.mm;

/* loaded from: classes7.dex */
public class g1 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseChattingUIFragment f188546d;

    public g1(BaseChattingUIFragment baseChattingUIFragment) {
        this.f188546d = baseChattingUIFragment;
    }

    @Override // nx4.m
    public void a() {
        BaseChattingUIFragment baseChattingUIFragment = this.f188546d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "[onExitEnd] activity:%s isPreLoaded:%b", baseChattingUIFragment.f186524e, Boolean.valueOf(baseChattingUIFragment.f186528i));
        baseChattingUIFragment.f186526g.G();
        baseChattingUIFragment.getClass();
        nx4.c cVar = baseChattingUIFragment.f186525f;
        cVar.f315261i = false;
        cVar.L(false);
        nx4.c cVar2 = baseChattingUIFragment.f186525f;
        cVar2.f315275w = false;
        cVar2.R(false);
        OnChattingUIActionEvent onChattingUIActionEvent = new OnChattingUIActionEvent();
        mm mmVar = onChattingUIActionEvent.f51913g;
        mmVar.f213595a = 1;
        mmVar.f213596b = baseChattingUIFragment.f186525f.v();
        mmVar.f213597c = baseChattingUIFragment.f186531o;
        onChattingUIActionEvent.b(Looper.getMainLooper());
    }
}
