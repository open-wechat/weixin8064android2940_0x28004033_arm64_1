package com.tencent.mm.plugin.voip.model;

import android.net.Proxy;
import com.tencent.mm.sdk.platformtools.x3;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: classes11.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f166385d;

    /* renamed from: e, reason: collision with root package name */
    public int f166386e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f166387f = 0;

    /* renamed from: g, reason: collision with root package name */
    public d1 f166388g;

    public e1(g1 g1Var, q0 q0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        byte[] address;
        String defaultHost = Proxy.getDefaultHost();
        int defaultPort = Proxy.getDefaultPort();
        if (defaultHost != null && defaultHost.length() > 0 && defaultPort > 0) {
            this.f166385d = 1;
            this.f166386e = defaultPort;
            try {
                try {
                    address = InetAddress.getByName(InetAddress.getByName(defaultHost).getHostAddress()).getAddress();
                } catch (UnknownHostException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VoipHelper", e16, "", new Object[0]);
                }
                if (address != null) {
                    i16 = 0;
                    for (byte b16 : address) {
                        i16 = (i16 << 8) | (b16 & 255);
                    }
                } else {
                    i16 = 0;
                }
                this.f166387f = i16;
            } catch (UnknownHostException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.VoipContext", e17, "", new Object[0]);
            }
        }
        d1 d1Var = this.f166388g;
        int i17 = this.f166385d;
        int i18 = this.f166386e;
        int i19 = this.f166387f;
        z0 z0Var = (z0) d1Var;
        z0Var.getClass();
        x3.h(new y0(z0Var, i17, i19, i18));
    }
}
