package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplayPluginLayout f424116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FinderLiveReplayPluginLayout finderLiveReplayPluginLayout) {
        super(1);
        this.f424116d = finderLiveReplayPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l pair = (oh5.l) obj;
        kotlin.jvm.internal.o.g(pair, "pair");
        com.tencent.mm.plugin.finder.live.view.k0.Companion.getClass();
        ah0.v.L(com.tencent.mm.plugin.finder.live.view.k0.TAG, false, new c0(this.f424116d, pair), 2, null);
        return oh5.f0.f319900a;
    }
}
