package w0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes12.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f387871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(View view) {
        super(0);
        this.f387871d = view;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        ViewParent parent = this.f387871d.getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                z16 = true;
                break;
            }
            parent = viewGroup.getParent();
        }
        z16 = false;
        return Boolean.valueOf(z16);
    }
}
