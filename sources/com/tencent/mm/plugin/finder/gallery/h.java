package com.tencent.mm.plugin.finder.gallery;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.autogen.mmdata.rpt.FinderPickerDataReportStruct;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes2.dex */
public final class h implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f105535d;

    public h(i iVar) {
        this.f105535d = iVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        i0 i0Var;
        i iVar = this.f105535d;
        iVar.f105546j.a(i16);
        MMFinderFragment mMFinderFragment = (MMFinderFragment) ph5.n0.Y(iVar.f105544h, i16);
        if (mMFinderFragment != null) {
            mMFinderFragment.T();
        }
        if (mMFinderFragment == null) {
            m2.e(iVar.f105540d, "onPageSelected position:" + i16 + ", size:" + iVar.f105544h.size(), null);
        }
        if (iVar.f105548l != -1) {
            b0 b0Var = b0.f105516a;
            j0 j0Var = (j0) ph5.n0.Y(iVar.f105542f, i16);
            int i17 = (j0Var == null || (i0Var = j0Var.f105552d) == null) ? 0 : i0Var.f105549a;
            b0.f105519d = b0Var.b(i17);
            FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
            finderPickerDataReportStruct.q(b0.f105517b);
            finderPickerDataReportStruct.f54650e = b0.f105518c;
            finderPickerDataReportStruct.f54651f = 2L;
            finderPickerDataReportStruct.p(b0Var.a(i17));
            finderPickerDataReportStruct.f54653h = b0.f105519d;
            finderPickerDataReportStruct.s("");
            finderPickerDataReportStruct.r(String.valueOf(kc.c()));
            finderPickerDataReportStruct.k();
            b0Var.h(finderPickerDataReportStruct);
        }
        iVar.f105548l = i16;
    }
}
