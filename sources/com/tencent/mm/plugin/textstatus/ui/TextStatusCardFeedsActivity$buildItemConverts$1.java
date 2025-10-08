package com.tencent.mm.plugin.textstatus.ui;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity$buildItemConverts$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextStatusCardFeedsActivity$buildItemConverts$1 implements c75.s {
    final /* synthetic */ String $scene;
    final /* synthetic */ boolean $shouldMultipleStatusCardViewListenDB;
    final /* synthetic */ TextStatusCardFeedsActivity this$0;

    public TextStatusCardFeedsActivity$buildItemConverts$1(TextStatusCardFeedsActivity textStatusCardFeedsActivity, String str, boolean z16) {
        this.this$0 = textStatusCardFeedsActivity;
        this.$scene = str;
        this.$shouldMultipleStatusCardViewListenDB = z16;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        if (type == 1) {
            return new x54.c();
        }
        TextStatusCardFeedsActivity textStatusCardFeedsActivity = this.this$0;
        return new y54.c(textStatusCardFeedsActivity.f163550o, this.$scene, textStatusCardFeedsActivity.f163545g, textStatusCardFeedsActivity, this.$shouldMultipleStatusCardViewListenDB);
    }
}
