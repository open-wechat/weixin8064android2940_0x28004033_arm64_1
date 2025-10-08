package com.tencent.mm.repairer.config.forward;

import com.tencent.mm.repairer.group.RepairerGroupForward;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/forward/RepairerConfigForwardToWeWorkFileProvider;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigForwardToWeWorkFileProvider extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ForwardToWeWorkFileProvider";
    }

    @Override // ur4.g
    public String c() {
        return "\u8f6c\u53d1\u5230\u4f01\u5fae\u4f7f\u7528FileProvider\u65b9\u6848";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupForward.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_forward_to_wework_fileprovider";
    }
}
