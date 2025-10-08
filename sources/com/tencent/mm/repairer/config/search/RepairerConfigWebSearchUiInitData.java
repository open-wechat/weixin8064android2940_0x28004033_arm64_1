package com.tencent.mm.repairer.config.search;

import com.tencent.mm.repairer.group.RepairerGroupSearch;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/search/RepairerConfigWebSearchUiInitData;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigWebSearchUiInitData extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_WebSearchUiInitData";
    }

    @Override // ur4.g
    public String c() {
        return "\u641c\u4e00\u641cOnUiInit\u56de\u4f20\u9884\u62c9\u53d6\u6570\u636e";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupSearch.class;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_websearch_onuiinit_return_pregetdata";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u6253\u5f00-\u65e7\u4f20\u8f93", "\u6253\u5f00-mmkv");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
