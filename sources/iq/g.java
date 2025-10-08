package iq;

import com.tencent.mm.autogen.mmdata.rpt.EmojiResReportStruct;

/* loaded from: classes10.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final EmojiResReportStruct f271886a = new EmojiResReportStruct();

    public final void a(boolean z16) {
        EmojiResReportStruct emojiResReportStruct = this.f271886a;
        emojiResReportStruct.f53259j = 2;
        if (z16) {
            emojiResReportStruct.f53253d = 1L;
            emojiResReportStruct.f53254e = 0L;
        } else {
            emojiResReportStruct.f53253d = 2L;
            emojiResReportStruct.f53254e = 1L;
        }
    }

    public final void b(boolean z16) {
        EmojiResReportStruct emojiResReportStruct = this.f271886a;
        emojiResReportStruct.f53259j = 1;
        if (z16) {
            emojiResReportStruct.f53253d = 1L;
            emojiResReportStruct.f53254e = 0L;
        } else {
            emojiResReportStruct.f53253d = 2L;
            emojiResReportStruct.f53254e = 1L;
        }
    }
}
