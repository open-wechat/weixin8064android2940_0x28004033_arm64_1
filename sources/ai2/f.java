package ai2;

import bh2.m;
import com.tencent.mm.plugin.finder.nearby.ui.special.factory.ThemeSmallLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThemeSmallLivingItemConvertFactory f3654d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ThemeSmallLivingItemConvertFactory themeSmallLivingItemConvertFactory) {
        super(2);
        this.f3654d = themeSmallLivingItemConvertFactory;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        FinderItem finderItem = (FinderItem) obj;
        String username = (String) obj2;
        o.g(finderItem, "finderItem");
        o.g(username, "username");
        m mVar = m.f15936a;
        ThemeSmallLivingItemConvertFactory themeSmallLivingItemConvertFactory = this.f3654d;
        mVar.a(themeSmallLivingItemConvertFactory.getContext(), finderItem, username, themeSmallLivingItemConvertFactory.getCommentScene());
        return f0.f319900a;
    }
}
