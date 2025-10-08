package sg2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f356011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(FinderItem finderItem) {
        super(0);
        this.f356011d = finderItem;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = new c(this.f356011d);
        ec5.a aVar = new ec5.a(0L, null, null, null, null, null, null, 127, null);
        ec5.c.f220474b = aVar;
        cVar.invoke(aVar);
        StringBuilder sb6 = new StringBuilder("saveCurrentTestRedDot currentRedDotData: ");
        ec5.a aVar2 = ec5.c.f220474b;
        if (aVar2 == null) {
            o.o("currentRedDotData");
            throw null;
        }
        sb6.append(aVar2);
        m2.j("NearbyRedDotGenerate", sb6.toString(), null);
        return f0.f319900a;
    }
}
