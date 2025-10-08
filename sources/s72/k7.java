package s72;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z7 f353084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(z7 z7Var) {
        super(0);
        this.f353084d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem feedObject;
        FinderObject feedObject2;
        jp1 liveInfo;
        BaseFinderFeed baseFinderFeed = this.f353084d.f369882d.f369889h;
        return (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? "" : ah0.v.t(liveInfo.getLong(0));
    }
}
