package a75;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.view.popview.EmojiPopView;

/* loaded from: classes10.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f1496d;

    /* renamed from: e */
    public final /* synthetic */ View f1497e;

    public d(e eVar, View view) {
        this.f1496d = eVar;
        this.f1497e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f1496d;
        EmojiPopView emojiPopView = eVar.f1502h;
        if (emojiPopView != null) {
            if (emojiPopView != null) {
                emojiPopView.setVisibility(0);
            }
            EmojiPopView emojiPopView2 = eVar.f1502h;
            if (emojiPopView2 != null) {
                emojiPopView2.d(this.f1497e);
            }
            WindowManager windowManager = eVar.f1501g;
            EmojiPopView emojiPopView3 = eVar.f1502h;
            windowManager.updateViewLayout(emojiPopView3, emojiPopView3 != null ? emojiPopView3.getF200345n() : null);
        }
    }
}
