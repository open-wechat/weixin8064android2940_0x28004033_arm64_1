package fi2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f229555d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderItem finderItem) {
        super(0);
        this.f229555d = finderItem;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = new m(this.f229555d);
        ec5.a aVar = new ec5.a(0L, null, null, null, null, null, null, 127, null);
        ec5.c.f220474b = aVar;
        mVar.invoke(aVar);
        StringBuilder sb6 = new StringBuilder("saveCurrentTestRedDot currentRedDotData: ");
        ec5.a aVar2 = ec5.c.f220474b;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("currentRedDotData");
            throw null;
        }
        sb6.append(aVar2);
        m2.j("NearbyRedDotGenerate", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
