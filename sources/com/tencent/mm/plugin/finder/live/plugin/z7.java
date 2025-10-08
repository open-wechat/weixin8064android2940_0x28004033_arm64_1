package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.AssetManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public final class z7 extends i implements View.OnClickListener {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f109223p;

    /* renamed from: q, reason: collision with root package name */
    public final String f109224q;

    /* renamed from: r, reason: collision with root package name */
    public final FinderLiveFloatContainer f109225r;

    /* renamed from: s, reason: collision with root package name */
    public final View f109226s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f109227t;

    /* renamed from: u, reason: collision with root package name */
    public final View f109228u;

    /* renamed from: v, reason: collision with root package name */
    public final MMPAGView f109229v;

    /* renamed from: w, reason: collision with root package name */
    public final View f109230w;

    /* renamed from: x, reason: collision with root package name */
    public final WeImageView f109231x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f109232y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f109233z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f109223p = statusMonitor;
        this.f109224q = "Finder.FinderLiveLinkMicStatePlugin";
        FinderLiveFloatContainer finderLiveFloatContainer = (FinderLiveFloatContainer) root.findViewById(R.id.f7d);
        this.f109225r = finderLiveFloatContainer;
        this.f109226s = root.findViewById(R.id.f78);
        this.f109227t = (TextView) root.findViewById(R.id.f7a);
        View viewFindViewById = root.findViewById(R.id.f7_);
        this.f109228u = viewFindViewById;
        MMPAGView mMPAGView = (MMPAGView) root.findViewById(R.id.f7c);
        this.f109229v = mMPAGView;
        this.f109230w = root.findViewById(R.id.f7i);
        this.f109231x = (WeImageView) root.findViewById(R.id.f76);
        finderLiveFloatContainer.setOnClick(new r7(this));
        finderLiveFloatContainer.f();
        viewFindViewById.setOnClickListener(this);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.D));
        AssetManager assets = root.getContext().getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "finder_live_shopping_promoting.pag");
        mMPAGView.setRepeatCount(-1);
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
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
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f7_) {
            aj0.c.e(this.f109223p, aj0.b.f3843y3, null, 2, null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.f433960o = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
