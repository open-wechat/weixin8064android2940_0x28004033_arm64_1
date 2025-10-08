package tg3;

import com.tencent.mm.plugin.pwdgroup.ui.widget.MMKeyBoardView;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMKeyBoardView f364349d;

    public c(MMKeyBoardView mMKeyBoardView) {
        this.f364349d = mMKeyBoardView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f364349d.requestLayout();
    }
}
