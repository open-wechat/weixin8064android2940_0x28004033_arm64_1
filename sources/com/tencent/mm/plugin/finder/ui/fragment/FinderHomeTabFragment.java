package com.tencent.mm.plugin.finder.ui.fragment;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l75.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderHomeTabFragment extends MMFinderFragment {

    /* renamed from: n, reason: collision with root package name */
    public int f121578n;

    /* renamed from: o, reason: collision with root package name */
    public String f121579o;

    /* renamed from: p, reason: collision with root package name */
    public int f121580p;

    /* renamed from: q, reason: collision with root package name */
    public String f121581q;

    /* renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f121582r;

    /* renamed from: s, reason: collision with root package name */
    public Bundle f121583s;

    public FinderHomeTabFragment() {
        this.f121579o = "";
        this.f121581q = "";
        this.f121582r = new AtomicBoolean(false);
        this.f121578n = -1;
        this.f121580p = -1;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        this.f121582r.set(true);
        super.T();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
        this.f121583s = null;
    }

    public void X() {
    }

    public void Y() {
    }

    public void Z(a extInfo) {
        o.g(extInfo, "extInfo");
    }

    public void b0() {
    }

    public int c0() {
        return 0;
    }

    public boolean onBackPressed() {
        return false;
    }

    public FinderHomeTabFragment(int i16) {
        this.f121579o = "";
        this.f121581q = "";
        this.f121582r = new AtomicBoolean(false);
        this.f121578n = -1;
        this.f121580p = i16;
    }

    public FinderHomeTabFragment(int i16, int i17) {
        this.f121579o = "";
        this.f121581q = "";
        this.f121582r = new AtomicBoolean(false);
        this.f121578n = i16;
        this.f121580p = i17;
    }
}
