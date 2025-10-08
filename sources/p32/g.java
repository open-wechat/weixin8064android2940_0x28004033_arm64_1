package p32;

import com.tencent.mm.plugin.finder.config.base.FinderDynConfigMonitor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes6.dex */
public final class g extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f324084e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f324085f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f324086g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Object obj, String expname, di5.a onConfigChanged) {
        super(obj, "SVR", onConfigChanged);
        o.g(expname, "expname");
        o.g(onConfigChanged, "onConfigChanged");
        this.f324084e = expname;
        this.f324085f = oh5.h.a(f.f324083d);
        try {
            a();
            this.f324086g = true;
        } catch (nt0.c e16) {
            m2.j("ConfigItem", "[updateValueFromSvr2] catch AccountNotReadyException, ".concat(oh5.a.b(e16)), null);
            this.f324086g = false;
        }
        FinderDynConfigMonitor finderDynConfigMonitor = FinderDynConfigMonitor.f97301d;
        String key = this.f324084e;
        finderDynConfigMonitor.getClass();
        o.g(key, "key");
        ConcurrentHashMap concurrentHashMap = FinderDynConfigMonitor.f97302e;
        if (concurrentHashMap.containsKey(key)) {
            return;
        }
        concurrentHashMap.put(key, new WeakReference(this));
    }

    @Override // p32.a, p32.e
    public void a() {
        wg0.a aVarS = j1.s(eo4.e.class);
        String str = this.f324084e;
        Object objValueOf = this.f324076a;
        if (aVarS == null || ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b() == null) {
            this.f324079d = objValueOf;
            m2.j("ConfigItem", "[updateValueFromSvr2] keyName:" + str + ", has update to " + this.f324079d, null);
        } else {
            if (objValueOf instanceof Integer) {
                ho.j jVarB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b();
                o.e(objValueOf, "null cannot be cast to non-null type kotlin.Int");
                objValueOf = Integer.valueOf(jVarB.b(str, ((Integer) objValueOf).intValue()));
            } else if (objValueOf instanceof Long) {
                ho.j jVarB2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b();
                o.e(objValueOf, "null cannot be cast to non-null type kotlin.Int");
                objValueOf = (Long) Integer.valueOf(jVarB2.b(str, ((Integer) objValueOf).intValue()));
            } else if (objValueOf instanceof String) {
                String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d(str);
                o.e(objValueOf, "null cannot be cast to non-null type kotlin.String");
                objValueOf = (String) objValueOf;
                boolean z16 = x8.f182599a;
                if (strD != null) {
                    objValueOf = strD;
                }
            }
            this.f324079d = objValueOf;
        }
        m2.j("ConfigItem", "[updateValueFromSvr] keyName:" + str + ", has update to " + this.f324079d, null);
    }

    @Override // p32.a
    public Object c() {
        if (((Number) this.f324085f.getValue()).intValue() == 1 || !this.f324086g) {
            a();
            this.f324086g = true;
        }
        Object obj = this.f324079d;
        return obj == null ? this.f324076a : obj;
    }
}
