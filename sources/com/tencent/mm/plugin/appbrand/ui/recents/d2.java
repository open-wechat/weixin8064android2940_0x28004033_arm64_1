package com.tencent.mm.plugin.appbrand.ui.recents;

import java.util.List;

/* loaded from: classes8.dex */
public abstract class d2 extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f84836a;

    /* renamed from: b, reason: collision with root package name */
    public final List f84837b;

    public d2(List list, List list2) {
        this.f84836a = list;
        this.f84837b = list2;
    }

    @Override // androidx.recyclerview.widget.b0
    public final int d() {
        List list = this.f84837b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public final int e() {
        List list = this.f84836a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
