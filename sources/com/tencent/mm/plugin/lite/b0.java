package com.tencent.mm.plugin.lite;

import com.tencent.mm.autogen.events.LiteAppShowStatusChangeEvent;
import com.tencent.mm.feature.lite.u0;
import com.tencent.mm.sdk.platformtools.x3;
import dl.vi;

/* loaded from: classes12.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f134949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f134950e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f134951f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f134952g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f134953h;

    public b0(w wVar, String str, String str2, boolean z16, long j16, long j17) {
        this.f134949d = str;
        this.f134950e = str2;
        this.f134951f = z16;
        this.f134952g = j16;
        this.f134953h = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        LiteAppShowStatusChangeEvent liteAppShowStatusChangeEvent = new LiteAppShowStatusChangeEvent();
        vi viVar = liteAppShowStatusChangeEvent.f51818g;
        viVar.f214371a = this.f134949d;
        viVar.f214372b = this.f134950e;
        boolean z16 = this.f134951f;
        viVar.f214375e = z16;
        viVar.f214373c = Long.valueOf(this.f134952g);
        viVar.f214374d = Long.valueOf(this.f134953h);
        liteAppShowStatusChangeEvent.e();
        if (!z16) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ma(this.f134952g, this.f134953h, "destroyCamera", null, null);
            return;
        }
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        String str = this.f134949d;
        long j16 = this.f134952g;
        long j17 = this.f134953h;
        com.tencent.mm.feature.lite.i iVar = (com.tencent.mm.feature.lite.i) g0Var;
        iVar.getClass();
        x3.h(new u0(iVar, true, j16, str, j17, null, null, null, null, null));
    }
}
