package com.tencent.mm.plugin.sport.model;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.i9;
import nt0.kc;
import rg0.j1;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: a */
    public final h f161888a;

    /* renamed from: b */
    public j f161889b;

    /* renamed from: c */
    public long f161890c;

    /* renamed from: d */
    public long f161891d;

    public d() {
        ((m14.f) com.tencent.mm.sdk.event.q.f181913a.a(m14.f.class)).A3(j1.b().f345549g, "UploadSportStepEventHandle", new a(this));
        this.f161888a = new h();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sport.model.d.a():long");
    }

    public void b() {
        h hVar = this.f161888a;
        if (hVar != null) {
            hVar.getClass();
            boolean z16 = c0.a(a3.f181960a) && c0.e();
            hVar.f161901i = z16;
            if (z16) {
                hVar.b();
                hVar.a();
            } else {
                hVar.b();
            }
        }
        d0.d(z9.f182650b, new Bundle(), k.class, new c(this));
    }

    public void c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("config", str);
        d0.d(z9.f182650b, bundle, o.class, new b(this));
    }

    public final boolean d(long j16) {
        if (j16 <= 0) {
            m2.j("MicroMsg.Sport.DeviceStepManager", "invalid step %d", Long.valueOf(j16));
            return false;
        }
        if (this.f161889b != null) {
            j1.d().d(this.f161889b);
        }
        long jG = c0.g();
        long jC = kc.c();
        m2.j("MicroMsg.Sport.DeviceStepManager", "update device Step time: %s stepCount: %s", c0.f(jC), Long.valueOf(j16));
        this.f161889b = new j("", "gh_43f2581f6fd6", (int) (jG / 1000), (int) (jC / 1000), (int) j16, i9.e0(), 1);
        j1.d().g(this.f161889b);
        this.f161891d = jC;
        z zVar = z.f161938a;
        zVar.d("KEY_LAST_UPLOAD_DEVICE_STEP_TIME_LONG", jC);
        this.f161890c = j16;
        zVar.d("KEY_LAST_UPLOAD_DEVICE_STEP_COUNT_LONG", j16);
        return true;
    }
}
