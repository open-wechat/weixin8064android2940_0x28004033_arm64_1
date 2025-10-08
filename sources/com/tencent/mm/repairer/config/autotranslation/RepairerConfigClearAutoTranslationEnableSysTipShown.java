package com.tencent.mm.repairer.config.autotranslation;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ur4.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/autotranslation/RepairerConfigClearAutoTranslationEnableSysTipShown;", "Lur4/a;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigClearAutoTranslationEnableSysTipShown extends a {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ClearAutoTranslationEnableSysTipShown";
    }

    @Override // ur4.g
    public String c() {
        return "\u6e05\u9664\u5168\u5c40\u81ea\u52a8\u7ffb\u8bd1\u540e\u7cfb\u7edf\u6d88\u606f\u5c55\u793a\u8bb0\u5f55";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupAutoTranslation.class;
    }

    @Override // ur4.a
    public void g(Context context) {
        o.g(context, "context");
        r4.I("MicroMsg.AutoTranslationCache", 2, null).remove("enable_times");
    }
}
