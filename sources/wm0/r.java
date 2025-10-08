package wm0;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a */
    public final Object f393549a = new Object();

    /* renamed from: b */
    public boolean f393550b;

    /* renamed from: c */
    public vn.h f393551c;

    public final vn.h a(Context context, int i16, Looper looper) throws Throwable {
        Object obj;
        if (context == null) {
            return null;
        }
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long id6 = Thread.currentThread().getId();
        Object obj2 = this.f393549a;
        synchronized (obj2) {
            try {
                this.f393550b = false;
                this.f393551c = null;
                obj = obj2;
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
            try {
                ot4.d.b(new q(this, id6, jCurrentTimeMillis, context, i16, looper), "SightCamera_openCamera");
                try {
                    this.f393549a.wait(30000L);
                } catch (InterruptedException e16) {
                    m2.e("MicroMsg.SightCamera.OpenCameraThread", "Lock wait failed e:%s", e16.getMessage());
                }
                vn.h hVar = this.f393551c;
                if (hVar != null) {
                    kotlin.jvm.internal.o.d(hVar);
                    if (hVar.f384825a != null) {
                        vn.h hVar2 = this.f393551c;
                        kotlin.jvm.internal.o.d(hVar2);
                        m2.j("MicroMsg.SightCamera.OpenCameraThread", "Open Camera Succ thread:%d Time:%d camera:%s", Long.valueOf(id6), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), hVar2.f384825a);
                        vn.h hVar3 = this.f393551c;
                        return hVar3;
                    }
                }
                this.f393550b = true;
                m2.e("MicroMsg.SightCamera.OpenCameraThread", "Open Camera Timeout:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return null;
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }
}
