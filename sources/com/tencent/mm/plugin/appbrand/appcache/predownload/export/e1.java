package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import java.util.Comparator;

/* loaded from: classes6.dex */
public final class e1 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparator f71391d;

    public e1(Comparator comparator) {
        this.f71391d = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f71391d.compare(obj, obj2);
        return iCompare != 0 ? iCompare : rh5.a.b(Integer.valueOf(((w8) obj).field_appId.length()), Integer.valueOf(((w8) obj2).field_appId.length()));
    }
}
