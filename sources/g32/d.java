package g32;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FinderTimelineRefreshEvent;
import java.util.List;
import wq4.jz;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f235399d;

    /* renamed from: e */
    public final /* synthetic */ e f235400e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List list, e eVar) {
        super(0);
        this.f235399d = list;
        this.f235400e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        List<jz> list = this.f235399d;
        for (jz jzVar : list) {
            if (jzVar.getLong(0) != 0) {
                dl2.t.f214868a.b(jzVar.getLong(0));
                FeedDeleteEvent feedDeleteEvent = new FeedDeleteEvent();
                feedDeleteEvent.f51594g.f212690a = jzVar.getLong(0);
                feedDeleteEvent.e();
                com.tencent.mm.sdk.platformtools.m2.j("CgiCheckPrefetch", "onCgiEnd: deleteItem by id " + jzVar.getLong(0), null);
            }
        }
        if (!list.isEmpty()) {
            int size = list.size();
            e eVar = this.f235400e;
            if (size == eVar.f235427u.size()) {
                StringBuilder sb6 = new StringBuilder("onCgiEnd: should trigger refresh, tabType = ");
                int i16 = eVar.f235426t;
                sb6.append(i16);
                com.tencent.mm.sdk.platformtools.m2.j("CgiCheckPrefetch", sb6.toString(), null);
                FinderTimelineRefreshEvent finderTimelineRefreshEvent = new FinderTimelineRefreshEvent();
                finderTimelineRefreshEvent.f51679g.f213585a = i16;
                finderTimelineRefreshEvent.e();
            }
        }
        return oh5.f0.f319900a;
    }
}
