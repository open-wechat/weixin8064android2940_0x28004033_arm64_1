package pw2;

import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import s65.o3;
import s65.q3;

/* loaded from: classes9.dex */
public final class m0 extends o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameLifeConversationUI f331308a;

    public m0(GameLifeConversationUI gameLifeConversationUI) {
        this.f331308a = gameLifeConversationUI;
    }

    @Override // s65.o3
    public void b(int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        f0 f0Var = this.f331308a.f133536g;
        iw2.o.f274810a.c(f0Var.f331273b.v(), 10, new e0(f0Var));
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        int i16 = GameLifeConversationUI.f133534p;
        GameLifeConversationUI gameLifeConversationUI = this.f331308a;
        gameLifeConversationUI.K6().f284447e.setEnableLoadMore(gameLifeConversationUI.f133538i);
    }
}
