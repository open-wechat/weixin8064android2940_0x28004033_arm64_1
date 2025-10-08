package com.tencent.mm.repairer.config.multitask;

import com.tencent.mm.repairer.group.RepairerGroupMultiTask;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/multitask/RepairerConfigGlobalDynamicBg;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigGlobalDynamicBg extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_GlobalSupportDynamicBg";
    }

    @Override // ur4.g
    public String c() {
        return "\u5168\u573a\u666f\u662f\u5426\u652f\u6301\u7c92\u5b50\u52a8\u753b";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMultiTask.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_multitask_enable_dynamic_bg";
    }
}
