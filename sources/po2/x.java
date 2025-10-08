package po2;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes2.dex */
public class x implements o {

    /* renamed from: a, reason: collision with root package name */
    public final ViewPager f329265a;

    public x(ViewPager viewPager) {
        this.f329265a = viewPager;
    }

    @Override // po2.o
    public void a(u uVar) throws Resources.NotFoundException {
        this.f329265a.setCurrentItem(uVar.f329248e);
    }

    @Override // po2.o
    public void b(u uVar) {
    }

    @Override // po2.o
    public void c(u uVar) {
    }
}
