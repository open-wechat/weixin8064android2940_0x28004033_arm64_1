package wp2;

import android.app.Application;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.stubs.logger.Log;
import dz0.w6;
import kotlin.jvm.internal.o;
import pp2.f5;
import wq4.di0;
import wq4.fh0;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f394224a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f394225b;

    /* renamed from: c, reason: collision with root package name */
    public static fh0 f394226c;

    /* renamed from: d, reason: collision with root package name */
    public static String f394227d;

    static {
        c cVar = new c();
        f394224a = cVar;
        f394226c = cVar.b();
        f394227d = "";
        x.INSTANCE.a(new a());
        Context context = a3.f181960a;
        o.e(context, "null cannot be cast to non-null type android.app.Application");
        ((Application) context).registerActivityLifecycleCallbacks(new b());
    }

    public static final void a(String scene) {
        o.g(scene, "scene");
        di0 di0VarF = f394224a.f(scene);
        if (di0VarF == null) {
            return;
        }
        di0VarF.set(1, Integer.valueOf(di0VarF.getInteger(1) + 1));
    }

    public static final void e(String scene) {
        o.g(scene, "scene");
        di0 di0VarF = f394224a.f(scene);
        if (di0VarF == null) {
            return;
        }
        di0VarF.set(2, Integer.valueOf(di0VarF.getInteger(2) + 1));
    }

    public final fh0 b() {
        fh0 fh0Var = new fh0();
        fh0Var.set(0, new di0());
        fh0Var.set(2, new di0());
        fh0Var.set(1, new di0());
        return fh0Var;
    }

    public final void c(String scene) {
        o.g(scene, "scene");
        di0 di0VarF = f(scene);
        if (di0VarF != null && di0VarF.getLong(4) == 0) {
            di0VarF.set(4, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void d(String scene) {
        o.g(scene, "scene");
        di0 di0VarF = f(scene);
        if (di0VarF != null && di0VarF.getLong(4) > 0) {
            di0VarF.set(3, Integer.valueOf(di0VarF.getInteger(3) + ((int) ((System.currentTimeMillis() - di0VarF.getLong(4)) / 1000))));
            di0VarF.set(4, 0L);
        }
    }

    public final di0 f(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1274447834) {
            if (iHashCode != 114040) {
                if (iHashCode == 3322092 && str.equals("live")) {
                    return (di0) f394226c.getCustom(2);
                }
            } else if (str.equals("sns")) {
                return (di0) f394226c.getCustom(0);
            }
        } else if (str.equals("finder")) {
            return (di0) f394226c.getCustom(1);
        }
        return null;
    }

    public final fh0 g(int i16) {
        fh0 fh0Var = f394226c;
        fh0Var.set(3, Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
        kr2 kr2VarG0 = ((w6) ((f5) n0.c(f5.class))).ke().G0("FinderEntrance");
        di0 di0Var = (di0) fh0Var.getCustom(1);
        if (di0Var != null) {
            di0Var.set(0, Integer.valueOf(kr2VarG0 == null ? 0 : 1));
        }
        kr2 kr2VarG02 = ((w6) ((f5) n0.c(f5.class))).ke().G0("FinderLiveEntrance");
        di0 di0Var2 = (di0) fh0Var.getCustom(2);
        if (di0Var2 != null) {
            di0Var2.set(0, Integer.valueOf(kr2VarG02 == null ? 0 : 1));
        }
        di0 di0Var3 = (di0) fh0Var.getCustom(0);
        if (di0Var3 != null) {
            di0Var3.set(0, Integer.valueOf(f394225b ? 1 : 0));
        }
        StringBuilder sb6 = new StringBuilder("[take#");
        sb6.append(i16);
        sb6.append("] ");
        sb6.append(fh0Var.getInteger(3));
        sb6.append(" sns=");
        di0 di0Var4 = (di0) fh0Var.getCustom(0);
        sb6.append(di0Var4 != null ? d.a(di0Var4) : null);
        sb6.append(" live=");
        di0 di0Var5 = (di0) fh0Var.getCustom(2);
        sb6.append(di0Var5 != null ? d.a(di0Var5) : null);
        sb6.append(" finder=");
        di0 di0Var6 = (di0) fh0Var.getCustom(1);
        sb6.append(di0Var6 != null ? d.a(di0Var6) : null);
        Log.i("FindMoreFriendEntranceExpose", sb6.toString());
        fh0 fh0VarB = b();
        di0 di0Var7 = (di0) fh0VarB.getCustom(0);
        if (di0Var7 != null) {
            di0 di0Var8 = (di0) f394226c.getCustom(0);
            di0Var7.set(4, Long.valueOf(di0Var8 != null ? di0Var8.getLong(4) : 0L));
        }
        di0 di0Var9 = (di0) fh0VarB.getCustom(1);
        if (di0Var9 != null) {
            di0 di0Var10 = (di0) f394226c.getCustom(1);
            di0Var9.set(4, Long.valueOf(di0Var10 != null ? di0Var10.getLong(4) : 0L));
        }
        di0 di0Var11 = (di0) fh0VarB.getCustom(2);
        if (di0Var11 != null) {
            di0 di0Var12 = (di0) f394226c.getCustom(2);
            di0Var11.set(4, Long.valueOf(di0Var12 != null ? di0Var12.getLong(4) : 0L));
        }
        f394226c = fh0VarB;
        return fh0Var;
    }
}
