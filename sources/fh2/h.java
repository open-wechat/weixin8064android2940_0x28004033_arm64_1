package fh2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f229337d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, gh2.c cVar) {
        super(1);
        this.f229337d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        FinderViewPager finderViewPager = this.f229337d.f229342h;
        m2.j("LiveTabViewPagerConvert", "onTabClick currentItem: " + iIntValue, null);
        if (finderViewPager != null) {
            finderViewPager.setCurrentItem(iIntValue);
        }
        return f0.f319900a;
    }
}
