package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.hr;
import com.tencent.mm.plugin.finder.feed.jr;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseGridFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/jr;", "Lcom/tencent/mm/plugin/finder/feed/hr;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSnsGridFeedUI extends FinderBaseGridFeedUI<jr, hr> {

    /* renamed from: q, reason: collision with root package name */
    public hr f103808q;

    /* renamed from: r, reason: collision with root package name */
    public jr f103809r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f103810s;

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.t0 T6() {
        hr hrVar = this.f103808q;
        if (hrVar != null) {
            return hrVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.j1 U6() {
        jr jrVar = this.f103809r;
        if (jrVar != null) {
            return jrVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void W6() {
        setActionbarColor(getContext().getResources().getColor(R.color.f35353u));
        hideTitleView();
        findViewById(R.id.f39175eh).setOnClickListener(new nj(this));
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102163q;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderProfileFeedLoader finderProfileFeedLoader = new FinderProfileFeedLoader(m0Var, np2.c.e(context), ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), false, false, 0, null, false, 0L, null, 0, null, null, 8184, null);
        finderProfileFeedLoader.setNeedToFilterLiveData(true);
        finderProfileFeedLoader.setFetchEndCallback(new oj(finderProfileFeedLoader, this));
        this.f103808q = new hr(this, 0, 0, finderProfileFeedLoader);
        jr jrVar = new jr(this, 0, 0, false);
        this.f103809r = jrVar;
        hr hrVar = this.f103808q;
        if (hrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        jrVar.f101168p = hrVar;
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context2))) {
            jr jrVar2 = this.f103809r;
            if (jrVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View viewP = jrVar2.p();
            if (viewP != null) {
                View viewFindViewById = viewP.findViewById(R.id.dfl);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) viewP.findViewById(R.id.dfy)).setText(viewP.getContext().getString(R.string.f5m));
                ((TextView) viewP.findViewById(R.id.dfz)).setText(viewP.getContext().getString(R.string.f5n));
                viewP.findViewById(R.id.f40815df5).setOnClickListener(new pj(this));
                View viewFindViewById2 = findViewById(R.id.f39178ek);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderSnsGridFeedUI", "initOnCreate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public final void X6(boolean z16) {
        String str;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context));
        int i16 = zK0 ? R.string.f5n : R.string.f5p;
        fk2.e4 e4Var = fk2.e4.f230297a;
        if (z16) {
            int i17 = zK0 ? 5 : 7;
            String str2 = ((jz) d05.z.f207384a.a(this).a(jz.class)).f126833p;
            str = str2 != null ? str2 : "";
            String string = getContext().getString(i16);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            fk2.e4.a(e4Var, str, i17, string, zK0, false, 0L, 32, null);
        } else {
            jr jrVar = this.f103809r;
            if (jrVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View viewP = jrVar.p();
            boolean z17 = false;
            if (viewP != null && viewP.getVisibility() == 0) {
                z17 = true;
            }
            if (z17) {
                int i18 = zK0 ? 6 : 8;
                String str3 = ((jz) d05.z.f207384a.a(this).a(jz.class)).f126833p;
                str = str3 != null ? str3 : "";
                String string2 = getContext().getString(i16);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                fk2.e4.a(e4Var, str, i18, string2, zK0, false, 0L, 32, null);
            } else {
                String str4 = ((jz) d05.z.f207384a.a(this).a(jz.class)).f126833p;
                fk2.e4.a(e4Var, str4 == null ? "" : str4, 4, null, false, false, 0L, 60, null);
            }
        }
        finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b9k;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        X6(false);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f103810s) {
            finish();
        }
    }
}
