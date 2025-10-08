package e32;

import android.widget.PopupWindow;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f218233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(PopupWindow.OnDismissListener onDismissListener) {
        super(0);
        this.f218233d = onDismissListener;
    }

    @Override // di5.a
    public Object invoke() {
        this.f218233d.onDismiss();
        return oh5.f0.f319900a;
    }
}
