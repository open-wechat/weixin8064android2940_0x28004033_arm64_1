package ov2;

import com.tencent.mm.plugin.game.luggage.api.GameAtSomeoneConfig;
import com.tencent.mm.plugin.game.luggage.ui.circle.AtSomeoneView;

/* loaded from: classes9.dex */
public final class c implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameAtSomeoneConfig f322615a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f322616b;

    public c(GameAtSomeoneConfig gameAtSomeoneConfig, kotlin.jvm.internal.h0 h0Var) {
        this.f322615a = gameAtSomeoneConfig;
        this.f322616b = h0Var;
    }

    public final void a(boolean z16) {
        GameAtSomeoneConfig gameAtSomeoneConfig;
        String str;
        if (!z16 || (str = (gameAtSomeoneConfig = this.f322615a).f131099d) == null || kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        ((AtSomeoneView) this.f322616b.f292782d).l1(gameAtSomeoneConfig.f131099d);
    }
}
