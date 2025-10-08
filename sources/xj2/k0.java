package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplayPluginLayout f424158d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(FinderLiveReplayPluginLayout finderLiveReplayPluginLayout) {
        super(0);
        this.f424158d = finderLiveReplayPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return new yj2.z0(new WeakReference(this.f424158d));
    }
}
