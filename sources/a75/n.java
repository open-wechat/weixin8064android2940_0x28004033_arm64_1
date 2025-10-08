package a75;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.view.popview.EmojiPopView;

/* loaded from: classes10.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f1511d;

    /* renamed from: e */
    public final /* synthetic */ View f1512e;

    public n(o oVar, View view) {
        this.f1511d = oVar;
        this.f1512e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f1511d;
        EmojiPopView emojiPopView = oVar.f1517h;
        if (emojiPopView != null) {
            if (emojiPopView != null) {
                emojiPopView.setVisibility(0);
            }
            EmojiPopView emojiPopView2 = oVar.f1517h;
            if (emojiPopView2 != null) {
                emojiPopView2.d(this.f1512e);
            }
            WindowManager windowManager = oVar.f1516g;
            EmojiPopView emojiPopView3 = oVar.f1517h;
            windowManager.updateViewLayout(emojiPopView3, emojiPopView3 != null ? emojiPopView3.getF200345n() : null);
        }
    }
}
