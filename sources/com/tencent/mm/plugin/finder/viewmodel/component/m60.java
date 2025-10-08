package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class m60 implements com.tencent.mm.plugin.finder.view.hq {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f127086a;

    /* renamed from: b */
    public final /* synthetic */ p60 f127087b;

    /* renamed from: c */
    public final /* synthetic */ List f127088c;

    public m60(c75.s0 s0Var, p60 p60Var, List list) {
        this.f127086a = s0Var;
        this.f127087b = p60Var;
        this.f127088c = list;
    }

    @Override // com.tencent.mm.plugin.finder.view.hq
    public void a(com.tencent.mm.plugin.finder.view.iq optionItem, Context context) {
        kotlin.jvm.internal.o.g(optionItem, "optionItem");
        kotlin.jvm.internal.o.g(context, "context");
        c75.s0 s0Var = this.f127086a;
        BaseFinderFeed baseFinderFeed = s0Var != null ? (BaseFinderFeed) s0Var.f20435i : null;
        BaseFinderFeed baseFinderFeed2 = baseFinderFeed instanceof BaseFinderFeed ? baseFinderFeed : null;
        if (baseFinderFeed2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSubtitleSettingUIC", "subtitleSettingClick onOptionSelected  item is null", null);
            return;
        }
        String str = optionItem.f124408a;
        boolean zB = kotlin.jvm.internal.o.b(str, "self_open_subtitle");
        List list = this.f127088c;
        p60 p60Var = this.f127087b;
        if (zB) {
            p60Var.I3(s0Var, baseFinderFeed2, false);
            this.f127087b.E3(context, baseFinderFeed2, "view_clk", list.size(), "40000");
        } else if (kotlin.jvm.internal.o.b(str, "self_close_subtitle")) {
            p60Var.I3(s0Var, baseFinderFeed2, true);
            this.f127087b.E3(context, baseFinderFeed2, "view_clk", list.size(), "30000");
        }
    }
}
