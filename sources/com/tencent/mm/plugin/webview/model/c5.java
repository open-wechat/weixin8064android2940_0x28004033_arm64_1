package com.tencent.mm.plugin.webview.model;

import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashSet;

/* loaded from: classes6.dex */
public final class c5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f172782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e5 f172783e;

    public c5(Bundle bundle, e5 e5Var) {
        this.f172782d = bundle;
        this.f172783e = e5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = this.f172782d;
        String string = bundle.getString("host");
        oh5.g gVar = e5.f172817c;
        if (ph5.n0.M((HashSet) ((oh5.n) e5.f172818d).getValue(), string)) {
            return;
        }
        String string2 = bundle.getString(TPReportKeys.PlayerStep.PLAYER_CGI_PROXY_IP);
        StringBuilder sb6 = new StringBuilder();
        e5 e5Var = this.f172783e;
        sb6.append(e5Var.f172819a);
        sb6.append(',');
        sb6.append(string);
        sb6.append(',');
        sb6.append(string2);
        String string3 = sb6.toString();
        if (e5Var.f172820b.contains(string3)) {
            return;
        }
        long j16 = e5Var.f172819a;
        if (string == null || string.length() == 0) {
            return;
        }
        if (string2 == null || string2.length() == 0) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(26701, Long.valueOf(e5Var.f172819a), string, string2);
        e5Var.f172820b.add(string3);
    }
}
