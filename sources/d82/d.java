package d82;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ g f208986d;

    public d(g gVar) {
        this.f208986d = gVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver;
        g gVar = this.f208986d;
        FrameLayout frameLayout = gVar.f208983s;
        if (frameLayout != null && (viewTreeObserver = frameLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        m2.j(gVar.f13022e, "addCoverViewContainerToWindow onPreDraw", null);
        ViewGroup viewGroup = gVar.f13031q;
        if (viewGroup == null) {
            return true;
        }
        viewGroup.setVisibility(4);
        return true;
    }
}
