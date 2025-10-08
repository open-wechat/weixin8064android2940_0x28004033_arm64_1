package nt2;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.e2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes9.dex */
public final class q extends e2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f314639d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FragmentManager fm6, List fragments) {
        super(fm6, 1);
        kotlin.jvm.internal.o.g(fm6, "fm");
        kotlin.jvm.internal.o.g(fragments, "fragments");
        this.f314639d = fragments;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f314639d.size();
    }

    @Override // androidx.fragment.app.e2
    public Fragment getItem(int i16) {
        m2.j("MicroMsg.MediaTabPickerAdapter", "FragmentPagerAdapter getItem position:" + i16, null);
        return (Fragment) this.f314639d.get(i16);
    }
}
