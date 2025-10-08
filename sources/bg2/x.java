package bg2;

import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveItemConvertFactory;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveItemConvertFactory f15662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory) {
        super(2);
        this.f15662d = nearbyLiveItemConvertFactory;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        FinderItem finderItem = (FinderItem) obj;
        String username = (String) obj2;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        kotlin.jvm.internal.o.g(username, "username");
        bh2.m mVar = bh2.m.f15936a;
        NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory = this.f15662d;
        mVar.a(nearbyLiveItemConvertFactory.baseContext, finderItem, username, nearbyLiveItemConvertFactory.commentScene);
        return oh5.f0.f319900a;
    }
}
