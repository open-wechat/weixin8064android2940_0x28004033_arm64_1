package ck2;

import com.tencent.mm.plugin.finder.replay.shopping.FinderLiveShoppingReplayPluginLayout;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;
import xj2.k2;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingReplayPluginLayout f24588d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout) {
        super(0);
        this.f24588d = finderLiveShoppingReplayPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return new k2(new WeakReference(this.f24588d));
    }
}
