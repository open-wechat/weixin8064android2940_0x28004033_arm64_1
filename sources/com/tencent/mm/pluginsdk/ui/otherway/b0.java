package com.tencent.mm.pluginsdk.ui.otherway;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class b0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparator f180492d;

    public b0(Comparator comparator) {
        this.f180492d = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f180492d.compare(obj, obj2);
        return iCompare != 0 ? iCompare : rh5.a.b(Integer.valueOf(((u) obj2).f180584m), Integer.valueOf(((u) obj).f180584m));
    }
}
