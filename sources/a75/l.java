package a75;

import android.content.Context;
import bq.c0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.view.popview.AbstractPopView;
import com.tencent.mm.view.popview.EmojiPopView;
import com.tencent.mm.view.popview.SmileyPopView;
import dq.a1;

/* loaded from: classes10.dex */
public abstract class l {
    public static AbstractPopView a(Context context, Object obj) {
        if (!(obj instanceof c0) && !(obj instanceof a1)) {
            return ((obj instanceof dq.g) || (obj instanceof EmojiInfo)) ? new EmojiPopView(context, null) : new EmojiPopView(context, null);
        }
        kotlin.jvm.internal.o.g(context, "context");
        return new SmileyPopView(context, null, 0, 6, null);
    }

    public static void b(AbstractPopView abstractPopView, Object obj) {
        if (abstractPopView instanceof EmojiPopView) {
            if (obj instanceof EmojiInfo) {
                ((EmojiPopView) abstractPopView).setEmojiInfo((EmojiInfo) obj);
                return;
            } else {
                if (obj instanceof dq.g) {
                    ((EmojiPopView) abstractPopView).setEmojiInfo((EmojiInfo) ((dq.g) obj).f215331b);
                    return;
                }
                return;
            }
        }
        if (abstractPopView instanceof SmileyPopView) {
            if (obj instanceof c0) {
                ((SmileyPopView) abstractPopView).setSmileyItem((c0) obj);
            } else if (obj instanceof a1) {
                ((SmileyPopView) abstractPopView).setSmileyItem(((a1) obj).f215309b);
            }
        }
    }
}
