package t42;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedStickyEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.kc;
import wq4.td2;

/* loaded from: classes2.dex */
public final class h implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public BaseFinderFeedLoader f360945d;

    /* renamed from: e, reason: collision with root package name */
    public int f360946e;

    /* renamed from: f, reason: collision with root package name */
    public Context f360947f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f360948g;

    /* renamed from: h, reason: collision with root package name */
    public BaseFinderFeed f360949h;

    public final void a(Context context, boolean z16, BaseFinderFeed feed) {
        td2 event;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f360947f = context;
        String strE = np2.c.e(context);
        long id6 = feed.getFeedObject().getId();
        FinderObjectDesc objectDesc = feed.getFeedObject().getFeedObject().getObjectDesc();
        long j16 = (objectDesc == null || (event = objectDesc.getEvent()) == null) ? 0L : event.getLong(0);
        int i16 = z16 ? 3 : 4;
        Long lValueOf = Long.valueOf(j16);
        Long lValueOf2 = Long.valueOf(id6);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        g32.u5 u5Var = new g32.u5(i16, lValueOf, strE, lValueOf2, jzVar != null ? jzVar.J3() : null);
        u5Var.M(context, context.getResources().getString(R.string.f9y), 500L);
        rg0.j1.d().g(u5Var);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String string;
        g32.u5 u5Var;
        int i18;
        ArrayList dataListJustForAdapter;
        Object next;
        if (i17 == -4061) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47941f60);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else if (i17 == -4060) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47942f61);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else if (i17 != -4057) {
            if (i17 == 0 && (n1Var instanceof g32.u5) && ((i18 = (u5Var = (g32.u5) n1Var).f235743g) == 3 || i18 == 4)) {
                boolean z16 = i18 == 3;
                Long l16 = u5Var.f235744h;
                long jLongValue = l16 != null ? l16.longValue() : 0L;
                int iE = z16 ? kc.e() : 0;
                FinderItem finderItemH = cl2.k.f24702a.h(jLongValue);
                if (finderItemH != null) {
                    finderItemH.setStickyTime(iE);
                }
                BaseFinderFeedLoader baseFinderFeedLoader = this.f360945d;
                if (baseFinderFeedLoader != null && (dataListJustForAdapter = baseFinderFeedLoader.getDataListJustForAdapter()) != null) {
                    Iterator it = dataListJustForAdapter.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        sf2.j5 j5Var = (sf2.j5) next;
                        kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                        if (((BaseFinderFeed) j5Var).getItemId() == jLongValue) {
                            break;
                        }
                    }
                    sf2.j5 j5Var2 = (sf2.j5) next;
                    if (j5Var2 != null) {
                        ((BaseFinderFeed) j5Var2).getFeedObject().getFinderObject().setStickyTime(iE);
                    }
                }
                FeedStickyEvent feedStickyEvent = new FeedStickyEvent();
                feedStickyEvent.f51599g.f213265a = 1001;
                feedStickyEvent.e();
                Context context = this.f360947f;
                if (context != null) {
                    if (z16) {
                        tw4.u7.f(context, context.getString(R.string.f47943f62), a.f360743a);
                    } else {
                        tw4.u7.f(context, context.getString(R.string.cn7), b.f360785a);
                    }
                }
            }
            string = "";
        } else {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f5z, Integer.valueOf(this.f360946e));
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        if (x8.K0(string)) {
            return;
        }
        tw4.u7.f(com.tencent.mm.sdk.platformtools.a3.f181960a, string, c.f360814a);
    }
}
