package wg1;

import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gf5.c0;
import gf5.d0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public interface b {
    vg1.h a(long j16, i8 i8Var, a aVar);

    boolean b(i8 i8Var, d0 d0Var, c0 c0Var, vg1.c cVar);

    boolean c(i8 i8Var, long j16);

    boolean d(d0 d0Var, c0 c0Var, i8 i8Var);

    default boolean e(String path, String desPath, String tag, Integer num) {
        o.g(path, "path");
        o.g(desPath, "desPath");
        o.g(tag, "tag");
        boolean zY = w6.y(path, desPath, true);
        boolean z16 = false;
        if (num != null) {
            num.intValue();
            if (zY) {
                m mVarC = n0.c(mx.e.class);
                o.f(mVarC, "getService(...)");
                z16 = mx.e.qf((mx.e) mVarC, desPath, num.intValue(), null, null, 12, null).f301240c;
            }
        }
        m2.j(tag, "move file res:" + zY + ", [" + path + "] -> [" + desPath + "], size = " + w6.l(desPath) + ", linkRet = " + z16, null);
        return zY;
    }

    default boolean f(String path, String desPath, String tag, Integer num) {
        o.g(path, "path");
        o.g(desPath, "desPath");
        o.g(tag, "tag");
        boolean zY = w6.y(path, desPath, true);
        if (num != null) {
            num.intValue();
            if (zY) {
                m mVarC = n0.c(mx.e.class);
                o.f(mVarC, "getService(...)");
                mx.e.e3((mx.e) mVarC, desPath, num.intValue(), null, null, 12, null);
            }
        }
        m2.j(tag, "move file res:" + zY + ", [" + path + "] -> [" + desPath + ']', null);
        return zY;
    }

    long g(i8 i8Var, String str, int i16);
}
