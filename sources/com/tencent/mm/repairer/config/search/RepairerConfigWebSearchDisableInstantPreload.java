package com.tencent.mm.repairer.config.search;

import com.tencent.mm.repairer.group.RepairerGroupSearch;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/search/RepairerConfigWebSearchDisableInstantPreload;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigWebSearchDisableInstantPreload extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_WebSearchDisableInstantPreload";
    }

    @Override // ur4.g
    public String c() {
        return "\u7981\u7528\u6253\u5f00\u641c\u4e00\u641c\u540e\u9884\u52a0\u8f7d\u4e0b\u4e00\u4e2awebview";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupSearch.class;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_websearch_disable_instant_preload";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u542f\u7528\u9884\u52a0\u8f7d", "\u7981\u7528\u9884\u52a0\u8f7d");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1");
    }
}
