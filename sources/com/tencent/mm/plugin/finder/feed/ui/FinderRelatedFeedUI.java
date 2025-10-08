package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.aq;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderRelatedLoader;
import com.tencent.mm.plugin.finder.feed.zp;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;
import wq4.hm2;
import wq4.o41;
import wq4.p41;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderRelatedFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseGridFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/aq;", "Lcom/tencent/mm/plugin/finder/feed/zp;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderRelatedFeedUI extends FinderBaseGridFeedUI<aq, zp> {

    /* renamed from: q, reason: collision with root package name */
    public zp f103752q;

    /* renamed from: r, reason: collision with root package name */
    public aq f103753r;

    /* renamed from: s, reason: collision with root package name */
    public BaseFinderFeedLoader f103754s;

    /* renamed from: u, reason: collision with root package name */
    public o41 f103756u;

    /* renamed from: v, reason: collision with root package name */
    public p41 f103757v;

    /* renamed from: t, reason: collision with root package name */
    public final int f103755t = 2;

    /* renamed from: w, reason: collision with root package name */
    public String f103758w = "";

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        int intExtra = getIntent().getIntExtra("KEY_MORE_ACTION_TYPE", 0);
        if (intExtra != 1) {
            return intExtra != 2 ? 0 : 28;
        }
        return 30;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        int intExtra = getIntent().getIntExtra("KEY_MORE_ACTION_TYPE", 0);
        return (intExtra == 1 || intExtra == 2) ? 3 : 0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.t0 T6() {
        zp zpVar = this.f103752q;
        if (zpVar != null) {
            return zpVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.j1 U6() {
        aq aqVar = this.f103753r;
        if (aqVar != null) {
            return aqVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void V6() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void W6() {
        o41 o41Var = new o41();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("SECTION_REQ");
        if (byteArrayExtra == null) {
            o41Var = null;
        } else {
            try {
                o41Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f103756u = o41Var;
        p41 p41Var = new p41();
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("SECTION_FIRST_RSP");
        if (byteArrayExtra2 == null) {
            p41Var = null;
        } else {
            try {
                p41Var.parseFrom(byteArrayExtra2);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
            }
        }
        this.f103757v = p41Var;
        if (this.f103756u == null || p41Var == null) {
            StringBuilder sb6 = new StringBuilder("req is null? ");
            sb6.append(this.f103756u == null);
            sb6.append(", rsp is null? ");
            sb6.append(this.f103757v == null);
            sb6.append(", finish");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRelatedFeedUI", sb6.toString(), null);
            finish();
            this.f103756u = new o41();
        }
        String stringExtra = getIntent().getStringExtra("UI_TITLE");
        String str = stringExtra != null ? stringExtra : "";
        this.f103758w = str;
        setMMTitle(str);
        o41 o41Var2 = this.f103756u;
        kotlin.jvm.internal.o.d(o41Var2);
        int integer = o41Var2.getInteger(4);
        int a16 = getA();
        o41 o41Var3 = this.f103756u;
        kotlin.jvm.internal.o.d(o41Var3);
        float f16 = o41Var3.getFloat(5);
        o41 o41Var4 = this.f103756u;
        kotlin.jvm.internal.o.d(o41Var4);
        float f17 = o41Var4.getFloat(6);
        o41 o41Var5 = this.f103756u;
        kotlin.jvm.internal.o.d(o41Var5);
        hm2 hm2Var = (hm2) o41Var5.getCustom(11);
        if (hm2Var == null) {
            hm2Var = new hm2();
        }
        FinderRelatedLoader finderRelatedLoader = new FinderRelatedLoader(integer, a16, f16, f17, hm2Var, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderRelatedLoader.initFromCache(getIntent());
        finderRelatedLoader.f101767h = new lh(this);
        this.f103754s = finderRelatedLoader;
        int a17 = getA();
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103754s;
        if (baseFinderFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        this.f103752q = new zp(this, this.f103755t, a17, baseFinderFeedLoader);
        int i16 = this.f103755t;
        int a18 = getA();
        o41 o41Var6 = this.f103756u;
        kotlin.jvm.internal.o.d(o41Var6);
        aq aqVar = new aq(this, i16, a18, o41Var6, this.f103758w);
        this.f103753r = aqVar;
        zp zpVar = this.f103752q;
        if (zpVar != null) {
            aqVar.N(zpVar);
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b86;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        RecyclerView recyclerView;
        if (i16 == 501 && i17 == -1 && intent != null) {
            zp zpVar = this.f103752q;
            if (zpVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            com.tencent.mm.plugin.finder.feed.j1 j1Var = zpVar.f103192f;
            if (j1Var == null || (recyclerView = j1Var.getRecyclerView()) == null) {
                return;
            }
            j42.a1.t(recyclerView, intent, zpVar.f103191e, true, null);
        }
    }
}
