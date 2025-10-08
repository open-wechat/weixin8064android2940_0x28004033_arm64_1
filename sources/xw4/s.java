package xw4;

import com.tencent.mm.ui.bizchat.BizChatFavUI;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatFavUI f428121d;

    public s(BizChatFavUI bizChatFavUI) {
        this.f428121d = bizChatFavUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f428121d.finish();
    }
}
