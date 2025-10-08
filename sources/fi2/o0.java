package fi2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f229561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f229562e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(int i16, p0 p0Var) {
        super(0);
        this.f229561d = i16;
        this.f229562e = p0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        StringBuilder sb6 = new StringBuilder("setCurrentItem pos: ");
        int i16 = this.f229561d;
        sb6.append(i16);
        m2.j("Finder.ThemeLivingViewPagerConvert", sb6.toString(), null);
        p0 p0Var = this.f229562e;
        FinderViewPager finderViewPager = p0Var.f229569f;
        yh2.c cVar = p0Var.f229570g;
        if (finderViewPager != null && cVar != null) {
            finderViewPager.setCurrentItem(i16);
        }
        return oh5.f0.f319900a;
    }
}
