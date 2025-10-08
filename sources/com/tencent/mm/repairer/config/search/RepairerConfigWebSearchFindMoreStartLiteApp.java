package com.tencent.mm.repairer.config.search;

import com.tencent.mm.repairer.group.RepairerGroupSearch;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/search/RepairerConfigWebSearchFindMoreStartLiteApp;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigWebSearchFindMoreStartLiteApp extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_WebSearchFindMoreStartLiteApp";
    }

    @Override // ur4.g
    public String c() {
        return "\u53d1\u73b0\u9875\u8fdb\u5165\u641c\u4e00\u641c\u662f\u5426\u4f7f\u7528LiteApp\u7248\u672c";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupSearch.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_discover_search_use_liteapp";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5f3a\u5236\u5173\u95ed\uff08\u4f7f\u7528H5\uff09", "\u9ed8\u8ba4\uff08\u8ddf\u968f\u5b9e\u9a8c\uff09", "\u5f3a\u5236\u4f7f\u7528LiteApp");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("-1", "0", "1");
    }
}
