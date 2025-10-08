package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class w7 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final Context f182567a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f182568b;

    /* renamed from: c, reason: collision with root package name */
    public di5.a f182569c;

    public w7(Context context, di5.l onIPCallback, di5.a onFinish, int i16, kotlin.jvm.internal.i iVar) {
        onFinish = (i16 & 4) != 0 ? v7.f182558d : onFinish;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onIPCallback, "onIPCallback");
        kotlin.jvm.internal.o.g(onFinish, "onFinish");
        this.f182567a = context;
        this.f182568b = onIPCallback;
        this.f182569c = onFinish;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        kotlin.jvm.internal.o.g(network, "network");
        super.onAvailable(network);
        Object systemService = this.f182567a.getSystemService("connectivity");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        LinkProperties linkProperties = ((ConnectivityManager) systemService).getLinkProperties(network);
        if (linkProperties != null) {
            List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
            kotlin.jvm.internal.o.f(linkAddresses, "getLinkAddresses(...)");
            Iterator<LinkAddress> it = linkAddresses.iterator();
            while (it.hasNext()) {
                String hostAddress = it.next().getAddress().getHostAddress();
                m2.j("MicroMsg.SimCardUtil", hashCode() + " onAvailable: " + hostAddress, null);
                if (hostAddress != null) {
                    this.f182568b.invoke(hostAddress);
                }
            }
        }
        this.f182569c.invoke();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        super.onUnavailable();
        this.f182569c.invoke();
    }
}
