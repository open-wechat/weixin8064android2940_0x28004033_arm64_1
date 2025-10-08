package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupGlobal;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigPrintXlog;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RepairerConfigPrintXlog extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_PrintXlog";
    }

    @Override // ur4.g
    public String c() {
        return "\u6253\u5370\u65e5\u5fd7\u5230Logcat";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupGlobal.class;
    }

    @Override // ur4.g
    public int f() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_repairer_print_xlog";
    }
}
