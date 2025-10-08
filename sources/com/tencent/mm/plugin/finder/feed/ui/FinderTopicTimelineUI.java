package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderProfileChangeFeedEvent;
import com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$TopicLoader;
import com.tencent.mm.plugin.finder.feed.g10;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.u00;
import java.util.HashSet;
import kotlin.Metadata;
import wq4.a72;
import wq4.hm2;
import wq4.ss0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedSupportSlideUI;", "Lcom/tencent/mm/plugin/finder/feed/FinderTopicTimelineUIContract$TopicLoader;", "Lcom/tencent/mm/plugin/finder/feed/g10;", "Lcom/tencent/mm/plugin/finder/feed/u00;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTopicTimelineUI extends FinderLoaderFeedSupportSlideUI<FinderTopicTimelineUIContract$TopicLoader, g10, u00> {
    public u00 A;
    public g10 B;
    public FinderTopicTimelineUIContract$TopicLoader C;
    public int E;
    public long F;
    public com.tencent.mm.protobuf.g G;
    public ss0 H;
    public a72 I;

    /* renamed from: J */
    public com.tencent.mm.protobuf.g f103843J;
    public hm2 M;
    public FinderProfileChangeFeedEvent N;
    public String P;
    public boolean Q;
    public boolean R;

    /* renamed from: z */
    public final String f103844z = "Finder.FinderTopicTimelineUI";
    public String D = "";
    public final int K = 9;
    public final int L = 2;
    public final tl S = new tl(this);

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        int intExtra = getIntent().getIntExtra("key_topic_type", 1);
        if (intExtra == 1) {
            return 9;
        }
        if (intExtra == 7) {
            return 60;
        }
        if (intExtra == 18) {
            return 196;
        }
        if (intExtra == 4) {
            return 52;
        }
        if (intExtra != 5) {
            return intExtra != 15 ? intExtra != 16 ? 27 : 172 : x51.f.CTRL_INDEX;
        }
        return 64;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    public BaseFinderFeedLoader d7() {
        FinderTopicTimelineUIContract$TopicLoader finderTopicTimelineUIContract$TopicLoader = this.C;
        if (finderTopicTimelineUIContract$TopicLoader != null) {
            return finderTopicTimelineUIContract$TopicLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    public com.tencent.mm.plugin.finder.feed.ji e7() {
        u00 u00Var = this.A;
        if (u00Var != null) {
            return u00Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    public com.tencent.mm.plugin.finder.feed.mi g7() {
        g10 g10Var = this.B;
        if (g10Var != null) {
            return g10Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b_s;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x01bd  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h7() {
        /*
            Method dump skipped, instructions count: 958
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI.h7():void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(R.anim.ea, R.anim.e6);
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        g10 g10Var = this.B;
        if (g10Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        g10Var.getRecyclerView().U0(this.S);
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPause() {
        /*
            r17 = this;
            r0 = r17
            super.onPause()
            int r1 = r0.E
            yc2.u1 r2 = yc2.u1.f434586f
            ux1.i r3 = ux1.o.f376758a
            r3 = 1
            ux1.o.f376769l = r3
            r4 = 0
            r5 = 2
            if (r5 != r1) goto L15
            ux1.o.f376769l = r3
            goto L1e
        L15:
            if (r3 != r1) goto L1e
            yc2.u1 r2 = yc2.u1.f434587g
            ux1.o.f376769l = r4
            java.lang.String r1 = "9"
            goto L20
        L1e:
            java.lang.String r1 = "27"
        L20:
            h65.b r1 = h65.j.c(r2, r1)
            java.lang.Class<pp2.qa> r2 = pp2.qa.class
            bv4.m r2 = bv4.n0.c(r2)
            java.lang.String r5 = "getService(...)"
            kotlin.jvm.internal.o.f(r2, r5)
            r6 = r2
            pp2.qa r6 = (pp2.qa) r6
            com.tencent.mm.plugin.finder.feed.g10 r2 = r0.B
            if (r2 == 0) goto L60
            androidx.recyclerview.widget.RecyclerView r7 = r2.getRecyclerView()
            java.lang.Object r2 = r1.a(r4)
            java.lang.String r4 = "$1(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            r8 = r2
            yc2.u1 r8 = (yc2.u1) r8
            java.lang.Object r1 = r1.a(r3)
            java.lang.String r2 = "$2(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9
            yc2.w r10 = yc2.w.f434644f
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 112(0x70, float:1.57E-43)
            r16 = 0
            pp2.qa.K3(r6, r7, r8, r9, r10, r11, r12, r14, r15, r16)
            return
        L60:
            java.lang.String r1 = "viewCallback"
            kotlin.jvm.internal.o.o(r1)
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI.onPause():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            r17 = this;
            r0 = r17
            super.onResume()
            int r1 = r0.E
            yc2.u1 r2 = yc2.u1.f434586f
            ux1.i r3 = ux1.o.f376758a
            r3 = 1
            ux1.o.f376769l = r3
            r4 = 0
            r5 = 2
            if (r5 != r1) goto L15
            ux1.o.f376769l = r3
            goto L1e
        L15:
            if (r3 != r1) goto L1e
            yc2.u1 r2 = yc2.u1.f434587g
            ux1.o.f376769l = r4
            java.lang.String r1 = "9"
            goto L20
        L1e:
            java.lang.String r1 = "27"
        L20:
            h65.b r1 = h65.j.c(r2, r1)
            java.lang.Class<pp2.qa> r2 = pp2.qa.class
            bv4.m r2 = bv4.n0.c(r2)
            java.lang.String r5 = "getService(...)"
            kotlin.jvm.internal.o.f(r2, r5)
            r6 = r2
            pp2.qa r6 = (pp2.qa) r6
            com.tencent.mm.plugin.finder.feed.g10 r2 = r0.B
            if (r2 == 0) goto L60
            androidx.recyclerview.widget.RecyclerView r7 = r2.getRecyclerView()
            java.lang.Object r2 = r1.a(r4)
            java.lang.String r4 = "$1(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            r8 = r2
            yc2.u1 r8 = (yc2.u1) r8
            java.lang.Object r1 = r1.a(r3)
            java.lang.String r2 = "$2(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9
            yc2.w r10 = yc2.w.f434643e
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 112(0x70, float:1.57E-43)
            r16 = 0
            pp2.qa.K3(r6, r7, r8, r9, r10, r11, r12, r14, r15, r16)
            return
        L60:
            java.lang.String r1 = "viewCallback"
            kotlin.jvm.internal.o.o(r1)
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI.onResume():void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.Q && this.R) {
            FinderProfileChangeFeedEvent finderProfileChangeFeedEvent = this.N;
            if (finderProfileChangeFeedEvent != null) {
                finderProfileChangeFeedEvent.e();
            }
            this.N = null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        if (getIntent().getBooleanExtra("key_enable_ringtone_bubble", false)) {
            set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.k6.class)));
        }
        if (getIntent().getBooleanExtra("KEY_FROM_PAID_COLLECTION", false)) {
            set.add(qi2.l.class);
        }
        set.add(qi2.u0.class);
    }
}
