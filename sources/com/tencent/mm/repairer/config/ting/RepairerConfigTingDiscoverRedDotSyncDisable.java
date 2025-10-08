package com.tencent.mm.repairer.config.ting;

import com.tencent.mm.repairer.group.RepairerGroupTing;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/RepairerConfigTingDiscoverRedDotSyncDisable;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigTingDiscoverRedDotSyncDisable extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingRedDotSyncDisable";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u7981\u7528\u53d1\u73b0\u9875\u7ea2\u70b9Sync\u673a\u5236";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_ting_discover_reddot_sync_disable";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u4e0d\u7981\u7528", "\u7981\u7528");
    }
}
