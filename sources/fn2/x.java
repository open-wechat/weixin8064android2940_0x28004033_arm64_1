package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f232197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f232199f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dm.g f232200g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, String str, String str2, dm.g gVar) {
        super(0);
        this.f232197d = yVar;
        this.f232198e = str;
        this.f232199f = str2;
        this.f232200g = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        y yVar = this.f232197d;
        ConcurrentHashMap concurrentHashMap = yVar.f232201a;
        String str = this.f232198e;
        e eVar = (e) concurrentHashMap.remove(str);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        ConcurrentHashMap concurrentHashMap2 = yVar.f232201a;
        String str2 = this.f232199f;
        if (eVar != null) {
            m2.j("FinderNetworkFlowReport", "PRELOAD_stopPreload " + eVar.Q + ' ' + str2 + " mediaId:" + str + " size:" + concurrentHashMap2.size(), null);
            d dVar = e.V;
            dm.g gVar = this.f232200g;
            dVar.e(eVar, gVar);
            long j16 = gVar.field_recvedTotalBytes;
            eVar.f232051j = j16;
            yVar.c(j16);
            yVar.f(eVar, "stopPreload");
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("FinderNetworkFlowReport", "PRELOAD_stopPreload hit null mediaId:" + str + ' ' + str2 + " return for size:" + concurrentHashMap2.size() + " list:", null);
        }
        return f0Var2;
    }
}
