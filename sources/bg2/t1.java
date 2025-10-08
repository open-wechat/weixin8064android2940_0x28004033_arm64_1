package bg2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f15630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f15631e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(FinderItem finderItem, u1 u1Var) {
        super(0);
        this.f15630d = finderItem;
        this.f15631e = u1Var;
    }

    @Override // di5.a
    public Object invoke() {
        s1 s1Var = new s1(this.f15630d, this.f15631e);
        ec5.a aVar = new ec5.a(0L, null, null, null, null, null, null, 127, null);
        ec5.c.f220474b = aVar;
        s1Var.invoke(aVar);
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
