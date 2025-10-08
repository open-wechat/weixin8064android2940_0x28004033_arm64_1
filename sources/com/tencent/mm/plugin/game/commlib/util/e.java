package com.tencent.mm.plugin.game.commlib.util;

import android.util.Base64;
import ki5.v;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.u;
import rg0.j1;
import ue.s;
import vv2.p1;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a */
    public static final /* synthetic */ v[] f130997a = {i0.d(new u(e.class, "sessionId", "getSessionId()Ljava/lang/String;", 0)), i0.d(new u(e.class, "timeStamp", "getTimeStamp()J", 0))};

    public e(kotlin.jvm.internal.i iVar) {
    }

    public final g a() {
        if (g.f131002e == null) {
            synchronized (g.class) {
                if (g.f131002e == null) {
                    g.f131002e = new g(null);
                }
            }
        }
        g gVar = g.f131002e;
        if (gVar != null) {
            return gVar;
        }
        o.o("instance");
        throw null;
    }

    public final long b() {
        return ((Number) g.f131001d.b(this, f130997a[1])).longValue();
    }

    public final void c() {
        if (g.f131002e == null) {
            synchronized (g.class) {
                if (g.f131002e == null) {
                    g.f131002e = new g(null);
                    return;
                }
            }
        }
        if (!(System.currentTimeMillis() - b() > 300000 && i.f131007d.getInt("existNum", 0) == 0)) {
            g.f131001d.c(this, f130997a[1], Long.valueOf(System.currentTimeMillis()));
            return;
        }
        p1 p1Var = new p1();
        g gVar = g.f131002e;
        if (gVar == null) {
            o.o("instance");
            throw null;
        }
        p1Var.f386672d = j1.a() ? j1.b().h() : ((Number) ((oh5.n) gVar.f131003a).getValue()).intValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        p1Var.f386673e = jCurrentTimeMillis;
        s sVar = g.f131001d;
        v[] vVarArr = f130997a;
        sVar.c(this, vVarArr[1], Long.valueOf(jCurrentTimeMillis));
        String strEncodeToString = Base64.encodeToString(p1Var.toByteArray(), 2);
        o.f(strEncodeToString, "encodeToString(...)");
        g.f131000c.c(this, vVarArr[0], strEncodeToString);
    }
}
