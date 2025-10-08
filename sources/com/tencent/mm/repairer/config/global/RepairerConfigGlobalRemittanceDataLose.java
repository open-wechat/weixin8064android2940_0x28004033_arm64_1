package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupPay;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigGlobalRemittanceDataLose;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigGlobalRemittanceDataLose extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_GlobalRemittanceDataLose";
    }

    @Override // ur4.g
    public String c() {
        return "\u8f6c\u8d26\u6570\u636e\u4e22\u5931\u515c\u5e95\u6d4b\u8bd5";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupPay.class;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u9ed8\u8ba4", "\u5173\u95ed", "\u6253\u5f00");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
