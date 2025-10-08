package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class lf implements com.tencent.mm.pluginsdk.ui.chat.i8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f159734a;

    public lf(SnsCommentFooter snsCommentFooter) {
        this.f159734a = snsCommentFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onSearchDialogShow", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$13");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "onSearchDialogShow", null);
        SnsMethodCalculate.markEndTimeMs("onSearchDialogShow", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$13");
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onSendCustomEmoji", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$13");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "onSendCustomEmoji md5: %s emojiHeight: %d emojiWidth: %d", iEmojiInfo.getMd5(), Integer.valueOf(iEmojiInfo.getHeight()), Integer.valueOf(iEmojiInfo.getWidth()));
        String str = SnsCommentFooter.A1;
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f159734a.y(iEmojiInfo);
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsMethodCalculate.markEndTimeMs("onSendCustomEmoji", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$13");
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onHidePanel", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$13");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "onHidePanel", null);
        SnsMethodCalculate.markEndTimeMs("onHidePanel", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$13");
    }
}
