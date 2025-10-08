package n10;

import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes3.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i0 f308143d;

    public s(i0 i0Var) {
        this.f308143d = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatFooterPanel chatFooterPanel = this.f308143d.f308119g;
        if (chatFooterPanel == null) {
            return;
        }
        chatFooterPanel.setVisibility(8);
    }
}
