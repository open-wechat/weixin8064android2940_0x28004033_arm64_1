package n23;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import b43.v0;
import b43.w0;
import com.tencent.mm.plugin.magicbrush.core.MagicBrushServiceContextBase;
import com.tencent.mm.plugin.magicbrush.core.MagicBrushServiceContextMainProcess;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.plugin.magicbrush.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import p23.r0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class k extends t3 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f308345d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f308346e;

    /* renamed from: f, reason: collision with root package name */
    public long f308347f;

    /* renamed from: g, reason: collision with root package name */
    public e4 f308348g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f308349h;

    /* renamed from: i, reason: collision with root package name */
    public final j f308350i;

    public k(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f308345d = context;
        this.f308346e = new ConcurrentHashMap();
        this.f308350i = new j(this);
    }

    public static final void c(k kVar) {
        kVar.getClass();
        m2.j("MagicBrushClientMgr", "start bind service", null);
        if (kVar.f308347f == 0) {
            kVar.f308347f = System.currentTimeMillis();
        }
        oh5.l lVar = !w0.f11921a.a(v0.f11918d) ? new oh5.l(MagicBrushServiceContextBase.class, z9.f182655g) : new oh5.l(MagicBrushServiceContextMainProcess.class, z9.f182649a);
        Class cls = (Class) lVar.f319907d;
        String str = (String) lVar.f319908e;
        Context context = kVar.f308345d;
        context.bindService(new Intent(context, (Class<?>) cls), kVar.f308350i, 65);
        p4.f139364h = str;
    }

    public static final void d(k kVar, boolean z16) {
        kVar.getClass();
        m2.j("MagicBrushClientMgr", "onServerMgrLost " + z16, null);
        if (z16 || kVar.f308348g != null) {
            kVar.f308348g = null;
            kVar.f308349h = null;
            p4.f139359c = false;
            if (z16) {
                kVar.f308347f = 0L;
                Collection<r0> collectionValues = kVar.f308346e.values();
                kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                for (r0 r0Var : collectionValues) {
                    r0Var.getClass();
                    r0Var.z(new p23.b(r0Var));
                }
            }
            try {
                kVar.f308345d.unbindService(kVar.f308350i);
            } catch (IllegalArgumentException e16) {
                m2.e("MagicBrushClientMgr", "unbind error: " + e16, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void A7(String instanceName, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.p(i16, z16);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void Af(String instanceName, int i16, int i17, int i18, int i19, int i26, int i27) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.f(i16, i17, i18, i19, i26, i27);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void Rb(String instanceName, String envId, String msg) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.e(envId, msg);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void X4(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.onCreated();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public String Y8(String instanceName, String event, String data, String privateData) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        try {
            r0 r0Var = (r0) this.f308346e.get(instanceName);
            if (r0Var != null) {
                return r0Var.k(event, data, privateData);
            }
            return null;
        } catch (Exception e16) {
            String strO0 = n0.o0(instanceName, "-", instanceName);
            y33.j jVar = y33.j.f429387e;
            String stackTraceString = Log.getStackTraceString(e16);
            kotlin.jvm.internal.o.f(stackTraceString, "getStackTraceString(...)");
            jVar.m5(strO0, "jsapi-exception", stackTraceString, event + ':' + data, 1.0f);
            m2.n("MagicBrushClientMgr", e16, strO0 + ": catch jsapi exception " + event + ", data = " + data, new Object[0]);
            zs4.b.g(new e(e16));
            return "{\"errMsg\":\"jsapi exception\", \"errCode\": -4}";
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void aa(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.b();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void e9(String instanceName, int i16, float[] left, float[] top, float[] width, float[] height) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(left, "left");
        kotlin.jvm.internal.o.g(top, "top");
        kotlin.jvm.internal.o.g(width, "width");
        kotlin.jvm.internal.o.g(height, "height");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.l(i16, left, top, width, height);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void ge(String instanceName, int i16, String msg) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(msg, "msg");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.a(i16, msg);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void l(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.onDestroy();
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void w8(String instanceName, int i16, int i17, int i18, int i19, int i26, int i27) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.h(i16, i17, i18, i19, i26, i27);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void x8(String instanceName, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.c(i16);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void y8(String instanceName, boolean z16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.g(z16);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void ya(String instanceName, String event, String data, String privateData, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        try {
            r0 r0Var = (r0) this.f308346e.get(instanceName);
            if (r0Var != null) {
                r0Var.d(event, data, privateData, i16);
            }
        } catch (Exception e16) {
            String strO0 = n0.o0(instanceName, "-", instanceName);
            y33.j jVar = y33.j.f429387e;
            String stackTraceString = Log.getStackTraceString(e16);
            kotlin.jvm.internal.o.f(stackTraceString, "getStackTraceString(...)");
            jVar.m5(strO0, "jsapi-exception", stackTraceString, event + ':' + data, 1.0f);
            m2.n("MagicBrushClientMgr", e16, strO0 + ": catch jsapi exception " + event + ", data = " + data, new Object[0]);
            zs4.b.g(new d(e16));
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void yg(String instanceName, String logStr) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(logStr, "logStr");
        r0 r0Var = (r0) this.f308346e.get(instanceName);
        if (r0Var != null) {
            r0Var.i(logStr);
        }
    }
}
