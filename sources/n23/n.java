package n23;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes5.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f308352d;

    /* renamed from: e */
    public final /* synthetic */ String f308353e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar, String str) {
        super(1);
        this.f308352d = tVar;
        this.f308353e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String instanceName = (String) obj;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        t tVar = this.f308352d;
        String serviceName = this.f308353e;
        synchronized (tVar) {
            kotlin.jvm.internal.o.g(serviceName, "serviceName");
            tVar.f308374m.put(instanceName, serviceName);
            m2.j("MagicBrushServerMgr", "hook " + instanceName + "'s canvas event for " + serviceName, null);
        }
        return f0.f319900a;
    }
}
