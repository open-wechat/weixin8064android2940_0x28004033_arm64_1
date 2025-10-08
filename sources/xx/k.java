package xx;

import android.content.DialogInterface;
import com.tencent.mm.feature.ecs.gift.ui.EcsGiftSendThanksLogicUI;

/* loaded from: classes.dex */
public final class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EcsGiftSendThanksLogicUI f428150d;

    public k(EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI) {
        this.f428150d = ecsGiftSendThanksLogicUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        EcsGiftSendThanksLogicUI.F6(this.f428150d, false);
    }
}
