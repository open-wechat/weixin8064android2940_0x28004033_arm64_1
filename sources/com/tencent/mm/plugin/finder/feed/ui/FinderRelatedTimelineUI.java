package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.dq;
import com.tencent.mm.plugin.finder.feed.eq;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderRelatedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;
import wq4.hm2;
import wq4.o41;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderRelatedTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderRelatedLoader;", "Lcom/tencent/mm/plugin/finder/feed/eq;", "Lcom/tencent/mm/plugin/finder/feed/dq;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderRelatedTimelineUI extends FinderLoaderFeedUI<FinderRelatedLoader, eq, dq> {

    /* renamed from: v, reason: collision with root package name */
    public dq f103760v;

    /* renamed from: w, reason: collision with root package name */
    public eq f103761w;

    /* renamed from: x, reason: collision with root package name */
    public FinderRelatedLoader f103762x;

    /* renamed from: z, reason: collision with root package name */
    public o41 f103764z;

    /* renamed from: u, reason: collision with root package name */
    public final String f103759u = "Finder.FinderRelatedTimelineUI";

    /* renamed from: y, reason: collision with root package name */
    public final int f103763y = 2;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        int intExtra = getIntent().getIntExtra("KEY_MORE_ACTION_TYPE", 0);
        if (intExtra != 1) {
            return intExtra != 2 ? 0 : 29;
        }
        return 31;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderRelatedLoader finderRelatedLoader = this.f103762x;
        if (finderRelatedLoader != null) {
            return finderRelatedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        dq dqVar = this.f103760v;
        if (dqVar != null) {
            return dqVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        eq eqVar = this.f103761w;
        if (eqVar != null) {
            return eqVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        String stringExtra = getIntent().getStringExtra("KEY_TITLE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMMTitle(stringExtra);
        o41 o41Var = new o41();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_REQUEST_PB");
        if (byteArrayExtra == null) {
            o41Var = null;
        } else {
            try {
                o41Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f103764z = o41Var;
        if (o41Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f103759u, "req is null, finish", null);
            finish();
            this.f103764z = new o41();
        }
        int i16 = this.f103763y;
        dq dqVar = new dq(this, i16);
        this.f103760v = dqVar;
        this.f103761w = new eq(this, dqVar, i16, getA());
        o41 o41Var2 = this.f103764z;
        kotlin.jvm.internal.o.d(o41Var2);
        int integer = o41Var2.getInteger(4);
        int a16 = getA();
        o41 o41Var3 = this.f103764z;
        kotlin.jvm.internal.o.d(o41Var3);
        float f16 = o41Var3.getFloat(5);
        o41 o41Var4 = this.f103764z;
        kotlin.jvm.internal.o.d(o41Var4);
        float f17 = o41Var4.getFloat(6);
        o41 o41Var5 = this.f103764z;
        kotlin.jvm.internal.o.d(o41Var5);
        hm2 hm2Var = (hm2) o41Var5.getCustom(11);
        if (hm2Var == null) {
            hm2Var = new hm2();
        }
        FinderRelatedLoader finderRelatedLoader = new FinderRelatedLoader(integer, a16, f16, f17, hm2Var, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderRelatedLoader.initFromCache(getIntent());
        finderRelatedLoader.setInitDone(new mh(this, finderRelatedLoader));
        finderRelatedLoader.f101767h = new nh(this);
        this.f103762x = finderRelatedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        eq eqVar = this.f103761w;
        if (eqVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = eqVar.getRecyclerView().getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            FinderRelatedLoader finderRelatedLoader = this.f103762x;
            if (finderRelatedLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            setResult(-1, finderRelatedLoader.createIntentWithCache((LinearLayoutManager) layoutManager));
        }
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b87;
    }
}
