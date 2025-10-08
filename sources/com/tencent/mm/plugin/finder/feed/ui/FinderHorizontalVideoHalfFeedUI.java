package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.shadow.core.common.HostConstants;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/yb;", "Lcom/tencent/mm/plugin/finder/feed/xb;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderHorizontalVideoHalfFeedUI extends FinderLoaderFeedUI<BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.yb, com.tencent.mm.plugin.finder.feed.xb> {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f103483y = 0;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.xb f103484u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.yb f103485v;

    /* renamed from: w, reason: collision with root package name */
    public FinderFeedShareRelativeListLoader f103486w;

    /* renamed from: x, reason: collision with root package name */
    public BaseFinderFeed f103487x;

    public static final void b7(FinderHorizontalVideoHalfFeedUI finderHorizontalVideoHalfFeedUI, boolean z16) {
        finderHorizontalVideoHalfFeedUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderHalfScreenUI", "showRetryTips ifShow:" + z16, null);
        View viewFindViewById = finderHorizontalVideoHalfFeedUI.findViewById(R.id.m2d);
        if (viewFindViewById != null) {
            if (!z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new w5(finderHorizontalVideoHalfFeedUI, viewFindViewById));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 162;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f103486w;
        if (finderFeedShareRelativeListLoader != null) {
            return finderFeedShareRelativeListLoader;
        }
        kotlin.jvm.internal.o.o(HostConstants.LOADER_APPID);
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.xb xbVar = this.f103484u;
        if (xbVar != null) {
            return xbVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.yb ybVar = this.f103485v;
        if (ybVar != null) {
            return ybVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        FinderItem finderItemH;
        setMMTitle("");
        setBackBtn(new r5(this));
        long longExtra = getIntent().getLongExtra("feed_object_id", 0L);
        String stringExtra = getIntent().getStringExtra("feed_encrypted_object_id");
        String str = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = getIntent().getStringExtra("feed_object_nonceId");
        String str2 = stringExtra2 != null ? stringExtra2 : "";
        if (longExtra != 0 && (finderItemH = cl2.k.f24702a.h(longExtra)) != null) {
            StringBuilder sb6 = new StringBuilder("use cache cacheTime=");
            long j16 = 1000;
            sb6.append(qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, finderItemH.getTimestamps() / j16));
            sb6.append(", cacheTime=");
            sb6.append(finderItemH.getTimestamps());
            sb6.append(" current=");
            sb6.append(qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, nt0.kc.c() / j16));
            sb6.append(", urlValidDuration=");
            sb6.append(finderItemH.getFeedObject().getUrlValidDuration());
            sb6.append('s');
            com.tencent.mm.sdk.platformtools.m2.j("FinderHalfScreenUI", sb6.toString(), null);
            if (finderItemH.getTimestamps() <= 0 || nt0.kc.c() < finderItemH.getTimestamps() + (finderItemH.getFeedObject().getUrlValidDuration() * 1000)) {
                this.f103487x = dl2.t.f214868a.p(finderItemH);
            }
        }
        if (this.f103487x == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderHalfScreenUI", "cache null.show progress", null);
            c7(true);
        } else {
            c7(false);
        }
        int intExtra = getContext().getIntent().getIntExtra("key_reuqest_scene", 31);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = new FinderFeedShareRelativeListLoader(longExtra, str, str2, getIntent().getIntExtra("tab_type", 301), false, intExtra, "", ((jz) d05.z.f207384a.a(context).a(jz.class)).J3(), false, 0, false, false, null, null, null, null, null, null, null, null, 1048320, null);
        finderFeedShareRelativeListLoader.D = new s5(this);
        this.f103486w = finderFeedShareRelativeListLoader;
        com.tencent.mm.plugin.finder.feed.xb xbVar = new com.tencent.mm.plugin.finder.feed.xb(this);
        xbVar.f105202u = longExtra;
        xbVar.f105203v = str2;
        xbVar.f105207z = this.f103487x;
        xbVar.f105204w = str;
        xbVar.A = intExtra;
        xbVar.f105205x = new t5(this, xbVar);
        xbVar.f105206y = new u5(this, xbVar);
        this.f103484u = xbVar;
        this.f103485v = new com.tencent.mm.plugin.finder.feed.yb(this, xbVar, 2, 162);
        ((com.tencent.mm.plugin.finder.viewmodel.component.di) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.di.class)).f126124x = false;
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.sd(this, qq1.a.Finder);
        aVar.ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new v5(this));
    }

    public final void c7(boolean z16) {
        View viewFindViewById = findViewById(R.id.gwj);
        if (viewFindViewById == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderHorizontalVideoHalfFeedUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ak7;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n5.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.c6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.l6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.e6.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.m5.class)));
        set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.g6.class)));
    }
}
