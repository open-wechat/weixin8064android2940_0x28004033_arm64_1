package com.tencent.mm.plugin.finder.view.tabcomp;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.ui.sample.FinderSampleTabUI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;
import po2.a0;
import po2.i;
import po2.k;
import po2.l;
import po2.y;
import po2.z;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/tabcomp/FinderTabProvider;", "Lcom/tencent/mm/plugin/finder/view/tabcomp/IFinderTabProvider;", "", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "fragments", "Lpo2/a0;", "tabContainer", "Lpo2/i;", "tabs", "Lpo2/z;", "tabViewAction", "Ljava/util/List;", "getFragments", "()Ljava/util/List;", "setFragments", "(Ljava/util/List;)V", "Lpo2/a0;", "getTabContainer", "()Lpo2/a0;", "setTabContainer", "(Lpo2/a0;)V", "getTabs", "setTabs", "Lpo2/z;", "getTabViewAction", "()Lpo2/z;", "setTabViewAction", "(Lpo2/z;)V", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderTabProvider implements IFinderTabProvider {
    private List<? extends FinderHomeTabFragment> fragments;
    private a0 tabContainer;
    private z tabViewAction;
    private List<? extends i> tabs;

    public FinderTabProvider() {
        FinderSampleTabUI.FinderSampleTabFragment finderSampleTabFragment = new FinderSampleTabUI.FinderSampleTabFragment();
        finderSampleTabFragment.f121578n = 101;
        FinderSampleTabUI.FinderSampleTabFragment finderSampleTabFragment2 = new FinderSampleTabUI.FinderSampleTabFragment();
        finderSampleTabFragment2.f121578n = 102;
        FinderSampleTabUI.FinderSampleTabFragment finderSampleTabFragment3 = new FinderSampleTabUI.FinderSampleTabFragment();
        finderSampleTabFragment3.f121578n = 103;
        this.fragments = c0.d(finderSampleTabFragment, finderSampleTabFragment2, finderSampleTabFragment3);
        this.tabContainer = new l();
        this.tabs = c0.d(new k("\u559c\u6b22"), new k("\u70b9\u8d5e"), new k("\u63d0\u5230"));
        this.tabViewAction = new y();
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List<FinderHomeTabFragment> fragments() {
        return this.fragments;
    }

    public final List<FinderHomeTabFragment> getFragments() {
        return this.fragments;
    }

    public final a0 getTabContainer() {
        return this.tabContainer;
    }

    public final z getTabViewAction() {
        return this.tabViewAction;
    }

    public final List<i> getTabs() {
        return this.tabs;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public /* bridge */ /* synthetic */ boolean isDynamic() {
        return false;
    }

    public final void setFragments(List<? extends FinderHomeTabFragment> list) {
        o.g(list, "<set-?>");
        this.fragments = list;
    }

    public final void setTabContainer(a0 a0Var) {
        o.g(a0Var, "<set-?>");
        this.tabContainer = a0Var;
    }

    public final void setTabViewAction(z zVar) {
        o.g(zVar, "<set-?>");
        this.tabViewAction = zVar;
    }

    public final void setTabs(List<? extends i> list) {
        o.g(list, "<set-?>");
        this.tabs = list;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public a0 tabContainer() {
        return this.tabContainer;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public z tabViewAction() {
        return this.tabViewAction;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List<i> tabs() {
        return this.tabs;
    }
}
