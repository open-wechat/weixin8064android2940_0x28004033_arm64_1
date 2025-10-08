package com.tencent.mm.plugin.finder.nearby.base;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import kotlin.Metadata;
import nt0.kc;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/base/AbsNearByFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class AbsNearByFragment extends MMFinderFragment {

    /* renamed from: n, reason: collision with root package name */
    public final int f114544n;

    /* renamed from: o, reason: collision with root package name */
    public String f114545o;

    /* renamed from: p, reason: collision with root package name */
    public final int f114546p;

    /* renamed from: q, reason: collision with root package name */
    public String f114547q;

    /* renamed from: r, reason: collision with root package name */
    public String f114548r;

    public AbsNearByFragment() {
        this.f114547q = "";
        this.f114548r = "";
        this.f114545o = "";
        this.f114546p = -1;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    public int W() {
        return 0;
    }

    public String X() {
        if (TextUtils.isEmpty(this.f114548r) && !TextUtils.isEmpty(Y())) {
            this.f114548r = Y() + '-' + kc.c();
        }
        return this.f114548r;
    }

    public String Y() {
        return "";
    }

    /* renamed from: Z, reason: from getter */
    public String getF114547q() {
        return this.f114547q;
    }

    public String b0() {
        return "1001";
    }

    public int c0() {
        return 3;
    }

    public void d0() {
    }

    public void e0() {
    }

    public void f0() {
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    public AbsNearByFragment(int i16, int i17) {
        this.f114545o = "";
        this.f114547q = "";
        this.f114548r = "";
        this.f114544n = i16;
        this.f114546p = i17;
    }
}
