package e21;

import android.view.View;
import android.view.ViewParent;
import com.tencent.mm.plugin.appbrand.canvas.widget.MCanvasView;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MCanvasView f218011d;

    public d(MCanvasView mCanvasView) {
        this.f218011d = mCanvasView;
    }

    @Override // java.lang.Runnable
    public void run() {
        MCanvasView mCanvasView = this.f218011d;
        ViewParent parent = mCanvasView.getParent();
        do {
            ((View) parent).forceLayout();
            parent = parent.getParent();
        } while (parent instanceof View);
        if (parent != null) {
            parent.requestLayout();
            mCanvasView.invalidate();
        }
    }
}
