package wt1;

import android.os.Handler;
import com.tencent.mm.autogen.events.EmojiFileCleanTaskEvent;

/* loaded from: classes10.dex */
public class a implements com.tencent.mm.app.r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.j1.b();
            if (rg0.m.s()) {
                return;
            }
            EmojiFileCleanTaskEvent emojiFileCleanTaskEvent = new EmojiFileCleanTaskEvent();
            emojiFileCleanTaskEvent.f51449g.f213813a = 0;
            emojiFileCleanTaskEvent.e();
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.j1.b();
            if (rg0.m.s()) {
                return;
            }
            EmojiFileCleanTaskEvent emojiFileCleanTaskEvent = new EmojiFileCleanTaskEvent();
            emojiFileCleanTaskEvent.f51449g.f213813a = 1;
            emojiFileCleanTaskEvent.e();
        }
    }
}
