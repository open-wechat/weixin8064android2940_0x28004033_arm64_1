package com.tencent.mm.plugin.appbrand.headless;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.nd;
import com.tencent.mm.plugin.appbrand.page.od;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/headless/n;", "Lcom/tencent/mm/plugin/appbrand/page/h7;", "Lcom/tencent/mm/plugin/appbrand/headless/m;", WxaLiteAppInfo.KEY_PAGE, "<init>", "(Lcom/tencent/mm/plugin/appbrand/headless/m;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class n extends h7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m page) {
        super(o.class);
        kotlin.jvm.internal.o.g(page, "page");
        od decorWidgetFactory = page.getPageContainer().getDecorWidgetFactory();
        this.X = decorWidgetFactory == null ? new nd() : decorWidgetFactory;
        this.W = page;
    }
}
