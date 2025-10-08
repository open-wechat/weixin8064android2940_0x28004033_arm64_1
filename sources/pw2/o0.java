package pw2;

import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import com.tencent.mm.plugin.gamelife.ui.GameLifeEmptyCoverView;

/* loaded from: classes6.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLifeConversationUI f331318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f331319e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(GameLifeConversationUI gameLifeConversationUI, boolean z16) {
        super(0);
        this.f331318d = gameLifeConversationUI;
        this.f331319e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        GameLifeEmptyCoverView gameLifeEmptyCoverView = this.f331318d.f133540n;
        if (gameLifeEmptyCoverView != null) {
            gameLifeEmptyCoverView.setVisibility(this.f331319e ? 0 : 8);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("emptyCoverView");
        throw null;
    }
}
