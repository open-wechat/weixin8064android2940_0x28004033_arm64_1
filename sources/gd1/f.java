package gd1;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ q b(f fVar, Context context, Looper looper, boolean z16, dd1.b0 b0Var, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            looper = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            b0Var = null;
        }
        return fVar.a(context, looper, z16, b0Var);
    }

    public final q a(Context context, Looper looper, boolean z16, dd1.b0 b0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        synchronized (this) {
            int i16 = q.O;
            if (16 <= i16) {
                m2.j("MicroMsg.AppBrandThumbMediaPlayer", "create, reach limit", null);
                return null;
            }
            q.O = i16 + 1;
            return new q(context, looper, z16, b0Var, null);
        }
    }
}
