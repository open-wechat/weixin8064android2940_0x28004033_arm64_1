package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.emoji.sync.EmojiUpdateReceiver;

@cv4.b(dependencies = {g1.class})
/* loaded from: classes10.dex */
public final class j1 extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = EmojiUpdateReceiver.f61825a;
        IntentFilter intentFilter = new IntentFilter("com.tencent.mm.Emoji_Update");
        if (eo.h.a(33)) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(new EmojiUpdateReceiver(), intentFilter);
        } else {
            com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(new EmojiUpdateReceiver(), intentFilter, 4);
        }
    }
}
