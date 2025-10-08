package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderEnterSharedCardStruct;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.al2;
import wq4.go2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderAlbumTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderFeedRelTimelineLoader;", "Lcom/tencent/mm/plugin/finder/feed/m9;", "Lcom/tencent/mm/plugin/finder/feed/l9;", "<init>", "()V", "com/tencent/mm/plugin/finder/feed/ui/i", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderAlbumTimelineUI extends FinderLoaderFeedUI<FinderFeedRelTimelineLoader, com.tencent.mm.plugin.finder.feed.m9, com.tencent.mm.plugin.finder.feed.l9> {
    public static final /* synthetic */ int I = 0;

    /* renamed from: x */
    public String f103341x;

    /* renamed from: u */
    public final oh5.g f103338u = oh5.h.a(new w(this));

    /* renamed from: v */
    public final oh5.g f103339v = oh5.h.a(new b0(this));

    /* renamed from: w */
    public final oh5.g f103340w = oh5.h.a(new n(this));

    /* renamed from: y */
    public final oh5.g f103342y = oh5.h.a(new q(this));

    /* renamed from: z */
    public final oh5.g f103343z = oh5.h.a(new z(this));
    public final oh5.g A = oh5.h.a(new a0(this));
    public final oh5.g B = oh5.h.a(new j(this));
    public final oh5.g C = oh5.h.a(new p(this));
    public final oh5.g D = oh5.h.a(new y(this));
    public final oh5.g E = oh5.h.a(new x(this));
    public final oh5.g F = oh5.h.a(new o(this));
    public final int G = 101;
    public final int H = 102;

    public static final al2 b7(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        return (al2) ((oh5.n) finderAlbumTimelineUI.f103340w).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 51;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        return (FinderAlbumTimelineUI$feedLoader$2$1) ((oh5.n) this.F).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        return (com.tencent.mm.plugin.finder.feed.l9) ((oh5.n) this.f103338u).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        return g7();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        String stringExtra = getIntent().getStringExtra("TITLE_WORDING");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f103341x = stringExtra;
        setMMTitle(stringExtra);
        boolean z16 = false;
        if (((Number) ((o32.g) ((oh5.n) a20.f119136n2).getValue()).p()).intValue() == 1) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new r(this));
        }
        go2 go2VarF7 = f7();
        if (go2VarF7 != null) {
            cl2.k kVar = cl2.k.f24702a;
            LinkedList list = go2VarF7.getList(4);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            kVar.a(51, list);
            LinkedList<FinderObject> list2 = go2VarF7.getList(4);
            kotlin.jvm.internal.o.f(list2, "getObject(...)");
            for (FinderObject finderObject : list2) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                kotlin.jvm.internal.o.d(finderObject);
                ((fk2.f3) mVarC).se(finderObject, 51, null);
            }
        }
        i iVarE7 = e7();
        if (iVarE7 != null && iVarE7.f104381a == 3) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            int iIntValue = ((Number) ((oh5.n) this.C).getValue()).intValue();
            String str = (String) ((oh5.n) this.D).getValue();
            kotlin.jvm.internal.o.d(str);
            long jC7 = c7();
            f3Var.getClass();
            FinderEnterSharedCardStruct finderEnterSharedCardStruct = new FinderEnterSharedCardStruct();
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            finderEnterSharedCardStruct.f53865d = finderEnterSharedCardStruct.b("SessionId", strYa != null ? strYa : "", true);
            finderEnterSharedCardStruct.f53866e = iIntValue;
            finderEnterSharedCardStruct.f53867f = 5L;
            finderEnterSharedCardStruct.f53868g = finderEnterSharedCardStruct.b("SourceUsr", str, true);
            finderEnterSharedCardStruct.f53878q = finderEnterSharedCardStruct.b("ColumnId", ah0.v.t(jC7), true);
            finderEnterSharedCardStruct.k();
            f3Var.Dg(finderEnterSharedCardStruct);
        }
        StringBuilder sb6 = new StringBuilder("[initOnCreate] relatedRequest=");
        i iVarE72 = e7();
        sb6.append(iVarE72 != null ? Integer.valueOf(iVarE72.f104381a) : null);
        sb6.append(" getRelatedScene=");
        sb6.append(d7());
        sb6.append(" title=");
        String str2 = this.f103341x;
        if (str2 == null) {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            throw null;
        }
        sb6.append(str2);
        sb6.append(" streamCardId=");
        go2 go2VarF72 = f7();
        sb6.append(ah0.v.t(go2VarF72 != null ? go2VarF72.getLong(14) : 0L));
        sb6.append(" cardId=");
        sb6.append(ah0.v.t(c7()));
        sb6.append(" continueAtTheEnd=");
        go2 go2VarF73 = f7();
        sb6.append(go2VarF73 != null ? Boolean.valueOf(go2VarF73.getBoolean(10)) : null);
        sb6.append(" streamCard cardBuffer=");
        go2 go2VarF74 = f7();
        sb6.append((go2VarF74 != null ? go2VarF74.getByteString(6) : null) != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumTimelineUI", sb6.toString(), null);
        oh5.g gVar = this.F;
        FinderAlbumTimelineUI$feedLoader$2$1 finderAlbumTimelineUI$feedLoader$2$1 = (FinderAlbumTimelineUI$feedLoader$2$1) ((oh5.n) gVar).getValue();
        finderAlbumTimelineUI$feedLoader$2$1.initFromCache(getIntent());
        finderAlbumTimelineUI$feedLoader$2$1.setInitDone(new s(this, finderAlbumTimelineUI$feedLoader$2$1));
        finderAlbumTimelineUI$feedLoader$2$1.f101562t = new t(this);
        finderAlbumTimelineUI$feedLoader$2$1.f101563u = new u(finderAlbumTimelineUI$feedLoader$2$1, this);
        finderAlbumTimelineUI$feedLoader$2$1.f101564v = new v(finderAlbumTimelineUI$feedLoader$2$1, this);
        i iVarE73 = e7();
        if (iVarE73 != null && iVarE73.f104381a == 3) {
            z16 = true;
        }
        if (z16) {
            ((FinderAlbumTimelineUI$feedLoader$2$1) ((oh5.n) gVar).getValue()).requestRefresh();
        }
        FinderAlbumTimelineUI$feedLoader$2$1 finderAlbumTimelineUI$feedLoader$2$12 = (FinderAlbumTimelineUI$feedLoader$2$1) ((oh5.n) gVar).getValue();
        go2 go2VarF75 = f7();
        finderAlbumTimelineUI$feedLoader$2$12.f101554i = go2VarF75 != null ? go2VarF75.getBoolean(10) : true;
    }

    public final long c7() {
        return ((Number) ((oh5.n) this.B).getValue()).longValue();
    }

    public final int d7() {
        return ((Number) ((oh5.n) this.f103342y).getValue()).intValue();
    }

    public final i e7() {
        return (i) ((oh5.n) this.E).getValue();
    }

    public final go2 f7() {
        return (go2) ((oh5.n) this.f103343z).getValue();
    }

    public final com.tencent.mm.plugin.finder.feed.m9 g7() {
        return (com.tencent.mm.plugin.finder.feed.m9) ((oh5.n) this.f103339v).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ai8;
    }
}
