package fj4;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.feature.emoji.r3;
import com.tencent.mm.ipcinvoker.k0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lfj4/d;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/api/IEmojiInfo;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class d implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("md5");
        String string2 = bundle.getString("emojiInfoBuf");
        if (string == null) {
            return null;
        }
        return ((r3) ((o6) n0.c(o6.class))).Fa(string, string2);
    }
}
