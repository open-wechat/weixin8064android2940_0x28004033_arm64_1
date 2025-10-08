package com.tencent.mm.booter;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public abstract class n {
    public static boolean a(Context context, String str, boolean z16) {
        boolean z17;
        boolean z18;
        if ((!str.equals("noop") || (com.tencent.mm.sdk.platformtools.a0.f181955j && com.tencent.mm.sdk.platformtools.a0.f181954i)) && rg0.k2.c(context)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceHelper", "fully exited, no need to start service", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceHelper", "ensure service running, type=%s ifRepeat=%s", str, Boolean.valueOf(z16));
        Intent intent = new Intent(context, (Class<?>) CoreService.class);
        intent.setFlags(268435456);
        intent.putExtra("START_TYPE", str);
        if (o.d()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceHelper", "ensureServiceInstance() bindService", null);
            if (ht4.b1.f264819b) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceHelper", "ensureServiceInstance, disable push", null);
            } else {
                com.tencent.mm.sdk.platformtools.a3.f181960a.bindService(intent, new com.tencent.mm.app.e0(), 1);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceHelper", "ensureServiceInstance() startService", null);
            try {
                context.startService(intent);
                z17 = false;
                z18 = false;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceHelper", "ensureServiceInstance() Exception = %s, Detail = %s SDK_INT = %s", e16.getClass().toString(), e16.getMessage(), Integer.valueOf(Build.VERSION.SDK_INT));
                z17 = e16 instanceof IllegalStateException;
                if (eo.h.c(26)) {
                    r4 r4VarA = o.a();
                    boolean zB = o.b(context);
                    if (r4VarA.getBoolean("service_first_crash", true)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ensureServiceInstance() startService service_first_crash=true result=%s", Boolean.valueOf(zB));
                        r4VarA.putBoolean("service_first_crash", false);
                        ql3.f fVar = ql3.f.INSTANCE;
                        fVar.idkeyStat(954L, 80L, 1L, false);
                        if (z17) {
                            o.h(false);
                            r4VarA.putBoolean("service_IllegalStateException", true);
                            fVar.idkeyStat(954L, 81L, 1L, false);
                            if (zB) {
                                fVar.idkeyStat(954L, 82L, 1L, false);
                            } else {
                                r4VarA.putBoolean("crash_not_ignore", true);
                                fVar.idkeyStat(954L, 83L, 1L, false);
                            }
                        } else {
                            fVar.idkeyStat(954L, 86L, 1L, false);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ensureServiceInstance() startService service_first_crash=false result=%s", Boolean.valueOf(zB));
                        if (z17) {
                            o.h(false);
                            if (r4VarA.getBoolean("service_IllegalStateException", false)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ensureServiceInstance() startService service_first_crash=false service_IllegalStateException=true", null);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ensureServiceInstance() startService service_first_crash=false service_IllegalStateException=false", null);
                                r4VarA.putBoolean("service_IllegalStateException", true);
                                ql3.f fVar2 = ql3.f.INSTANCE;
                                fVar2.idkeyStat(954L, 87L, 1L, false);
                                if (zB) {
                                    fVar2.idkeyStat(954L, 82L, 1L, false);
                                } else {
                                    r4VarA.putBoolean("crash_not_ignore", true);
                                    fVar2.idkeyStat(954L, 83L, 1L, false);
                                }
                            }
                        }
                    }
                }
                z18 = true;
            }
            if (eo.h.c(26)) {
                if (eo.h.c(26)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ensureServiceInstance() startService crash_not_ignore=%s service_IllegalStateException=%s", Boolean.valueOf(o.a().getBoolean("crash_not_ignore", false)), Boolean.valueOf(o.b(context)));
                    if (o.a().getBoolean("crash_not_ignore", false) && o.b(context) && !z18) {
                        r4 r4VarA2 = o.a();
                        r4VarA2.getClass();
                        r4VarA2.putBoolean("crash_not_ignore", false);
                        ql3.f.INSTANCE.idkeyStat(954L, 85L, 1L, false);
                    }
                }
                if (z17) {
                    if (z16) {
                        return a(context, str, false);
                    }
                    return false;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "if_26_num=%s  if_ignore_false=%s  ignore_true=%s", Boolean.valueOf(o.a().getBoolean("if_26_num", true)), Boolean.valueOf(o.a().getBoolean("if_ignore_false", true)), Boolean.valueOf(o.a().getBoolean("ignore_true", false)));
        if (eo.h.c(26) && o.a().getBoolean("if_26_num", true)) {
            r4 r4VarA3 = o.a();
            r4VarA3.getClass();
            r4VarA3.putBoolean("if_26_num", false);
            ql3.f.INSTANCE.idkeyStat(954L, 92L, 1L, false);
        }
        if (eo.h.c(26)) {
            if (o.b(context)) {
                r4 r4VarA4 = o.a();
                r4VarA4.getClass();
                r4VarA4.putBoolean("ignore_true", true);
            } else if (o.a().getBoolean("if_ignore_false", true)) {
                r4 r4VarA5 = o.a();
                r4VarA5.getClass();
                r4VarA5.putBoolean("if_ignore_false", false);
                ql3.f fVar3 = ql3.f.INSTANCE;
                fVar3.idkeyStat(954L, 90L, 1L, false);
                if (o.a().getBoolean("ignore_true", false)) {
                    fVar3.idkeyStat(954L, 91L, 1L, false);
                }
            }
        }
        return true;
    }

    public static void b(String str) {
        ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).Ia(str);
    }
}
