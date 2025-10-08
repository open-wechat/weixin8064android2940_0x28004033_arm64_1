package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.al2;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/loader/FinderAtFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/in;", "Lcom/tencent/mm/plugin/finder/feed/hn;", "<init>", "()V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPostPreviewUI extends FinderLoaderFeedUI<FinderAtFeedLoader, com.tencent.mm.plugin.finder.feed.in, com.tencent.mm.plugin.finder.feed.hn> {
    public Intent K;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.hn f103722v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.in f103723w;

    /* renamed from: x, reason: collision with root package name */
    public FinderAtFeedLoader f103724x;

    /* renamed from: u, reason: collision with root package name */
    public final String f103721u = "Finder.FinderPreviewAtTimelineUI";

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f103725y = oh5.h.a(new vg(this));

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f103726z = oh5.h.a(new hg(this));
    public final oh5.g A = oh5.h.a(new rg(this));
    public final oh5.g B = oh5.h.a(new kg(this));
    public final int C = 2;
    public final oh5.g D = oh5.h.a(new ug(this));
    public final int E = is4.a.b(getContext(), 45);
    public final oh5.g F = oh5.h.a(new sg(this));
    public final oh5.g G = oh5.h.a(new ig(this));
    public final oh5.g H = oh5.h.a(new jg(this));
    public final oh5.g I = oh5.h.a(new gg(this));

    /* renamed from: J, reason: collision with root package name */
    public final oh5.g f103720J = oh5.h.a(new tg(this));
    public boolean L = true;
    public boolean M = true;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        if (c7() == 1) {
            return ((Boolean) ((oh5.n) this.A).getValue()).booleanValue() ? 62 : 63;
        }
        return 13;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6, reason: from getter */
    public String getF103721u() {
        return this.f103721u;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderAtFeedLoader finderAtFeedLoader = this.f103724x;
        if (finderAtFeedLoader != null) {
            return finderAtFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.hn hnVar = this.f103722v;
        if (hnVar != null) {
            return hnVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.in inVar = this.f103723w;
        if (inVar != null) {
            return inVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        getController().W0(this, getResources().getColor(R.color.a9e));
        com.tencent.mm.ui.t0.a(this, false);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_IS_FULLSCREEN", false);
        this.L = booleanExtra;
        int i16 = this.E;
        if (booleanExtra) {
            e7().setText(getString(R.string.evy));
            b7().setPadding(0, f7(), 0, 0);
            View viewB7 = b7();
            ViewGroup.LayoutParams layoutParams = b7().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = View.MeasureSpec.makeMeasureSpec(i16 + f7(), 1073741824);
            viewB7.setLayoutParams(marginLayoutParams);
            View viewD7 = d7();
            ViewGroup.LayoutParams layoutParams2 = d7().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = 0;
            viewD7.setLayoutParams(marginLayoutParams2);
        } else {
            e7().setText(getString(R.string.h0n));
            b7().setPadding(0, f7(), 0, 0);
            View viewB72 = b7();
            ViewGroup.LayoutParams layoutParams3 = b7().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams3.height = View.MeasureSpec.makeMeasureSpec(f7() + i16, 1073741824);
            viewB72.setLayoutParams(marginLayoutParams3);
            View viewD72 = d7();
            ViewGroup.LayoutParams layoutParams4 = d7().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
            marginLayoutParams4.topMargin = f7() + i16;
            viewD72.setLayoutParams(marginLayoutParams4);
        }
        byte b16 = this.L || com.tencent.mm.ui.oj.C();
        oh5.g gVar = this.G;
        oh5.g gVar2 = this.I;
        if (b16 == true) {
            e7().setBackground(is4.a.i(getContext(), R.drawable.f38596ab3));
            ((WeImageView) ((oh5.n) gVar2).getValue()).setIconColor(-1);
            b7().setBackground(new ColorDrawable(0));
            d7().setBackgroundResource(R.color.f35355w);
            ((View) ((oh5.n) gVar).getValue()).setBackgroundResource(R.color.f35355w);
            setNavigationbarColor(-16777216);
            getController().O0(true);
        } else {
            e7().setBackground(is4.a.i(getContext(), R.drawable.f38595ab2));
            ((WeImageView) ((oh5.n) gVar2).getValue()).setIconColor(-16777216);
            b7().setBackground(new ColorDrawable(getResources().getColor(R.color.BW_93)));
            d7().setBackgroundResource(R.color.f35393an);
            ((View) ((oh5.n) gVar).getValue()).setBackgroundResource(R.color.UN_BW_93);
            setNavigationbarColor(-1);
            getController().O0(com.tencent.mm.ui.oj.C());
        }
        this.M = getIntent().getBooleanExtra("KEY_ENABLE_SWITCH_PREVIEW_MODE", true);
        e7().setVisibility(this.M ? 0 : 4);
        ((WeImageView) ((oh5.n) gVar2).getValue()).setOnClickListener(new lg(this));
        e7().setOnClickListener(new mg(this));
        StringBuilder sb6 = new StringBuilder("[initOnCreate] username=");
        oh5.g gVar3 = this.f103725y;
        sb6.append((String) ((oh5.n) gVar3).getValue());
        sb6.append(" fromScene=");
        sb6.append(c7());
        com.tencent.mm.sdk.platformtools.m2.j(this.f103721u, sb6.toString(), null);
        if (c7() == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21206, Integer.valueOf(kotlin.jvm.internal.o.b((String) ((oh5.n) gVar3).getValue(), np2.c.e(this)) ? 1 : 0), 2);
        }
        boolean zBooleanValue = ((Boolean) ((oh5.n) this.A).getValue()).booleanValue();
        String str = (String) ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(str, "<get-username>(...)");
        int i17 = this.C;
        int iC7 = c7();
        oh5.g gVar4 = this.f103726z;
        com.tencent.mm.plugin.finder.feed.hn hnVar = new com.tencent.mm.plugin.finder.feed.hn(this, zBooleanValue, str, i17, iC7, (al2) ((oh5.n) gVar4).getValue());
        this.f103722v = hnVar;
        this.f103723w = new com.tencent.mm.plugin.finder.feed.in(this, hnVar, this.C, getA(), c7() != 1);
        View viewFindViewById = findViewById(R.id.imf);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = findViewById(R.id.fwp);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.finder.feed.in inVar = this.f103723w;
        if (inVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        inVar.l().post(new ng(this));
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.C;
        String str2 = (String) ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(str2, "<get-username>(...)");
        FinderAtFeedLoader finderAtFeedLoader = new FinderAtFeedLoader(m0Var, str2, (al2) ((oh5.n) gVar4).getValue());
        finderAtFeedLoader.initFromCache(getIntent());
        finderAtFeedLoader.f113904g = new og(this);
        finderAtFeedLoader.f113905h = new pg(this);
        finderAtFeedLoader.setInitDone(new qg(finderAtFeedLoader, this));
        this.f103724x = finderAtFeedLoader;
    }

    public final View b7() {
        return (View) ((oh5.n) this.H).getValue();
    }

    public final int c7() {
        return ((Number) ((oh5.n) this.B).getValue()).intValue();
    }

    public final View d7() {
        return (View) ((oh5.n) this.F).getValue();
    }

    public final TextView e7() {
        return (TextView) ((oh5.n) this.f103720J).getValue();
    }

    public final int f7() {
        return ((Number) ((oh5.n) this.D).getValue()).intValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b68;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar, reason: from getter */
    public boolean getL() {
        return this.L;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        getWindow().addFlags(67108864);
        this.K = getIntent();
        super.onCreate(bundle);
    }
}
