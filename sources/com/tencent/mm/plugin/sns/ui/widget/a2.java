package com.tencent.mm.plugin.sns.ui.widget;

import android.view.MenuItem;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.y5;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.t4;

/* loaded from: classes3.dex */
public final class a2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161074d;

    public a2(SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        this.f161074d = snsCommentEmoticonDetailUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$longClickToShowAddEmoticonSheet$2");
        if (menuItem.getItemId() == 1) {
            y5 y5Var = (y5) bv4.n0.c(y5.class);
            int i17 = SnsCommentEmoticonDetailUI.f161027n;
            SnsMethodCalculate.markStartTimeMs("access$getIEmojiInfo$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
            SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI = this.f161074d;
            IEmojiInfo iEmojiInfo = snsCommentEmoticonDetailUI.f161033m;
            SnsMethodCalculate.markEndTimeMs("access$getIEmojiInfo$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
            kotlin.jvm.internal.o.d(iEmojiInfo);
            ((com.tencent.mm.feature.emoji.s0) y5Var).aa(snsCommentEmoticonDetailUI, iEmojiInfo, 1000078, null);
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$longClickToShowAddEmoticonSheet$2");
    }
}
