package com.tencent.mm.plugin.emoji.ui.fts;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class m implements xu0.k {

    /* renamed from: a */
    public final /* synthetic */ FTSEmojiDetailPageUI f92593a;

    public m(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92593a = fTSEmojiDetailPageUI;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) {
        Object obj;
        m2.j("MicroMsg.FTS.FTSEmojiDetailPageUI", "imageLoaderListener onImageLoadComplete %s", str);
        if (bitmap == null || objArr == null || objArr.length <= 0 || (obj = objArr[0]) == null || !(obj instanceof String)) {
            return;
        }
        FTSEmojiDetailPageUI fTSEmojiDetailPageUI = this.f92593a;
        if (str.equals(fTSEmojiDetailPageUI.f92571r.field_encrypturl)) {
            r6 r6Var = new r6(objArr[0].toString());
            if (r6Var.m()) {
                fTSEmojiDetailPageUI.f92571r.field_md5 = w6.q(r6Var.t());
                fTSEmojiDetailPageUI.f92573t = EmojiLogic.p(ru1.m.g(), "", fTSEmojiDetailPageUI.f92571r.field_md5);
                w6.c(r6Var.o(), fTSEmojiDetailPageUI.f92573t);
                x3.h(new l(this));
            }
        }
    }
}
