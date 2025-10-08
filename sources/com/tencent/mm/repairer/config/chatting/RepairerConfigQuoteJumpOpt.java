package com.tencent.mm.repairer.config.chatting;

import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/chatting/RepairerConfigQuoteJumpOpt;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigQuoteJumpOpt extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_QuoteJumpOpt";
    }

    @Override // ur4.g
    public String c() {
        return "\u5f15\u7528\u4f18\u5316\uff08\u66f4\u5feb\u8df3\u56de\u539f\u6587+\u672a\u53d1\u9001\u652f\u6301\u70b9\u51fb\u5f15\u7528";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerConfigQuote.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return Integer.valueOf(((i16 == 788529167 || i16 == 788529166) || c.a()) ? 1 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_quote_jump_opt";
    }
}
