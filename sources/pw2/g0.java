package pw2;

import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import com.tencent.mm.plugin.gamelife.ui.GameLifeLoadingCoverView;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLifeConversationUI f331283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(GameLifeConversationUI gameLifeConversationUI) {
        super(0);
        this.f331283d = gameLifeConversationUI;
    }

    @Override // di5.a
    public Object invoke() {
        GameLifeLoadingCoverView gameLifeLoadingCoverView = this.f331283d.f133539m;
        if (gameLifeLoadingCoverView != null) {
            gameLifeLoadingCoverView.setVisibility(8);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("loadingCoverView");
        throw null;
    }
}
