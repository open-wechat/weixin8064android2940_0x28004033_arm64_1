package nt2;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;

/* loaded from: classes9.dex */
public final class f extends i implements ea.c, g15.a, ViewPager.OnPageChangeListener {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f314618f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f314619g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f314620h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f314618f = oh5.h.a(new a(this));
        this.f314619g = oh5.h.a(new e(this));
        this.f314620h = oh5.h.a(new c(this));
    }

    public void K3() {
        m2.j("MicroMsg.MPFooterUIC", "hideFooter: ", null);
        L3(true);
        ((FrameLayout) ((oh5.n) this.f314620h).getValue()).setVisibility(8);
    }

    public final void L3(boolean z16) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((o) z.f207384a.a(activity).a(o.class)).J3().setCanSlide(z16);
    }

    public void M3() {
        m2.j("MicroMsg.MPFooterUIC", "showFooter: ", null);
        L3(false);
        ((FrameLayout) ((oh5.n) this.f314620h).getValue()).setVisibility(0);
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
        Object obj;
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof p)) {
            return;
        }
        m2.j("MicroMsg.MPFooterUIC", "onTabReselected " + obj, null);
    }

    @Override // ea.c
    public void j1(ea.i iVar) throws Resources.NotFoundException {
        Object obj;
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof p)) {
            return;
        }
        m2.j("MicroMsg.MPFooterUIC", "onTabSelected " + obj, null);
        p pVar = (p) obj;
        pVar.a(true);
        J3().setCurrentItem(pVar.f314636c, false);
        ((FrameLayout) ((oh5.n) this.f314620h).getValue()).removeAllViews();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(o.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((o) c1VarA).K3(pVar.f314635b, new d(this));
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        Object obj;
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof p)) {
            return;
        }
        m2.j("MicroMsg.MPFooterUIC", "onTabUnselected " + obj, null);
        ((p) obj).a(false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String string;
        m2.j("MicroMsg.MPFooterUIC", "onCreate", null);
        int[] intArrayExtra = getActivity().getIntent().getIntArrayExtra("MediaTabTypeList");
        kotlin.jvm.internal.o.e(intArrayExtra, "null cannot be cast to non-null type kotlin.IntArray");
        int length = intArrayExtra.length;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            oh5.g gVar = this.f314619g;
            if (i16 >= length) {
                ((TabLayout) ((oh5.n) gVar).getValue()).a(this);
                J3().addOnPageChangeListener(this);
                return;
            }
            int i18 = intArrayExtra[i16];
            int i19 = i17 + 1;
            AppCompatActivity activity = getActivity();
            ea.i iVarL = ((TabLayout) ((oh5.n) gVar).getValue()).l();
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            if (i18 == 1) {
                string = context.getString(R.string.f45956hg);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else if (i18 == 2) {
                string = context.getString(R.string.f46378u4);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else if (i18 != 3) {
                string = "";
            } else {
                string = context.getString(R.string.f46388ue);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            p pVar = new p(activity, iVarL, i18, i17, string);
            ((TabLayout) ((oh5.n) gVar).getValue()).d(pVar.f314634a, false);
            if (i17 == I3()) {
                pVar.a(true);
            }
            i16++;
            i17 = i19;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        ea.i iVarK;
        m2.j("MicroMsg.MPFooterUIC", "onPageSelected position = " + i16, null);
        TabLayout tabLayout = (TabLayout) ((oh5.n) this.f314619g).getValue();
        if (tabLayout == null || (iVarK = tabLayout.k(i16)) == null || iVarK.a()) {
            return;
        }
        iVarK.b();
    }
}
