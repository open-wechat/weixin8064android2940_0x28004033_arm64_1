package xx;

import com.tencent.mm.feature.ecs.gift.ui.EcsGiftSendThanksLogicUI;
import com.tencent.mm.ui.widget.dialog.e2;
import kotlin.jvm.internal.c0;

/* loaded from: classes.dex */
public final class n implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EcsGiftSendThanksLogicUI f428154a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f428155b;

    public n(EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI, c0 c0Var) {
        this.f428154a = ecsGiftSendThanksLogicUI;
        this.f428155b = c0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        EcsGiftSendThanksLogicUI.F6(this.f428154a, this.f428155b.f292771d);
    }
}
