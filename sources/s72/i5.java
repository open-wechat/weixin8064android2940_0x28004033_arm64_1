package s72;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e6 f353015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(e6 e6Var) {
        super(0);
        this.f353015d = e6Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem feedObject;
        FinderObject feedObject2;
        BaseFinderFeed baseFinderFeed = this.f353015d.f369882d.f369889h;
        return (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? "" : ah0.v.t(feedObject2.getId());
    }
}
