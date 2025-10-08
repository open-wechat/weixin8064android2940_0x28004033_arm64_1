package com.tencent.mm.plugin.finder.member.ui;

import ah0.v;
import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import b32.h;
import bv4.m;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.kl;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberTimelineLoader;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.feed.nl;
import com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI;
import com.tencent.mm.plugin.finder.member.preview.j;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import ff2.b;
import fk2.f3;
import hf2.y0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kf2.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mf2.o0;
import mf2.p0;
import mf2.q0;
import mf2.r0;
import p55.d;
import ph5.h0;
import sf2.j5;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderMemberTimelineLoader;", "Lcom/tencent/mm/plugin/finder/feed/nl;", "Lcom/tencent/mm/plugin/finder/feed/kl;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes2.dex */
public final class FinderMemberTimelineUI extends FinderLoaderFeedUI<FinderMemberTimelineLoader, nl, kl> {
    public int C;
    public int D;
    public int E;
    public int G;

    /* renamed from: u, reason: collision with root package name */
    public kl f114500u;

    /* renamed from: v, reason: collision with root package name */
    public nl f114501v;

    /* renamed from: w, reason: collision with root package name */
    public FinderMemberTimelineLoader f114502w;

    /* renamed from: x, reason: collision with root package name */
    public View f114503x;

    /* renamed from: y, reason: collision with root package name */
    public final int f114504y = 2;

    /* renamed from: z, reason: collision with root package name */
    public String f114505z = "";
    public String A = "";
    public int B = -1;
    public String F = "";
    public int H = -1;
    public final q0 I = new q0(this);

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        if (this.B == -1) {
            this.B = getIntent().getIntExtra("key_finder_member_visitor_status", 0);
        }
        if (this.H == -1) {
            this.H = getIntent().getIntExtra("key_finder_member_feed_type", 0);
        }
        if (this.B == 0) {
            if (this.H == 1) {
                return 259;
            }
            return CdnLogic.kAppTypeFestivalVideo;
        }
        if (this.H == 1) {
            return CdnLogic.kAppTypeFestivalImage;
        }
        return 256;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderMemberTimelineLoader finderMemberTimelineLoader = this.f114502w;
        if (finderMemberTimelineLoader != null) {
            return finderMemberTimelineLoader;
        }
        o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public ji V6() {
        kl klVar = this.f114500u;
        if (klVar != null) {
            return klVar;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public mi X6() {
        nl nlVar = this.f114501v;
        if (nlVar != null) {
            return nlVar;
        }
        o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        ArrayList arrayList;
        ArrayList<j5> arrayList2;
        getWindow().addFlags(8192);
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f114505z = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_finder_member_ticket");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.A = stringExtra2;
        this.B = getIntent().getIntExtra("key_finder_member_visitor_status", 0);
        this.H = getIntent().getIntExtra("key_finder_member_feed_type", 0);
        this.C = getIntent().getIntExtra("key_member_price", 0);
        this.D = getIntent().getIntExtra("key_member_subscribe_price", 0);
        this.E = getIntent().getIntExtra("key_enable_member_subscribe", 0);
        String stringExtra3 = getIntent().getStringExtra("key_member_title");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.F = stringExtra3;
        int intExtra = getIntent().getIntExtra("key_remain_feed_count", 0);
        this.G = getIntent().getIntExtra("key_member_preview_mode", 0);
        setMMTitle("");
        View viewFindViewById = findViewById(R.id.f40819dg3);
        o.f(viewFindViewById, "findViewById(...)");
        this.f114503x = viewFindViewById;
        if (this.f114505z.length() == 0) {
            finish();
            return;
        }
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        j jVar = (j) zVar.a(context).a(j.class);
        String username = this.f114505z;
        int i16 = this.C;
        int i17 = this.D;
        int i18 = this.E;
        String title = this.F;
        int i19 = this.H;
        int i26 = this.G;
        jVar.getClass();
        o.g(username, "username");
        o.g(title, "title");
        jVar.f114318h = username;
        Activity context2 = jVar.getContext();
        o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) zVar.a((AppCompatActivity) context2).a(jz.class) : null;
        jVar.f114317g = new o40(jzVar != null ? jzVar.f126830m : -1, null, false, jVar.f114318h, 6, null);
        jVar.f114319i = i16;
        jVar.f114320m = i17;
        jVar.f114321n = i18;
        jVar.f114326s = i26;
        jVar.f114322o = title;
        jVar.f114323p = h.f11556a.b(jVar.f114318h);
        jVar.f114324q = i19;
        jVar.f114325r = intExtra;
        kl klVar = new kl(this, this.f114504y, this.f114505z, this.B, this.H);
        this.f114500u = klVar;
        this.f114501v = new nl(this, klVar, this.f114504y, getA());
        FinderMemberTimelineLoader finderMemberTimelineLoader = new FinderMemberTimelineLoader(((jz) zVar.a(this).a(jz.class)).J3(), this.f114505z, this.A, this.H);
        finderMemberTimelineLoader.initFromCache(getIntent());
        if (this.B == 0 && finderMemberTimelineLoader.getInitPos() == 0) {
            v.V(new r0(this));
        }
        s9 cache = finderMemberTimelineLoader.getCache();
        if (cache != null && (arrayList2 = cache.f102466a) != null) {
            for (j5 j5Var : arrayList2) {
                o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.h() != -18) {
                    m mVarC = n0.c(f3.class);
                    o.f(mVarC, "getService(...)");
                    ((f3) mVarC).se(baseFinderFeed.getFeedObject().getFeedObject(), getA(), null);
                } else {
                    nl nlVar = this.f114501v;
                    if (nlVar == null) {
                        o.o("viewCallback");
                        throw null;
                    }
                    nlVar.f102713s = true;
                }
            }
        }
        s9 cache2 = finderMemberTimelineLoader.getCache();
        if (cache2 != null && (arrayList = cache2.f102466a) != null) {
            h0.A(arrayList, mf2.n0.f304814d);
        }
        finderMemberTimelineLoader.setInitDone(new o0(this, finderMemberTimelineLoader));
        finderMemberTimelineLoader.f101663g = new p0(this);
        this.f114502w = finderMemberTimelineLoader;
        s9 cache3 = finderMemberTimelineLoader.getCache();
        ArrayList arrayList3 = cache3 != null ? cache3.f102466a : null;
        nl nlVar2 = this.f114501v;
        if (nlVar2 == null) {
            o.o("viewCallback");
            throw null;
        }
        if (nlVar2.f102713s || intExtra <= 0 || this.B != 0 || arrayList3 == null) {
            return;
        }
        arrayList3.add(new c(this.f114505z, this.F, new FinderItem(), this.H));
        nl nlVar3 = this.f114501v;
        if (nlVar3 == null) {
            o.o("viewCallback");
            throw null;
        }
        nlVar3.f102713s = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b2z;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSetO0 = ph5.n0.O0(super.importUIComponents());
        hashSetO0.add(b.class);
        hashSetO0.add(y0.class);
        hashSetO0.add(j.class);
        return hashSetO0;
    }
}
