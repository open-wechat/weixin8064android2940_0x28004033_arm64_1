package t65;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes3.dex */
public final class h implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f361857d;

    public h(l lVar) {
        this.f361857d = lVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        WxImageView wxImageViewF;
        if (i17 == 0) {
            l lVar = this.f361857d;
            if (lVar.f361875o == 0) {
                m2.j("MicroMsg.ImageGalleryPageUIC", "onScroll>> position: " + i16, null);
                z65.a aVar = lVar.f361867d;
                if (aVar != null && (wxImageViewF = aVar.f(0, true)) != null) {
                    wxImageViewF.i();
                }
                if (lVar.f361876p) {
                    AppCompatActivity activity = lVar.getActivity();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    g gVar = (g) d05.z.f207384a.a(activity).a(g.class);
                    String str = ((QueryImageData) lVar.f361869f.get(i16)).f50558g;
                    kotlin.jvm.internal.o.f(str, "getScanImagePath(...)");
                    gVar.C3(str, lVar.f361871h);
                    lVar.f361876p = false;
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        m2.j("MicroMsg.ImageGalleryPageUIC", i16 + " + select", null);
        l lVar = this.f361857d;
        lVar.f361872i = ((QueryImageData) lVar.f361869f.get(i16)).f50555d;
        lVar.f361873m = ((QueryImageData) lVar.f361869f.get(i16)).f50562n;
        AppCompatActivity activity = lVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((t) d05.z.f207384a.a(activity).a(t.class)).C3();
        AppCompatActivity activity2 = lVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((f0) d05.z.f207384a.a(activity2).a(f0.class)).B3();
        AppCompatActivity activity3 = lVar.getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        g gVar = (g) d05.z.f207384a.a(activity3).a(g.class);
        String str = ((QueryImageData) lVar.f361869f.get(i16)).f50558g;
        kotlin.jvm.internal.o.f(str, "getScanImagePath(...)");
        gVar.C3(str, lVar.f361871h);
        lVar.f361875o = lVar.f361870g;
        lVar.f361870g = i16;
    }
}
