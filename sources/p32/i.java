package p32;

import bv4.n0;
import com.tencent.mm.plugin.finder.config.base.FinderSvrConfigMonitor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.b0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class i extends a {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f324088e;

    /* renamed from: f, reason: collision with root package name */
    public final b0 f324089f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f324090g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(boolean z16, Object obj, b0 expname, di5.a onConfigChanged) {
        super(obj, "SVR", onConfigChanged);
        o.g(expname, "expname");
        o.g(onConfigChanged, "onConfigChanged");
        this.f324088e = z16;
        this.f324089f = expname;
        this.f324090g = oh5.h.a(h.f324087d);
        a();
        FinderSvrConfigMonitor finderSvrConfigMonitor = FinderSvrConfigMonitor.f97303d;
        String strName = expname.name();
        o.f(strName, "name(...)");
        finderSvrConfigMonitor.getClass();
        ConcurrentHashMap concurrentHashMap = FinderSvrConfigMonitor.f97304e;
        if (concurrentHashMap.containsKey(strName)) {
            return;
        }
        concurrentHashMap.put(strName, new WeakReference(this));
    }

    @Override // p32.a, p32.e
    public void a() {
        boolean z16 = this.f324088e;
        this.f324079d = d(z16);
        m2.j("ConfigItem", "[updateValueFromSvr] isReadWithHit=" + z16 + " keyName:" + this.f324089f.name() + ", has update to " + this.f324079d, null);
    }

    @Override // p32.a
    public void b() {
        d(true);
        m2.j("ConfigItem", "[manualHit] keyName:" + this.f324089f.name() + ", has update to " + this.f324079d, null);
    }

    @Override // p32.a
    public Object c() {
        if (((Number) this.f324090g.getValue()).intValue() == 1) {
            a();
        }
        Object obj = this.f324079d;
        return obj == null ? this.f324076a : obj;
    }

    public final Object d(boolean z16) {
        b0 b0Var = this.f324089f;
        Object obj = this.f324076a;
        if (z16) {
            if (obj instanceof Integer) {
                e0 e0Var = (e0) n0.c(e0.class);
                o.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return Integer.valueOf(((oy1.e) e0Var).sa(b0Var, ((Integer) obj).intValue()));
            }
            if (obj instanceof Long) {
                e0 e0Var2 = (e0) n0.c(e0.class);
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                return Long.valueOf(((oy1.e) e0Var2).Ba(b0Var, ((Long) obj).longValue()));
            }
            if (obj instanceof Boolean) {
                e0 e0Var3 = (e0) n0.c(e0.class);
                o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                return Boolean.valueOf(((oy1.e) e0Var3).Na(b0Var, ((Boolean) obj).booleanValue()));
            }
            if (obj instanceof String) {
                e0 e0Var4 = (e0) n0.c(e0.class);
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                return ((oy1.e) e0Var4).Fa(b0Var, (String) obj, true);
            }
            if (!(obj instanceof Float)) {
                return obj;
            }
            e0 e0Var5 = (e0) n0.c(e0.class);
            o.e(obj, "null cannot be cast to non-null type kotlin.Float");
            return Float.valueOf(((oy1.e) e0Var5).ma(b0Var, ((Float) obj).floatValue()));
        }
        if (obj instanceof Integer) {
            e0 e0Var6 = (e0) n0.c(e0.class);
            o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            return Integer.valueOf(((oy1.e) e0Var6).ob(b0Var, ((Integer) obj).intValue()));
        }
        if (obj instanceof Long) {
            e0 e0Var7 = (e0) n0.c(e0.class);
            o.e(obj, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj).longValue();
            String strFa = ((oy1.e) e0Var7).Fa(b0Var, "", false);
            if (!x8.K0(strFa)) {
                jLongValue = x8.U(strFa, jLongValue);
            }
            return Long.valueOf(jLongValue);
        }
        if (obj instanceof Boolean) {
            e0 e0Var8 = (e0) n0.c(e0.class);
            o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            return Boolean.valueOf(((oy1.e) e0Var8).sb(b0Var, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof String) {
            e0 e0Var9 = (e0) n0.c(e0.class);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            return ((oy1.e) e0Var9).Fa(b0Var, (String) obj, false);
        }
        if (!(obj instanceof Float)) {
            return obj;
        }
        e0 e0Var10 = (e0) n0.c(e0.class);
        o.e(obj, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) obj).floatValue();
        String strFa2 = ((oy1.e) e0Var10).Fa(b0Var, "", false);
        if (!x8.K0(strFa2)) {
            fFloatValue = x8.K(strFa2, fFloatValue);
        }
        return Float.valueOf(fFloatValue);
    }
}
