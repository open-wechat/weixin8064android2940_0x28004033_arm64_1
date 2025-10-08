package com.tencent.mm.repairer.config.mjpublisher;

import com.tencent.mm.repairer.group.RepairerGroupMJPublisher;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjpublisher/RepairerConfigMJPublisherEntryType;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigMJPublisherEntryType extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_MJPublisherEntryType";
    }

    @Override // ur4.g
    public String c() {
        return "\u5165\u53e3\u7c7b\u578b\uff08X\u5b9e\u9a8c\u4f18\u5148\uff09";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJPublisher.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_finder_maas_mj_publisher_entry_type";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u5f3a\u5236\u76f4\u63a5\u6253\u5f00", "\u5f3a\u5236\u5e95\u90e8\u5f39\u7a97");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("1", "2");
    }
}
