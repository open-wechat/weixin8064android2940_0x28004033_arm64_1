package j93;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.multitask.ui.base.MultiTaskViewPager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class h implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ i f278683d;

    public h(i iVar) {
        this.f278683d = iVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        b93.e eVar;
        b93.e eVar2;
        i iVar = this.f278683d;
        if (i16 == 1 && iVar.f278688e == 0 && (eVar2 = iVar.f278686c) != null) {
            eVar2.j();
        }
        if (i16 == 0) {
            MultiTaskViewPager multiTaskViewPager = iVar.f278685b;
            if (multiTaskViewPager != null && multiTaskViewPager.getCurrentItem() == 1) {
                try {
                    FrameLayout frameLayout = iVar.f278687d;
                    if (frameLayout != null && (eVar = iVar.f278686c) != null) {
                        eVar.g(eVar != null ? eVar.h(r35.g.d(frameLayout, (int) (frameLayout.getWidth() / 1.0f), (int) (frameLayout.getHeight() / 1.0f), true, Bitmap.Config.RGB_565)) : null);
                    }
                } catch (Throwable th6) {
                    iVar.getClass();
                    m2.e("MicroMsg.MultiTaskWrapper", "snapshot bitmap failed", th6);
                }
                MultiTaskViewPager multiTaskViewPager2 = iVar.f278685b;
                if (multiTaskViewPager2 != null) {
                    multiTaskViewPager2.setCanSlide(false);
                }
                b93.e eVar3 = iVar.f278686c;
                if (eVar3 != null) {
                    eVar3.k();
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        this.f278683d.f278688e = i16;
    }
}
