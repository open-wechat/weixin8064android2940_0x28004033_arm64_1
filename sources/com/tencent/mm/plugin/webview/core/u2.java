package com.tencent.mm.plugin.webview.core;

import android.content.Context;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.w4;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: classes6.dex */
public final class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f171962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f171963e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f171964f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c3 f171965g;

    public u2(String str, int i16, String str2, c3 c3Var) {
        this.f171962d = str;
        this.f171963e = i16;
        this.f171964f = str2;
        this.f171965g = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnknownHostException {
        String string;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        objArr[0] = this.f171962d;
        objArr[1] = Integer.valueOf(this.f171963e);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        objArr[2] = w4.i(context) == 0 ? "wifi" : w4.r(context) ? "5g" : w4.q(context) ? "4g" : w4.p(context) ? "3g" : w4.o(context) ? "2g" : LiteAppCenter.FRAMEWORK_TYPE_NONE;
        String str = this.f171964f;
        StringBuilder sb6 = new StringBuilder();
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            if (allByName != null && allByName.length > 0) {
                for (InetAddress inetAddress : allByName) {
                    sb6.append(inetAddress.getHostAddress());
                    sb6.append(";");
                }
            }
            string = sb6.toString();
        } catch (UnknownHostException e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f171965g.o1(), e16, "dnsIps", new Object[0]);
            string = null;
        }
        objArr[3] = string;
        g0Var.c(17082, objArr);
    }
}
