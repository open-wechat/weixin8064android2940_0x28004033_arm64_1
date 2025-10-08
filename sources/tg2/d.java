package tg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.BigBannerItemConvertFactory;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BigBannerItemConvertFactory f364331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BigBannerItemConvertFactory bigBannerItemConvertFactory) {
        super(2);
        this.f364331d = bigBannerItemConvertFactory;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        FinderItem finderItem = (FinderItem) obj;
        String username = (String) obj2;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        kotlin.jvm.internal.o.g(username, "username");
        bh2.m mVar = bh2.m.f15936a;
        BigBannerItemConvertFactory bigBannerItemConvertFactory = this.f364331d;
        mVar.a(bigBannerItemConvertFactory.context, finderItem, username, bigBannerItemConvertFactory.commentScene);
        return f0.f319900a;
    }
}
