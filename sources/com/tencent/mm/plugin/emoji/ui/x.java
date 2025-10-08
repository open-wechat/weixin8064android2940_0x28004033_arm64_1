package com.tencent.mm.plugin.emoji.ui;

import android.graphics.Bitmap;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class x implements yp.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f93022a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f93023b;

    public x(EmojiCustomUI emojiCustomUI, boolean z16) {
        this.f93023b = emojiCustomUI;
        this.f93022a = z16;
    }

    @Override // yp.q
    public void a(int i16, IEmojiInfo iEmojiInfo, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            EmojiCustomUI emojiCustomUI = this.f93023b;
            emojiCustomUI.I.setImageBitmap(bitmap);
            emojiCustomUI.M.setVisibility(0);
            emojiCustomUI.I.setVisibility(0);
            if (this.f93022a) {
                return;
            }
            emojiCustomUI.N = false;
        }
    }
}
