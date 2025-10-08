package w91;

import android.app.Activity;
import bv4.n0;
import com.tencent.mm.advertise.impl.jsapi.v;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import j23.o0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ok0.t;
import p23.r0;
import pk0.c0;
import pk0.f0;

/* loaded from: classes8.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f389899a;

    /* renamed from: b, reason: collision with root package name */
    public final e f389900b;

    /* renamed from: c, reason: collision with root package name */
    public qk0.c f389901c;

    /* renamed from: d, reason: collision with root package name */
    public di5.a f389902d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f389903e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f389904f;

    /* renamed from: g, reason: collision with root package name */
    public final x0 f389905g;

    public p(String appId, e onMBADCallback) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(onMBADCallback, "onMBADCallback");
        this.f389899a = appId;
        this.f389900b = onMBADCallback;
        this.f389903e = oh5.h.a(new g(this));
        this.f389905g = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293214a));
    }

    public final void a() {
        StringBuilder sb6 = new StringBuilder("appId[");
        String str = this.f389899a;
        sb6.append(str);
        sb6.append("], prepare");
        m2.j("MagicAdMiniProgramInstaller", sb6.toString(), null);
        o0 o0VarAa = ((v) ((ej.j) n0.c(ej.j.class))).aa("MagicAdMiniProgram");
        LinkedList linkedList = new LinkedList(o0VarAa.f276239a);
        linkedList.add(new v91.b());
        this.f389902d = new m(linkedList, new HashSet(o0VarAa.f276240b), this);
        t tVar = (t) n0.c(t.class);
        di5.a aVar = this.f389902d;
        if (aVar != null) {
            this.f389901c = ((uk0.m) tVar).aa(aVar, str);
        } else {
            kotlin.jvm.internal.o.o("mBizCreator");
            throw null;
        }
    }

    public final void b(Activity activity) {
        m2.j("MagicAdMiniProgramInstaller", "appId[" + this.f389899a + "], resume " + activity, null);
        qk0.c cVar = this.f389901c;
        if (cVar != null) {
            uk0.m mVar = (uk0.m) ((t) n0.c(t.class));
            mVar.getClass();
            m2.j("MicroMsg.MagicCardStarterFeatureService", "active", null);
            Runnable runnable = (Runnable) ((LinkedHashMap) mVar.f373561g).get(cVar);
            if (runnable != null) {
                mVar.f373560f.removeCallbacks(runnable);
            }
            c0 c0VarMa = mVar.ma(cVar, null);
            if (c0VarMa != null) {
                c0VarMa.j0(activity);
            }
            c0 c0VarMa2 = mVar.ma(cVar, null);
            if (c0VarMa2 != null) {
                m2.j(c0VarMa2.f327863y, "resumeBiz", null);
                m2.j(c0VarMa2.O(), "resume", null);
                e0 e0Var = c0VarMa2.f327887g;
                if (e0Var != null) {
                    ((r0) e0Var).v();
                }
                Iterator it = c0VarMa2.B.values().iterator();
                while (it.hasNext()) {
                    ((f0) it.next()).i();
                }
            }
            c0 c0VarMa3 = mVar.ma(cVar, null);
            if (c0VarMa3 != null) {
                String str = c0VarMa3.f327863y;
                m2.j(str, "redraw", null);
                for (Map.Entry entry : c0VarMa3.f327893p.entrySet()) {
                    m2.j(str, "redraw, frameSetId: " + ((String) entry.getKey()), null);
                    try {
                        ((f0) entry.getValue()).f();
                    } catch (RuntimeException e16) {
                        m2.e(str, "redraw failed for frameSetId: " + ((String) entry.getKey()), e16);
                    }
                }
            }
        }
    }
}
