package ea;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes9.dex */
public class l implements d {

    /* renamed from: d, reason: collision with root package name */
    public final ViewPager f219956d;

    public l(ViewPager viewPager) {
        this.f219956d = viewPager;
    }

    @Override // ea.c
    public void W1(i iVar) {
    }

    @Override // ea.c
    public void j1(i iVar) throws Resources.NotFoundException {
        this.f219956d.setCurrentItem(iVar.f219939e);
    }

    @Override // ea.c
    public void m2(i iVar) {
    }
}
