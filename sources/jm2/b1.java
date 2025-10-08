package jm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f281070d = new b1();

    public b1() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        FinderItem finderItem = (FinderItem) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        finderItem.setFavFlag(iIntValue);
        finderItem.setFavCount(iIntValue2);
        wb3.d0.a(wb3.d0.b(wb3.d0.c(finderItem.getFeedObject()))).set(3, Integer.valueOf(iIntValue2));
        return oh5.f0.f319900a;
    }
}
