package q52;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class s implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderItem f333274a;

    public s(FinderItem finderItem) {
        this.f333274a = finderItem;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderObject finderObject;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("FinderModifyFeedHelper", "[refreshModFeed] errType:" + fVar.f66520a + " errCode:" + fVar.f66521b, null);
        wz0 wz0Var = (wz0) fVar.f66523d;
        if (wz0Var == null || (finderObject = (FinderObject) wz0Var.getCustom(2)) == null) {
            return null;
        }
        FinderItem finderItem = this.f333274a;
        finderItem.setFeedObject(finderObject);
        cl2.k.f24702a.n(finderItem, cl2.j.f24695g);
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        feedUpdateEvent.f51600g.f213389a = finderItem.field_id;
        return Boolean.valueOf(feedUpdateEvent.e());
    }
}
