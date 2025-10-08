package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final class k4 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f99820d;

    public k4(di5.l lVar) {
        this.f99820d = lVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        di5.l lVar = this.f99820d;
        return rh5.a.b((Comparable) lVar.invoke(obj), (Comparable) lVar.invoke(obj2));
    }
}
