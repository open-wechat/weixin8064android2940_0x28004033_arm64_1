package com.tencent.mm.plugin.finder.ui.fav;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class j0 extends FinderTabUIC {

    /* renamed from: v, reason: collision with root package name */
    public final String f121500v;

    /* renamed from: w, reason: collision with root package name */
    public int f121501w;

    /* renamed from: x, reason: collision with root package name */
    public di5.l f121502x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f121500v = "Finder.MixFavTabUIC";
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new f0(this);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        m2.j(this.f121500v, "onCreate", null);
        super.onCreate(bundle);
        FinderTabUIC.E3(this, new h0(getString(R.string.f47814np3)), new FinderGlobalMixFavFeedFragment(getString(R.string.f47814np3), 1), false, 4, null);
        FinderTabUIC.E3(this, new h0(getString(R.string.f47813np2)), new FinderGlobalMixFavFeedFragment(getString(R.string.f47813np2), 2), false, 4, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        m2.j(this.f121500v, "onResume", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        m2.j(this.f121500v, "onStop", null);
        super.onStop();
    }
}
