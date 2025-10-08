package rk1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsruntime.r;
import com.tencent.mm.plugin.game.luggage.e0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import java.util.LinkedList;
import kh4.h0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import vc.l;
import zc.l0;

/* loaded from: classes6.dex */
public final class k extends l0 implements zc.a {

    /* renamed from: f */
    public static final k f346744f = new k();

    /* renamed from: g */
    public static j f346745g;

    public static final void h(r context, String str, p initCallback, h0 contextReporter) {
        LinkedList linkedList;
        o.g(context, "context");
        o.g(initCallback, "initCallback");
        o.g(contextReporter, "contextReporter");
        m2.j("MicroMsg.GamePrefetchJsCoreAdapter", "initGameJsPrefetchJsCore", null);
        j.f346740e = context;
        j jVar = j.f346739d;
        j.f346741f = new l(jVar);
        kotlinx.coroutines.l.d(h2.f293122d, null, null, new h(contextReporter, initCallback, str, null), 3, null);
        f346745g = jVar;
        ArrayList arrayList = sk1.a.f356935a;
        k runtime = f346744f;
        o.g(runtime, "runtime");
        try {
            ((e0) ((bv2.k) n0.c(bv2.k.class))).getClass();
            synchronized (qv2.k.class) {
                qv2.k.f340486a = new LinkedList();
                qv2.k.b();
                linkedList = qv2.k.f340486a;
            }
            for (Class cls : new LinkedList(linkedList)) {
                o.e(cls, "null cannot be cast to non-null type java.lang.Class<com.tencent.luggage.container.LuggageJsApi<com.tencent.luggage.container.LuggageJsApiContext>>");
                runtime.f(cls, runtime);
            }
            for (Class cls2 : sk1.a.f356935a) {
                o.e(cls2, "null cannot be cast to non-null type java.lang.Class<com.tencent.luggage.container.LuggageJsApi<com.tencent.luggage.container.LuggageJsApiContext>>");
                runtime.f(cls2, runtime);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.GamePrefetchJsApiPool", e16, "[game-web-prefetch] init jsApiPool exception", new Object[0]);
        }
    }

    @Override // zc.l0
    public l d() {
        if (f346745g != null) {
            return j.f346741f;
        }
        o.o("jsCore");
        throw null;
    }

    @Override // zc.l0
    public String e() {
        j jVar = f346745g;
        if (jVar != null) {
            String userAgent = jVar.getUserAgent();
            return userAgent == null ? "" : userAgent;
        }
        o.o("jsCore");
        throw null;
    }

    @Override // zc.a
    public Context getContext() {
        if (f346745g != null) {
            return null;
        }
        o.o("jsCore");
        throw null;
    }

    @Override // zc.a
    public l0 getRuntime() {
        return this;
    }
}
