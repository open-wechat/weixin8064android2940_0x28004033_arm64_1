package com.tencent.mm.feature.emoji;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;

@cv4.b
/* loaded from: classes10.dex */
public class s0 extends bv4.w implements com.tencent.mm.feature.emoji.api.y5 {
    public boolean aa(Context context, IEmojiInfo iEmojiInfo, int i16, String str) {
        return ((b0) bv4.n0.c(b0.class)).ma().V(context, iEmojiInfo, i16, str);
    }

    public void da(String str, IEmojiInfo iEmojiInfo, com.tencent.mm.storage.i8 i8Var) {
        ((b0) bv4.n0.c(b0.class)).ma().Z(str, (EmojiInfo) iEmojiInfo, i8Var, null);
    }
}
