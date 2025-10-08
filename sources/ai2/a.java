package ai2;

import bh2.m;
import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeLargeLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class a extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThemeLargeLivingItemConvertFactory f3651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ThemeLargeLivingItemConvertFactory themeLargeLivingItemConvertFactory) {
        super(2);
        this.f3651d = themeLargeLivingItemConvertFactory;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        FinderItem finderItem = (FinderItem) obj;
        String username = (String) obj2;
        o.g(finderItem, "finderItem");
        o.g(username, "username");
        m mVar = m.f15936a;
        ThemeLargeLivingItemConvertFactory themeLargeLivingItemConvertFactory = this.f3651d;
        mVar.a(themeLargeLivingItemConvertFactory.getContext(), finderItem, username, themeLargeLivingItemConvertFactory.getCommentScene());
        return f0.f319900a;
    }
}
