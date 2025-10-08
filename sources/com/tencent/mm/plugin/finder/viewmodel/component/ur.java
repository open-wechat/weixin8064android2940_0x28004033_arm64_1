package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class ur implements com.tencent.mm.plugin.finder.view.r9 {

    /* renamed from: d */
    public final /* synthetic */ cs f128035d;

    public ur(cs csVar) {
        this.f128035d = csVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        this.f128035d.E3("fragmentChange");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrolled(int i16, float f16, int i17) {
    }
}
