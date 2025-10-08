package ek4;

import aa0.s;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.j;
import gj4.y2;
import java.util.HashMap;
import o34.h;
import o34.m;
import rd5.t0;
import s00.x0;
import z90.p;

/* loaded from: classes8.dex */
public final class b extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f221955d = new b();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e2  */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r21, gj4.y2 r22) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ek4.b.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return -2;
    }

    @Override // gj4.q2
    public String c() {
        return "handleDynamicCardDebugAction";
    }

    public final void e(j jVar, y2 y2Var, HashMap map) {
        m2.j("MagicLiveCardDevTools.JsApiHandleDynamicCardDebugAction", "endWithResult:" + map, null);
        jVar.f247399d.c(y2Var.f247558c, "handleDynamicCardDebugAction:ok", map);
    }

    public final void f() {
        ((p) ((s) n0.c(s.class))).getClass();
        m mVar = m.f316349a;
        synchronized (mVar) {
            m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", "forceCleanUp", null);
            if (m.f316350b == null || !mVar.c()) {
                m2.e("MicroMsg.SurfaceApp.MagicLiveCardMgr", "forceCleanUp not registered or not open", null);
            } else {
                ((t0) t0.f344539d).B(h.f316345d);
            }
        }
        ((v4) ((x0) n0.c(x0.class))).Ze();
    }
}
