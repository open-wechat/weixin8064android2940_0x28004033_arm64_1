package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupGlobal;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigUseNewDeviceChangeDetect;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigUseNewDeviceChangeDetect extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_UseNewDeviceChangeDetect";
    }

    @Override // ur4.g
    public String c() {
        return "\u4f7f\u7528\u65b0\u624b\u673a\u642c\u5bb6\u68c0\u6d4b\u903b\u8f91";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupGlobal.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_use_new_device_change_detect";
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("-1", "1");
    }
}
