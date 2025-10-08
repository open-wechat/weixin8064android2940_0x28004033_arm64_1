package xw4;

import android.view.View;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;

/* loaded from: classes7.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f428125d;

    /* renamed from: e */
    public final /* synthetic */ BizChatroomInfoUI f428126e;

    public u0(BizChatroomInfoUI bizChatroomInfoUI, int i16) {
        this.f428126e = bizChatroomInfoUI;
        this.f428125d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        BizChatroomInfoUI bizChatroomInfoUI = this.f428126e;
        View viewX = ((com.tencent.mm.ui.base.preference.b) bizChatroomInfoUI.f186346f).x(this.f428125d, bizChatroomInfoUI.getListView());
        if (viewX != null) {
            h15.a.a(bizChatroomInfoUI.getContext(), viewX);
        }
    }
}
