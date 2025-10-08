package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h8 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final View f106835p;

    /* renamed from: q, reason: collision with root package name */
    public final View f106836q;

    /* renamed from: r, reason: collision with root package name */
    public final View f106837r;

    /* renamed from: s, reason: collision with root package name */
    public final View f106838s;

    /* renamed from: t, reason: collision with root package name */
    public final View f106839t;

    /* renamed from: u, reason: collision with root package name */
    public final View f106840u;

    /* renamed from: v, reason: collision with root package name */
    public final View f106841v;

    /* renamed from: w, reason: collision with root package name */
    public final String f106842w;

    /* renamed from: x, reason: collision with root package name */
    public final String f106843x;

    /* renamed from: y, reason: collision with root package name */
    public final String f106844y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106835p = root.findViewById(R.id.elj);
        this.f106836q = root.findViewById(R.id.elg);
        this.f106837r = root.findViewById(R.id.elm);
        this.f106838s = root.findViewById(R.id.ela);
        View viewFindViewById = root.findViewById(R.id.mbs);
        this.f106839t = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.lca);
        this.f106840u = viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.p_3);
        this.f106841v = viewFindViewById3;
        this.f106842w = "anchorlive.bottom.tools.screenshare";
        this.f106843x = "anchorlive.bottom.tools.link";
        this.f106844y = "anchorlive.bottom.tools.vote";
        oh5.h.a(new g8(root));
        if (!v0()) {
            root.post(new d8(root));
        }
        root.setTranslationY(com.tencent.mm.ui.nk.b(root.getContext()).y);
        root.setOnClickListener(new e8(this));
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.tools.screenshare", viewFindViewById, null, null, 24, null);
        Object context2 = root.getContext();
        xc2.e.l(eVar, context2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context2 : null, "anchorlive.bottom.tools.link", viewFindViewById2, null, null, 24, null);
        Object context3 = root.getContext();
        xc2.e.l(eVar, context3 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context3 : null, "anchorlive.bottom.tools.vote", viewFindViewById3, null, null, 24, null);
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        s1();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        xc2.e eVar = xc2.e.f422337a;
        eVar.e(this.f106842w, false);
        eVar.e(this.f106843x, false);
        eVar.e(this.f106844y, false);
        this.f3734d.animate().translationY(com.tencent.mm.ui.nk.b(r0.getContext()).y).setDuration(200L).setListener(new f8(this)).start();
    }
}
