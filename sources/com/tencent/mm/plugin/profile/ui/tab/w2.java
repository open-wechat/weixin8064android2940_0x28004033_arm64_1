package com.tencent.mm.plugin.profile.ui.tab;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.List;

/* loaded from: classes10.dex */
public final class w2 extends androidx.fragment.app.y1 {

    /* renamed from: i, reason: collision with root package name */
    public final List f145467i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(List fragments, FragmentManager fm6) {
        super(fm6, 0);
        kotlin.jvm.internal.o.g(fragments, "fragments");
        kotlin.jvm.internal.o.g(fm6, "fm");
        this.f145467i = fragments;
    }

    @Override // androidx.fragment.app.y1
    public long a(int i16) {
        return System.identityHashCode(this.f145467i.get(i16));
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f145467i.size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        return (Fragment) this.f145467i.get(i16);
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object item) {
        kotlin.jvm.internal.o.g(item, "item");
        int iA0 = ph5.n0.a0(this.f145467i, item);
        if (iA0 == -1) {
            return -2;
        }
        return iA0;
    }
}
