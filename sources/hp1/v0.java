package hp1;

import android.view.ViewGroup;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes6.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264108d;

    public v0(CollectMainUI collectMainUI) {
        this.f264108d = collectMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CollectMainUI collectMainUI = this.f264108d;
        int iB = is4.a.b(collectMainUI.getContext(), 37);
        ViewGroup.LayoutParams layoutParams = collectMainUI.Y.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iB;
            collectMainUI.Y.setLayoutParams(layoutParams);
            collectMainUI.Y.requestLayout();
        }
    }
}
