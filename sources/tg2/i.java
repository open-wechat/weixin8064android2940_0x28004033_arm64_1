package tg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.NewEntranceItemConvertFactory;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewEntranceItemConvertFactory f364332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(NewEntranceItemConvertFactory newEntranceItemConvertFactory) {
        super(2);
        this.f364332d = newEntranceItemConvertFactory;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        FinderItem finderItem = (FinderItem) obj;
        String username = (String) obj2;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        kotlin.jvm.internal.o.g(username, "username");
        bh2.m mVar = bh2.m.f15936a;
        NewEntranceItemConvertFactory newEntranceItemConvertFactory = this.f364332d;
        mVar.a(newEntranceItemConvertFactory.context, finderItem, username, newEntranceItemConvertFactory.commentScene);
        return f0.f319900a;
    }
}
