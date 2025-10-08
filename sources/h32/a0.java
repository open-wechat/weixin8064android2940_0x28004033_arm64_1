package h32;

import com.tencent.mm.plugin.finder.feed.model.b3;
import com.tencent.mm.plugin.finder.feed.model.z2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.q40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g32.k3;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import wq4.d92;

/* loaded from: classes2.dex */
public final class a0 implements k3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f258692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f258693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f258694f;

    public a0(b0 b0Var, int i16, v vVar) {
        this.f258692d = b0Var;
        this.f258693e = i16;
        this.f258694f = vVar;
    }

    @Override // g32.k3
    public void a(com.tencent.mm.plugin.finder.feed.model.e info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        b0 b0Var = this.f258692d;
        int i17 = info.f101924b;
        int i18 = info.f101923a;
        if (i18 == 0 && i17 == 0) {
            b0Var.f258700i.f258832c = info.f101936n;
        }
        m2.j("Finder.FinderLbsFeedFetcher", "[call] onFetchDone... pullType=" + i16, null);
        boolean z16 = info.f101930h != 0;
        z2 z2Var = new z2(i18, i17, info.f101925c);
        LinkedList linkedList = new LinkedList();
        if (!x8.L0(b0Var.f258700i.f258833d)) {
            linkedList.addAll(b0Var.f258700i.f258833d);
            b0Var.f258700i.f258833d.clear();
        }
        for (j5 j5Var : info.f101927e) {
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed feed = (BaseFinderFeed) j5Var;
                kotlin.jvm.internal.o.g(feed, "feed");
                d92 d92Var = new d92();
                d92Var.set(0, 2);
                d92Var.set(3, feed.getFeedObject().getFeedObject());
                q40 q40Var = new q40(d92Var);
                q40Var.f120263b = null;
                FinderItem feedObject = feed.getFeedObject();
                q40Var.f120264c = feedObject;
                q40Var.f120265d = null;
                q40Var.f120267f = feedObject.getMediaType();
                q40Var.f120268g = feedObject.getId();
                linkedList.add(new sf2.i(q40Var));
            }
        }
        z2Var.setIncrementList(linkedList);
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList = z2Var.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        m2.j("Finder.FinderLbsFeedFetcher", sb6.toString(), null);
        z2Var.setPullType(this.f258693e);
        z2Var.setLastBuffer(info.f101936n);
        z2Var.setHasMore(z16);
        ((b3) this.f258694f).a(z2Var);
    }
}
