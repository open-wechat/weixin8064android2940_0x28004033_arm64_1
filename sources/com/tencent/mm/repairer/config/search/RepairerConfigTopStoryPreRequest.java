package com.tencent.mm.repairer.config.search;

import com.tencent.mm.repairer.group.RepairerGroupSearch;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/search/RepairerConfigTopStoryPreRequest;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigTopStoryPreRequest extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TopStoryPreRequest";
    }

    @Override // ur4.g
    public String c() {
        return "\u770b\u4e00\u770b\u9884\u8bf7\u6c42\u6a21\u5f0f";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupSearch.class;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u9ed8\u8ba4", "\u5f3a\u5236\u5173\u95ed", "\u5f3a\u5236\u6253\u5f00");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
