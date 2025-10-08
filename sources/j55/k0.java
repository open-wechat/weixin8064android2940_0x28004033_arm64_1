package j55;

import android.view.GestureDetector;
import com.tencent.mm.ui.widget.cropview.TouchEventLayout;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TouchEventLayout f277381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(TouchEventLayout touchEventLayout) {
        super(0);
        this.f277381d = touchEventLayout;
    }

    @Override // di5.a
    public Object invoke() {
        TouchEventLayout touchEventLayout = this.f277381d;
        return new GestureDetector(touchEventLayout.getContext(), touchEventLayout);
    }
}
