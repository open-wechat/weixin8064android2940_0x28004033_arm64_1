package rj1;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public abstract class m {
    public static void a(String str, Runnable runnable, long j16) {
        if (j16 > 0) {
            ((rd5.t0) rd5.t0.f344539d).k(runnable, j16, str);
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(runnable, str);
        }
    }

    public static void b(int i16, Object obj) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = obj == null ? "null" : obj.toString();
        m2.j("MicroMsg.BrandService.BrandServiceApplication", "set config, key[%d], value[%s]", objArr);
        j1.i();
        j1.u().d().w(i16, obj);
    }
}
