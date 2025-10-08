package pg2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d */
    public final /* synthetic */ y f327067d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar) {
        super(5);
        this.f327067d = yVar;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        String title = (String) obj;
        String videoTabName = (String) obj2;
        String liveTabName = (String) obj3;
        LinkedList tabList = (LinkedList) obj4;
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(videoTabName, "videoTabName");
        kotlin.jvm.internal.o.g(liveTabName, "liveTabName");
        kotlin.jvm.internal.o.g(tabList, "tabList");
        m2.j("NearbyLiveSquareTabLayoutUIC", "fetchTabsInfo title:" + title + " videoTabName:" + videoTabName + " liveTabName:" + liveTabName + " tabList:" + tabList + " isHideTabs:" + zBooleanValue, null);
        ah0.v.V(new s(this.f327067d, title, zBooleanValue, tabList));
        return f0.f319900a;
    }
}
