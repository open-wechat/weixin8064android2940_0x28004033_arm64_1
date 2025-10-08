package com.tencent.mm.booter;

import com.tencent.mm.feature.performance.q4;
import com.tencent.mm.feature.performance.r4;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class j implements a2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f60489b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f60490c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CoreService f60491d;

    public j(CoreService coreService, int i16, int i17, byte[] bArr) {
        this.f60491d = coreService;
        this.f60488a = i16;
        this.f60489b = i17;
        this.f60490c = bArr;
    }

    public void a(String str) {
        StringBuilder sb6 = new StringBuilder("onFailWithScene: opType=");
        int i16 = this.f60488a;
        sb6.append(i16);
        sb6.append(", respType=");
        int i17 = this.f60489b;
        sb6.append(i17);
        sb6.append(", scene=");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreService", sb6.toString(), null);
        if (str == null) {
            str = "light_push_abort";
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreService", "[scene = %s] deal with notify sync in push failed, pull main proc & deal notify in main proc", str);
        n.b(str);
        if (i16 == 1) {
            return;
        }
        l lVar = CoreService.f60326v;
        this.f60491d.g(i17, this.f60490c);
        co4.q qVar = (co4.q) bv4.n0.c(co4.q.class);
        Throwable th6 = new Throwable();
        String[] strArr = new String[4];
        strArr[0] = "lightPushAbort";
        strArr[1] = str;
        strArr[2] = com.tencent.mm.sdk.platformtools.a3.f181967h ? "1" : "0";
        strArr[3] = String.valueOf(i17);
        ((ti1.q0) qVar).getClass();
        lf3.h hVar = (lf3.h) bv4.n0.c(lf3.h.class);
        String[] keys = (String[]) Arrays.copyOf(strArr, 4);
        ((r4) hVar).getClass();
        kotlin.jvm.internal.o.g(keys, "keys");
        if (!(keys.length == 0)) {
            gl0.x0.f254243a.a(String.valueOf(keys[0]), new q4(keys, th6, null));
        }
    }

    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "onSuccess: opType=" + this.f60488a + ", respType=" + this.f60489b, null);
    }
}
