package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplayPluginLayout f424110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f424111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(FinderLiveReplayPluginLayout finderLiveReplayPluginLayout, oh5.l lVar) {
        super(0);
        this.f424110d = finderLiveReplayPluginLayout;
        this.f424111e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = (b0) this.f424110d.business(b0.class);
        oh5.l lVar = this.f424111e;
        b0Var.B3((LinkedList) lVar.f319907d, (LinkedList) lVar.f319908e);
        xi0.h.f423953a.b();
        return oh5.f0.f319900a;
    }
}
