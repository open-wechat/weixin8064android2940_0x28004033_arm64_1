package com.tencent.mm.ipcinvoker;

import android.content.ServiceConnection;

/* loaded from: classes6.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public volatile ue0.c f64381a;

    /* renamed from: b, reason: collision with root package name */
    public ServiceConnection f64382b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f64383c;

    /* renamed from: d, reason: collision with root package name */
    public Runnable f64384d;

    public p(k kVar) {
    }

    public String toString() {
        ue0.c cVar;
        ServiceConnection serviceConnection;
        boolean z16;
        Runnable runnable;
        String str;
        String str2;
        String str3;
        synchronized (this) {
            cVar = this.f64381a;
            serviceConnection = this.f64382b;
            z16 = this.f64383c;
            runnable = this.f64384d;
        }
        StringBuilder sb6 = new StringBuilder("IPCBridgeWrapper{bridge=");
        if (cVar == null) {
            str = "null";
        } else {
            str = "@" + cVar.hashCode();
        }
        sb6.append(str);
        sb6.append(", serviceConnection=");
        if (serviceConnection == null) {
            str2 = "null";
        } else {
            str2 = "@" + serviceConnection.hashCode();
        }
        sb6.append(str2);
        sb6.append(", isConnecting=");
        sb6.append(z16);
        sb6.append(", connectTimeoutRunnable=");
        if (runnable == null) {
            str3 = "null";
        } else {
            str3 = "@" + runnable.hashCode();
        }
        sb6.append(str3);
        sb6.append('}');
        return sb6.toString();
    }
}
