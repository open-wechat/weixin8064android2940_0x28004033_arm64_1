package com.tencent.mm.xcompat.viewpager2.widget;

import android.R;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import com.tencent.mm.xcompat.recyclerview.widget.w0;
import g4.o1;
import g4.y0;
import h4.a0;

/* loaded from: classes14.dex */
public class s extends l {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f201402a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f201403b;

    /* renamed from: c, reason: collision with root package name */
    public w0 f201404c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f201405d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ViewPager2 viewPager2) {
        super(viewPager2, null);
        this.f201405d = viewPager2;
        this.f201402a = new p(this);
        this.f201403b = new q(this);
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.l
    public void a(c cVar, RecyclerView recyclerView) {
        recyclerView.setImportantForAccessibility(2);
        this.f201404c = new r(this);
        ViewPager2 viewPager2 = this.f201405d;
        if (viewPager2.getImportantForAccessibility() == 0) {
            viewPager2.setImportantForAccessibility(1);
        }
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.l
    public void b() {
        c();
    }

    public void c() {
        int iA;
        int i16 = R.id.accessibilityActionPageLeft;
        ViewPager2 viewPager2 = this.f201405d;
        o1.j(R.id.accessibilityActionPageLeft, viewPager2);
        o1.h(viewPager2, 0);
        o1.j(R.id.accessibilityActionPageRight, viewPager2);
        o1.h(viewPager2, 0);
        o1.j(R.id.accessibilityActionPageUp, viewPager2);
        o1.h(viewPager2, 0);
        o1.j(R.id.accessibilityActionPageDown, viewPager2);
        o1.h(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (iA = viewPager2.getAdapter().a()) == 0 || !viewPager2.f201371x) {
            return;
        }
        int orientation = viewPager2.getOrientation();
        a0 a0Var = this.f201403b;
        a0 a0Var2 = this.f201402a;
        if (orientation != 0) {
            if (viewPager2.f201357g < iA - 1) {
                o1.k(viewPager2, new h4.f(R.id.accessibilityActionPageDown, null), null, a0Var2);
            }
            if (viewPager2.f201357g > 0) {
                o1.k(viewPager2, new h4.f(R.id.accessibilityActionPageUp, null), null, a0Var);
                return;
            }
            return;
        }
        boolean z16 = y0.d(viewPager2.f201360m.f201144b) == 1;
        int i17 = z16 ? 16908360 : 16908361;
        if (z16) {
            i16 = 16908361;
        }
        if (viewPager2.f201357g < iA - 1) {
            o1.k(viewPager2, new h4.f(i17, null), null, a0Var2);
        }
        if (viewPager2.f201357g > 0) {
            o1.k(viewPager2, new h4.f(i16, null), null, a0Var);
        }
    }
}
