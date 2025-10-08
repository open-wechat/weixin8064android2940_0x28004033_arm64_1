package com.tencent.mm.plugin.finder.gallery;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dl.ha;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import kotlin.Metadata;
import wq4.al2;
import wq4.py0;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/gallery/FinderGalleryFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderBaseGridFeedFragment;", "Lcom/tencent/mm/plugin/finder/gallery/v0;", "Lcom/tencent/mm/plugin/finder/gallery/a0;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderGalleryFragment extends FinderBaseGridFeedFragment<v0, a0> {
    public static final /* synthetic */ int B = 0;
    public final FinderGalleryFragment$feedProgressListener$1 A;

    /* renamed from: u */
    public final d f105494u;

    /* renamed from: v */
    public final boolean f105495v;

    /* renamed from: w */
    public a0 f105496w;

    /* renamed from: x */
    public v0 f105497x;

    /* renamed from: y */
    public FinderGalleryLoader f105498y;

    /* renamed from: z */
    public boolean f105499z;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.gallery.FinderGalleryFragment$feedProgressListener$1] */
    public FinderGalleryFragment(d galleryConfig, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(galleryConfig, "galleryConfig");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.A = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.gallery.FinderGalleryFragment$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                int i17 = FinderGalleryFragment.B;
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                m2.j("Finder.FinderGalleryFragment", sb6.toString(), null);
                FinderGalleryLoader finderGalleryLoader = this.f105500d.f105498y;
                if (finderGalleryLoader != null) {
                    finderGalleryLoader.updateProgressByLocalId(haVar.f213014a);
                    return true;
                }
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
        };
        this.f105494u = galleryConfig;
        this.f105495v = z16;
        this.f121580p = i16;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        if (this.f105499z) {
            return;
        }
        this.f105499z = true;
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new q(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public com.tencent.mm.plugin.finder.feed.t0 e0() {
        a0 a0Var = this.f105496w;
        if (a0Var != null) {
            return a0Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public j1 f0() {
        v0 v0Var = this.f105497x;
        if (v0Var != null) {
            return v0Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.ajk;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public void j0(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        final py0 py0Var = new py0();
        py0Var.set(0, Integer.valueOf(this.f121580p));
        d dVar = this.f105494u;
        py0Var.set(1, Integer.valueOf(dVar.f105526a.f105509b));
        a aVar = dVar.f105526a;
        byte[] bArr = aVar.f105510c;
        py0Var.set(2, bArr == null ? null : com.tencent.mm.protobuf.g.b(bArr));
        if (this.f105495v) {
            py0Var.set(3, aVar.f105511d);
        }
        if (this.f121580p == 5) {
            this.f105499z = true;
        }
        MMActivity activity = d0();
        kotlin.jvm.internal.o.g(activity, "activity");
        final al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        FinderGalleryLoader finderGalleryLoader = new FinderGalleryLoader(py0Var, al2VarJ3) { // from class: com.tencent.mm.plugin.finder.gallery.FinderGalleryFragment$initOnCreate$1
            @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, im2.u0
            public void onPostStart(long j16) {
                FinderGalleryFragment finderGalleryFragment = this;
                v0 v0Var = finderGalleryFragment.f105497x;
                if (v0Var == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                View viewP = v0Var.p();
                if (viewP != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryFragment$initOnCreate$1", "onPostStart", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewP, "com/tencent/mm/plugin/finder/gallery/FinderGalleryFragment$initOnCreate$1", "onPostStart", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                v0 v0Var2 = finderGalleryFragment.f105497x;
                if (v0Var2 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                v0Var2.f101166n.setVisibility(0);
                super.onPostStart(j16);
            }
        };
        this.f105498y = finderGalleryLoader;
        finderGalleryLoader.setInitDone(new n(this));
        finderGalleryLoader.f105504f = new o(this);
        MMActivity mMActivityD0 = d0();
        FinderGalleryLoader finderGalleryLoader2 = this.f105498y;
        if (finderGalleryLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        this.f105496w = new a0(mMActivityD0, finderGalleryLoader2, dVar, this.f121580p);
        p pVar = new p(view, d0(), dVar, this.f121580p);
        this.f105497x = pVar;
        a0 a0Var = this.f105496w;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        pVar.f101168p = a0Var;
        alive();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dead();
    }
}
