package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.fragment.FinderPoiTabFragment;
import com.tencent.mm.plugin.finder.feed.cm;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.vl;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.io.Serializable;
import pp2.l8;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class f1 extends UIComponent {

    /* renamed from: d */
    public final String f96233d;

    /* renamed from: e */
    public final oh5.g f96234e;

    /* renamed from: f */
    public final oh5.g f96235f;

    /* renamed from: g */
    public final oh5.g f96236g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f96233d = "FinderPoiTabContentUIC" + hashCode();
        this.f96234e = oh5.h.a(new d1(this));
        this.f96235f = oh5.h.a(new e1(this, fragment));
        this.f96236g = oh5.h.a(new c1(this));
    }

    public final int B3() {
        if (!(getFragment() instanceof FinderHomeTabFragment)) {
            return 0;
        }
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment");
        int i16 = ((FinderHomeTabFragment) fragment).f121580p;
        m2.j(this.f96233d, "convertInnerTabType : " + i16, null);
        return i16 + 1;
    }

    public final int C3() {
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_from_type") : null;
        l8 l8Var = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
        Serializable serializableExtra2 = intent != null ? intent.getSerializableExtra("key_half_screen_mode") : null;
        q22.a aVar = serializableExtra2 instanceof q22.a ? (q22.a) serializableExtra2 : null;
        if (l8Var == l8.f329501e) {
            return 81;
        }
        return aVar == q22.a.f332540f ? 303 : 26;
    }

    public final FinderPoiFeedLoader D3() {
        return (FinderPoiFeedLoader) ((oh5.n) this.f96236g).getValue();
    }

    public final int E3() {
        Fragment fragment = getFragment();
        FinderPoiTabFragment finderPoiTabFragment = fragment instanceof FinderPoiTabFragment ? (FinderPoiTabFragment) fragment : null;
        if (finderPoiTabFragment != null) {
            return finderPoiTabFragment.f96044t;
        }
        return 0;
    }

    public final vl F3() {
        return (vl) ((oh5.n) this.f96234e).getValue();
    }

    public final cm G3() {
        return (cm) ((oh5.n) this.f96235f).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ado;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        FinderPoiFeedLoader finderPoiFeedLoaderD3 = D3();
        kw5 kw5Var = new kw5();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        finderPoiFeedLoaderD3.f101673e = kw5Var;
        FinderPoiFeedLoader finderPoiFeedLoaderD32 = D3();
        Serializable serializableExtra = getIntent().getSerializableExtra("key_from_type");
        finderPoiFeedLoaderD32.f101674f = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
        if (getIntent().hasExtra("key_from_scene")) {
            D3().f101675g = Integer.valueOf(getIntent().getIntExtra("key_from_scene", 0));
        }
        D3().f101677i = B3();
        D3().f101680o = E3();
        FinderPoiFeedLoader finderPoiFeedLoaderD33 = D3();
        Fragment fragment = getFragment();
        FinderPoiTabFragment finderPoiTabFragment = fragment instanceof FinderPoiTabFragment ? (FinderPoiTabFragment) fragment : null;
        finderPoiFeedLoaderD33.setLastBuffer(finderPoiTabFragment != null ? finderPoiTabFragment.f96090w : null);
        FinderPoiFeedLoader finderPoiFeedLoaderD34 = D3();
        Fragment fragment2 = getFragment();
        FinderPoiTabFragment finderPoiTabFragment2 = fragment2 instanceof FinderPoiTabFragment ? (FinderPoiTabFragment) fragment2 : null;
        finderPoiFeedLoaderD34.f101679n = finderPoiTabFragment2 != null ? finderPoiTabFragment2.f96091x : null;
        F3().f105053m = getIntent().getBooleanExtra("key_drawer_mode", false);
        G3().N(F3());
        F3().n(G3());
        Fragment fragment3 = getFragment();
        if (fragment3 != null) {
            cm cmVarG3 = G3();
            cmVarG3.getClass();
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(fragment3).a(jz.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            h42.n nVarM3 = ((jz) c1VarA).M3(-1);
            if (nVarM3 != null) {
                nVarM3.d(cmVarG3.f101166n.getRecyclerView());
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        F3().onDetach();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        F3().r();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        F3().s();
    }
}
