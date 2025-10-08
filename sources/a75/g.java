package a75;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.view.popview.EmojiPopView;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiPopView f1505d;

    public g(EmojiPopView emojiPopView) {
        this.f1505d = emojiPopView;
    }

    @Override // java.lang.Runnable
    public void run() {
        EmojiPopView emojiPopView = this.f1505d;
        if (emojiPopView.f200339z != null) {
            return;
        }
        emojiPopView.f200339z = r3.g(emojiPopView.getContext(), emojiPopView.getContext().getString(R.string.c0d), true, 0, new f(this));
    }
}
