package pw2;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;

/* loaded from: classes9.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLifeConversationUI f331297d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(GameLifeConversationUI gameLifeConversationUI) {
        super(0);
        this.f331297d = gameLifeConversationUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new LinearLayoutManager(this.f331297d);
    }
}
