package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import com.tencent.mm.plugin.appbrand.jsapi.t5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import gj4.y2;

/* loaded from: classes9.dex */
public final class m0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f176067d = new m0();

    /* JADX WARN: Removed duplicated region for block: B:115:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0154  */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r18, gj4.y2 r19) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife.m0.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return 452;
    }

    @Override // gj4.q2
    public String c() {
        return t5.NAME;
    }

    public final boolean e(String str, gj4.j env, y2 msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        gj4.g gVar = env.f247399d;
        if (str == null) {
            gVar.c(msg.f247558c, "gamelifeManager fail: null sessionId", null);
            return false;
        }
        if (str.length() == 0) {
            gVar.c(msg.f247558c, "gamelifeManager fail: empty sessionId", null);
            return false;
        }
        if (d3.T3(str)) {
            z16 = true;
        } else {
            m2.j("GameLife.PluginGameLife", "check sessionId failed", null);
            z16 = false;
        }
        if (z16) {
            return true;
        }
        gVar.c(msg.f247558c, "gamelifeManager fail: invaild sessionId", null);
        return false;
    }

    public final boolean f(String str, gj4.j env, y2 msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        gj4.g gVar = env.f247399d;
        if (str == null) {
            gVar.c(msg.f247558c, "gamelifeManager fail: null username", null);
            return false;
        }
        if (str.length() == 0) {
            gVar.c(msg.f247558c, "gamelifeManager fail: empty username ", null);
            return false;
        }
        if (d3.S3(str)) {
            z16 = true;
        } else {
            m2.j("GameLife.PluginGameLife", "check username failed", null);
            z16 = false;
        }
        if (z16) {
            return true;
        }
        gVar.c(msg.f247558c, "gamelifeManager fail: wrong username", null);
        return false;
    }
}
