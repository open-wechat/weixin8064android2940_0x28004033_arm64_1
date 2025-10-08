package com.tencent.mm.feature.emoji;

import android.content.Context;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.thumbplayer.tmediacodec.util.ThreadManager;

/* loaded from: classes10.dex */
public final class b3 implements lq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.c4 f62377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f62378b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f62379c;

    public b3(com.tencent.mm.ui.widget.dialog.c4 c4Var, Context context, EmojiInfo emojiInfo) {
        this.f62377a = c4Var;
        this.f62378b = context;
        this.f62379c = emojiInfo;
    }

    @Override // lq.o
    public void a(boolean z16) {
        ThreadManager.runOnUiThread(new a3(this.f62377a, z16, this.f62378b, this.f62379c));
    }
}
