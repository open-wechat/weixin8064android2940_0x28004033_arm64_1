package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.e2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes9.dex */
public final class b0 extends e2 {

    /* renamed from: d */
    public final List f146917d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(FragmentManager fm6, List fragments) {
        super(fm6, 1);
        kotlin.jvm.internal.o.g(fm6, "fm");
        kotlin.jvm.internal.o.g(fragments, "fragments");
        this.f146917d = fragments;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f146917d.size();
    }

    @Override // androidx.fragment.app.e2
    public Fragment getItem(int i16) {
        Fragment fragment = (Fragment) this.f146917d.get(i16);
        m2.j("MicroMsg.MusicPickerPagerAdapter", "getItem position:" + i16, null);
        return fragment;
    }

    @Override // androidx.fragment.app.e2, androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        kotlin.jvm.internal.o.g(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i16);
        kotlin.jvm.internal.o.f(objInstantiateItem, "instantiateItem(...)");
        container.toString();
        objInstantiateItem.toString();
        return objInstantiateItem;
    }
}
