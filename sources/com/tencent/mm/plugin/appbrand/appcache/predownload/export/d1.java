package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final class d1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((w8) obj2).field_version), Integer.valueOf(((w8) obj).field_version));
    }
}
