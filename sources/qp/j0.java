package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.vfs.w6;
import java.io.File;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338623d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        String str = pu4.i.f330809d + "preview/";
        boolean zK = w6.k(str);
        EmojiDebugUI emojiDebugUI = this.f338623d;
        if (zK) {
            StringBuilder sb6 = new StringBuilder();
            File externalCacheDir = emojiDebugUI.getExternalCacheDir();
            sb6.append(externalCacheDir != null ? externalCacheDir.getAbsolutePath() : null);
            sb6.append("/preview.zip");
            String string = sb6.toString();
            w6.U(str, string);
            co.a.makeText((Context) emojiDebugUI, (CharSequence) string, 1).show();
            com.tencent.mm.sdk.platformtools.b0.e(string);
        } else {
            co.a.makeText((Context) emojiDebugUI, (CharSequence) "no file", 1).show();
        }
        return oh5.f0.f319900a;
    }
}
