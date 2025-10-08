package com.tencent.mm.plugin.finder.highlight;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.concurrent.CopyOnWriteArrayList;
import pp2.g7;
import xm2.p9;

/* loaded from: classes9.dex */
public final class s extends UIComponent implements g7 {

    /* renamed from: d, reason: collision with root package name */
    public s0 f105628d;

    /* renamed from: e, reason: collision with root package name */
    public FinderLiveHighlightDrawer f105629e;

    /* renamed from: f, reason: collision with root package name */
    public final n f105630f;

    /* renamed from: g, reason: collision with root package name */
    public final j f105631g;

    /* renamed from: h, reason: collision with root package name */
    public p9 f105632h;

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f105633i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        n nVar = new n(getActivity());
        this.f105630f = nVar;
        this.f105631g = new j(nVar);
        this.f105633i = new CopyOnWriteArrayList();
    }

    public final void B3() {
        FinderVideoLayout finderVideoLayout;
        s0 s0Var = this.f105628d;
        if (s0Var != null && (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) != null) {
            p9 p9Var = this.f105632h;
            if (p9Var != null) {
                finderVideoLayout.V(p9Var);
            }
            finderVideoLayout.U();
        }
        this.f105632h = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        FinderLiveHighlightDrawer finderLiveHighlightDrawer = this.f105629e;
        boolean z16 = false;
        if (finderLiveHighlightDrawer != null ? finderLiveHighlightDrawer.q() : false) {
            FinderLiveHighlightDrawer finderLiveHighlightDrawer2 = this.f105629e;
            z16 = true;
            if (finderLiveHighlightDrawer2 != null && finderLiveHighlightDrawer2.q()) {
                finderLiveHighlightDrawer2.n(true);
            }
        }
        return z16;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("Finder.FinderLiveHighlightDrawerUIC", "remove highlight progress listener to drawer, on destroy", null);
        B3();
        this.f105630f.f105615b = null;
        this.f105628d = null;
        FinderLiveHighlightDrawer finderLiveHighlightDrawer = this.f105629e;
        if (finderLiveHighlightDrawer != null) {
            finderLiveHighlightDrawer.b();
        }
        this.f105633i.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        FinderLiveHighlightDrawer finderLiveHighlightDrawer = this.f105629e;
        if (finderLiveHighlightDrawer == null || !finderLiveHighlightDrawer.q()) {
            return;
        }
        if (((Number) ((o32.g) ((oh5.n) a20.Z7).getValue()).p()).intValue() == 1) {
            finderLiveHighlightDrawer.setChangeBackgroundAlpha(false);
            finderLiveHighlightDrawer.setBackgroundColorRes(R.color.a9e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        n nVar = new n(getActivity());
        this.f105630f = nVar;
        this.f105631g = new j(nVar);
        this.f105633i = new CopyOnWriteArrayList();
    }
}
