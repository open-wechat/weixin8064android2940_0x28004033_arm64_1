package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.eclipsesource.mmv8.Platform;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class k extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f176160d = new k();

    /* renamed from: e, reason: collision with root package name */
    public static String f176161e = "all";

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCheckPCWechatOnline", "handleMsg!", null);
        boolean z17 = false;
        boolean z18 = msg.f247333a.get("target") != null;
        gj4.g gVar = env.f247399d;
        if (z18) {
            Object obj = msg.f247333a.get("target");
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            if ((str.length() == 0) || (!kotlin.jvm.internal.o.b(str, Platform.WINDOWS) && !kotlin.jvm.internal.o.b(str, TPDownloadProxyEnum.USER_MAC) && !kotlin.jvm.internal.o.b(str, "ohos") && !kotlin.jvm.internal.o.b(str, Platform.LINUX))) {
                gVar.c(msg.f247558c, msg.f247564i + ":fail. target params is not null and illegal", null);
                return true;
            }
        }
        String str2 = (String) msg.f247333a.get("target");
        if (str2 == null) {
            str2 = FlattProperty.PROC_ALL;
        }
        f176161e = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCheckPCWechatOnline", "target type:%s", str2);
        ArrayList arrayList = (ArrayList) ((com.tencent.mm.modelsimple.t) ((com.tencent.mm.plugin.appbrand.service.v4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.v4.class))).da();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.appbrand.service.p5 p5Var = (com.tencent.mm.plugin.appbrand.service.p5) it.next();
            int i16 = p5Var.f83563c;
            long j16 = p5Var.f83562b;
            if ((e(38) && i16 == 38 && j16 >= 4066640128L) || ((e(37) && i16 == 37 && j16 >= 4065591552L) || ((e(43) && i16 == 43 && j16 >= 4071883008L) || (e(39) && i16 == 39 && j16 >= 4067688704L)))) {
                z16 = true;
                break;
            }
        }
        z16 = false;
        if (!z16) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                com.tencent.mm.plugin.appbrand.service.p5 p5Var2 = (com.tencent.mm.plugin.appbrand.service.p5) it5.next();
                int i17 = p5Var2.f83563c;
                long j17 = p5Var2.f83562b;
                if ((e(14) && i17 == 14 && j17 >= 318898176) || (e(15) && i17 == 15 && j17 >= 1661009920)) {
                    z17 = true;
                    break;
                }
            }
        } else {
            z17 = true;
            break;
        }
        if (z17) {
            gVar.c(msg.f247558c, msg.f247564i + ":success", null);
        } else {
            gVar.c(msg.f247558c, msg.f247564i + ":fail. no support platform online", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 520;
    }

    @Override // gj4.q2
    public String c() {
        return "checkPCWechatOnline";
    }

    public final boolean e(int i16) {
        if (kotlin.jvm.internal.o.b(f176161e, FlattProperty.PROC_ALL)) {
            return true;
        }
        if (kotlin.jvm.internal.o.b(f176161e, TPDownloadProxyEnum.USER_MAC) && (i16 == 38 || i16 == 14)) {
            return true;
        }
        if (kotlin.jvm.internal.o.b(f176161e, Platform.WINDOWS) && (i16 == 37 || i16 == 15)) {
            return true;
        }
        if (kotlin.jvm.internal.o.b(f176161e, "ohos") && i16 == 43) {
            return true;
        }
        return kotlin.jvm.internal.o.b(f176161e, Platform.LINUX) && i16 == 39;
    }
}
