package c53;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class d extends n43.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l43.p apiCenter) {
        super(apiCenter, "MediaGallery.VideoBottomBarLayer");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
    }

    @Override // l43.e, l43.l
    public void B() {
        this.f295707n = true;
        K("onSelected", new Object[0]);
        V();
    }

    @Override // l43.e
    public View E(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_3, (ViewGroup) null);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.b0y);
        kotlin.jvm.internal.o.f(frameLayout, "getBtnMore(...)");
        n43.d.O(this, frameLayout, null, new a(this), 1, null);
        FrameLayout frameLayout2 = (FrameLayout) viewInflate.findViewById(R.id.f40204si3);
        kotlin.jvm.internal.o.f(frameLayout2, "getBtnSave(...)");
        n43.d.O(this, frameLayout2, null, new b(this), 1, null);
        FrameLayout frameLayout3 = (FrameLayout) viewInflate.findViewById(R.id.f40207si5);
        kotlin.jvm.internal.o.f(frameLayout3, "getBtnShare(...)");
        n43.d.O(this, frameLayout3, null, new c(this), 1, null);
        kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    @Override // l43.l
    public void onResume() {
        V();
    }

    @Override // n43.g, l43.e, l43.l
    public void s(View parentView) throws Resources.NotFoundException, ClassNotFoundException {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        super.s(parentView);
    }
}
