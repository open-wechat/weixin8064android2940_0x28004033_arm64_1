package ku1;

import android.widget.TextView;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3TabView;
import com.tencent.mm.ui.tools.tb;

/* loaded from: classes9.dex */
public final class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextView f294117d;

    /* renamed from: e */
    public final /* synthetic */ String f294118e;

    /* renamed from: f */
    public final /* synthetic */ EmojiStoreV3TabView f294119f;

    public q0(TextView textView, String str, EmojiStoreV3TabView emojiStoreV3TabView) {
        this.f294117d = textView;
        this.f294118e = str;
        this.f294119f = emojiStoreV3TabView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f294117d;
        String str = this.f294118e;
        textView.setText(str);
        EmojiStoreV3TabView emojiStoreV3TabView = this.f294119f;
        textView.setBackgroundResource(tb.b(emojiStoreV3TabView.getContext(), Integer.parseInt(str)));
        emojiStoreV3TabView.getUnread();
        dw4.b.f216875a.d(emojiStoreV3TabView, emojiStoreV3TabView.getText(), emojiStoreV3TabView.getUnread(), 0);
    }
}
