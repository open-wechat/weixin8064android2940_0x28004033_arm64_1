package dz0;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import java.util.LinkedList;
import wq4.e01;
import wq4.ua0;

/* loaded from: classes.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b2 f217069d = new b2();

    public b2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e01 resp = (e01) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        LinkedList<ua0> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getDiagnosis_items(...)");
        for (ua0 ua0Var : list) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveNoticeCache", "text: " + ua0Var.getString(1) + ", objectId: " + ua0Var.getLong(0) + ", textIndex: " + ua0Var.getInteger(2), null);
            com.tencent.mm.plugin.finder.feed.model.j1.f102220e.put(Long.valueOf(ua0Var.getLong(0)), ua0Var);
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            dl.ka kaVar = feedUpdateEvent.f51600g;
            kaVar.f213390b = 32;
            kaVar.f213389a = ua0Var.getLong(0);
            feedUpdateEvent.e();
        }
        return oh5.f0.f319900a;
    }
}
