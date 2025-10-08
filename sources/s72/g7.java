package s72;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z7 f352983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(z7 z7Var) {
        super(0);
        this.f352983d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem feedObject;
        FinderObject feedObject2;
        BaseFinderFeed baseFinderFeed = this.f352983d.f369882d.f369889h;
        return (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? "" : ah0.v.t(feedObject2.getId());
    }
}
