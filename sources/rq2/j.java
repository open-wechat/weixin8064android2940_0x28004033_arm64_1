package rq2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mm_foundation.FlutterMemoryHost;

/* loaded from: classes11.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f348577d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar) {
        super(0);
        this.f348577d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f348577d;
        String str = oVar.f348591j;
        StringBuilder sb6 = new StringBuilder("releaseGPUResource, isActive:");
        bd0.q qVar = oVar.f348582a;
        sb6.append(qVar.f14404k);
        sb6.append(" refCount:");
        sb6.append(qVar.g());
        m2.j(str, sb6.toString(), null);
        if (qVar.f14404k && qVar.g() == 0) {
            g gVar = new g(oVar);
            bd0.z zVar = qVar.f14406m;
            zVar.getClass();
            if (zVar.f14451d == null) {
                gVar.invoke(null);
            }
            FlutterMemoryHost flutterMemoryHost = zVar.f14451d;
            if (flutterMemoryHost != null) {
                flutterMemoryHost.getMemInfo(new bd0.y(gVar));
            }
            bd0.g gVar2 = new bd0.g(new i(oVar));
            zVar.getClass();
            if (zVar.f14451d == null) {
                gVar2.invoke(Boolean.FALSE);
            }
            FlutterMemoryHost flutterMemoryHost2 = zVar.f14451d;
            if (flutterMemoryHost2 != null) {
                flutterMemoryHost2.freeImageCache(new bd0.x(gVar2));
            }
        }
        return oh5.f0.f319900a;
    }
}
