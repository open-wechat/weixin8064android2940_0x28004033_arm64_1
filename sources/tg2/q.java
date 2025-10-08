package tg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.SpecialColumnItemConvertFactory;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import oh5.f0;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpecialColumnItemConvertFactory f364347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(SpecialColumnItemConvertFactory specialColumnItemConvertFactory) {
        super(2);
        this.f364347d = specialColumnItemConvertFactory;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        FinderItem finderItem = (FinderItem) obj;
        String username = (String) obj2;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        kotlin.jvm.internal.o.g(username, "username");
        bh2.m mVar = bh2.m.f15936a;
        SpecialColumnItemConvertFactory specialColumnItemConvertFactory = this.f364347d;
        mVar.a(specialColumnItemConvertFactory.context, finderItem, username, specialColumnItemConvertFactory.commentScene);
        return f0.f319900a;
    }
}
