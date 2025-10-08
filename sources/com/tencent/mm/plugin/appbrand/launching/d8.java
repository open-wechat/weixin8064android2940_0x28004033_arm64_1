package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaWidgetInfo;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class d8 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((WxaAttributes$WxaWidgetInfo) obj2).f73053d), Integer.valueOf(((WxaAttributes$WxaWidgetInfo) obj).f73053d));
    }
}
