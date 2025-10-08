package com.tencent.mm.plugin.appbrand.networking;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f0 extends h0 {

    /* renamed from: f, reason: collision with root package name */
    public final String f81105f;

    /* renamed from: g, reason: collision with root package name */
    public final NetworkServiceBySystemReceiver$mNetworkStateChangedReceiver$1 f81106g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.plugin.appbrand.networking.NetworkServiceBySystemReceiver$mNetworkStateChangedReceiver$1] */
    public f0(AppBrandRuntime rt5) {
        super(rt5);
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f81105f = "Luggage.WXA.NetworkServiceBySystemReceiver";
        this.f81106g = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.appbrand.networking.NetworkServiceBySystemReceiver$mNetworkStateChangedReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(intent, "intent");
                this.f81093a.a();
            }
        };
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.h0, wg0.b
    public void b() {
        super.b();
        try {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.d(context);
            context.unregisterReceiver(this.f81106g);
        } catch (Throwable th6) {
            m2.e(this.f81105f, "unregister network receiver, t=" + th6, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.h0, wg0.b
    public void f() {
        super.f();
        try {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.d(context);
            NetworkServiceBySystemReceiver$mNetworkStateChangedReceiver$1 networkServiceBySystemReceiver$mNetworkStateChangedReceiver$1 = this.f81106g;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(networkServiceBySystemReceiver$mNetworkStateChangedReceiver$1, intentFilter);
        } catch (Throwable th6) {
            m2.e(this.f81105f, "register network receiver, t=" + th6, null);
        }
    }
}
