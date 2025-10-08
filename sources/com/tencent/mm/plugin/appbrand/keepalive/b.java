package com.tencent.mm.plugin.appbrand.keepalive;

import com.tencent.mm.ipcinvoker.s0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b implements s0 {

    /* renamed from: a */
    public final /* synthetic */ String f79213a;

    /* renamed from: b */
    public final /* synthetic */ d f79214b;

    public b(d dVar, String str) {
        this.f79214b = dVar;
        this.f79213a = str;
    }

    @Override // com.tencent.mm.ipcinvoker.s0
    public void a() {
        m2.j("MicroMsg.AppBrandKeepAliveMMSavior.KeepAliveServiceConnector", "onProcessDied %s", this.f79213a);
        synchronized (this.f79214b) {
            this.f79214b.f79216a = 0;
        }
        try {
            a3.f181960a.unbindService(this.f79214b.f79218c);
        } catch (Exception unused) {
        }
    }
}
