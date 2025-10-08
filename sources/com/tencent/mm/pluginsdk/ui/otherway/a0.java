package com.tencent.mm.pluginsdk.ui.otherway;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class a0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparator f180491d;

    public a0(Comparator comparator) {
        this.f180491d = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f180491d.compare(obj, obj2);
        return iCompare != 0 ? iCompare : rh5.a.b(((u) obj).f180590s, ((u) obj2).f180590s);
    }
}
