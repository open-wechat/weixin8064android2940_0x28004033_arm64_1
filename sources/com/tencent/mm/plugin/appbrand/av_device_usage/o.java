package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.content.Context;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import dl.u00;
import java.util.HashMap;
import rd5.t0;

/* loaded from: classes8.dex */
public final class o {

    /* renamed from: a */
    public static final o f72305a;

    /* renamed from: b */
    public static final androidx.lifecycle.j0 f72306b;

    /* renamed from: c */
    public static final i f72307c;

    /* renamed from: d */
    public static final androidx.lifecycle.j0 f72308d;

    /* renamed from: e */
    public static final i f72309e;

    /* renamed from: f */
    public static final h f72310f;

    /* renamed from: g */
    public static final h f72311g;

    /* renamed from: h */
    public static final h f72312h;

    /* renamed from: i */
    public static final g f72313i;

    /* renamed from: j */
    public static final HashMap f72314j;

    static {
        o oVar = new o();
        f72305a = oVar;
        Boolean boolValueOf = Boolean.valueOf(p5.fa());
        m2.j("MicroMsg.AVDeviceUsageDatas", "<init>, _isPhoneInUse: " + boolValueOf.booleanValue(), null);
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(boolValueOf);
        f72306b = j0Var;
        f72307c = new i(b41.d.f11847d, j0Var);
        Boolean boolValueOf2 = Boolean.valueOf(((lb0.n) bv4.n0.c(lb0.n.class)) != null && (nd4.p0.f() || nd4.p0.d() || nd4.p0.e()) ? true : gp.b.H());
        m2.j("MicroMsg.AVDeviceUsageDatas", "<init>, isVOIPInUse: " + boolValueOf2.booleanValue(), null);
        androidx.lifecycle.j0 j0Var2 = new androidx.lifecycle.j0(boolValueOf2);
        f72308d = j0Var2;
        f72309e = new i(b41.d.f11848e, j0Var2);
        f72310f = new h(b41.d.f11849f, new m(oVar));
        f72311g = new h(b41.d.f11850g, new l(oVar));
        f72312h = new h(b41.d.f11851h, new k(oVar));
        f72313i = new g(b41.d.f11852i);
        f72314j = new HashMap();
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        o0 o0Var = new o0(context, n.f72303d);
        m2.j("MicroMsg.AVDeviceUsageDatas", "PhoneInUseObservable.enable", null);
        ((t0) t0.f344539d).B(new l0(o0Var));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<VoipCallingStatusEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.av_device_usage.AVDeviceUsageDatas$1
            {
                this.__eventId = 1965200980;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipCallingStatusEvent event = (VoipCallingStatusEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("callback, event: ");
                u00 u00Var = event.f52283g;
                sb6.append(u00Var.f214197d);
                m2.j("MicroMsg.AVDeviceUsageDatas", sb6.toString(), null);
                o oVar2 = o.f72305a;
                int i16 = u00Var.f214197d;
                boolean z16 = true;
                if (7 == i16 || 2 == i16) {
                    o.f72308d.postValue(Boolean.TRUE);
                } else {
                    if (11 != i16 && 8 != i16 && 9 != i16) {
                        z16 = false;
                    }
                    if (z16) {
                        o.f72308d.postValue(Boolean.FALSE);
                    }
                }
                return false;
            }
        }.alive();
    }

    public final j a(b41.d scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        int iOrdinal = scene.ordinal();
        if (iOrdinal == 0) {
            return f72307c;
        }
        if (iOrdinal == 1) {
            return f72309e;
        }
        if (iOrdinal == 2) {
            return f72310f;
        }
        if (iOrdinal == 3) {
            return f72311g;
        }
        if (iOrdinal == 4) {
            return f72312h;
        }
        if (iOrdinal == 5) {
            return f72313i;
        }
        throw new oh5.j();
    }
}
