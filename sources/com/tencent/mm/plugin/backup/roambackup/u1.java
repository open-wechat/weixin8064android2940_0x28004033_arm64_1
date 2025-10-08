package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.storage.b4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import nt0.g9;
import org.json.JSONObject;
import r53.i3;

/* loaded from: classes7.dex */
public final class u1 {

    /* renamed from: a */
    public static final u1 f87319a = new u1();

    /* renamed from: b */
    public static final oh5.g f87320b;

    /* renamed from: c */
    public static final r6 f87321c;

    /* renamed from: d */
    public static final r6 f87322d;

    /* renamed from: e */
    public static final r6 f87323e;

    /* renamed from: f */
    public static final String f87324f;

    /* renamed from: g */
    public static final String f87325g;

    static {
        oh5.g gVarA = oh5.h.a(s1.f87296d);
        f87320b = gVarA;
        r6 r6Var = new r6((r6) ((oh5.n) gVarA).getValue(), "sdk");
        f87321c = r6Var;
        r6 r6Var2 = new r6(r6Var, "download");
        f87322d = r6Var2;
        f87323e = new r6(r6Var, "upload");
        String strO = new r6(r6Var2, "chat_package").o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        f87324f = strO;
        String strO2 = new r6(r6Var, "roam_backupper.db").o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        f87325g = strO2;
    }

    public final boolean a(Context context, di5.a callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (!((b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ma()).q0()) {
            return true;
        }
        g9.a();
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getString(R.string.a7f));
        r1Var.l(new r1(callback));
        r1Var.o();
        return false;
    }

    public final void b(r6 r6Var) {
        boolean z16;
        vc5.g.c("RoamBackupUtil", "Try to delete cache dir, path=" + r6Var.o());
        if (r6Var.m()) {
            long jNanoTime = System.nanoTime();
            r6 r6Var2 = new r6((r6) ((oh5.n) f87320b).getValue(), "temp_dir");
            r6 r6Var3 = new r6(r6Var2, String.valueOf(jNanoTime));
            synchronized (i2.f87201a) {
                z16 = i2.f87202b;
            }
            if (z16) {
                synchronized (jh1.f0.f279941v) {
                    if (jh1.i1.f279987a.b(jh1.f1.f279963d) > 0) {
                        vc5.g.c("RoamBackupUtil", "Task is running, skip deleting cache.");
                    } else if (r6Var.m() && !w6.w(r6Var.o(), r6Var3.o())) {
                        vc5.g.a("RoamBackupUtil", "Fail to rename dir from " + r6Var + " to " + r6Var3);
                    }
                }
            } else if (r6Var.m() && !w6.w(r6Var.o(), r6Var3.o())) {
                vc5.g.a("RoamBackupUtil", "Fail to rename dir from " + r6Var + " to " + r6Var3);
            }
            r6[] r6VarArrE = r6Var2.E();
            if (r6VarArrE != null) {
                for (r6 r6Var4 : r6VarArrE) {
                    vc5.g.c("RoamBackupUtil", "delete temp file=" + r6Var4.o() + ", ret=" + (r6Var4.w() ? w6.g(r6Var4.o(), true) : r6Var4.l()) + '.');
                }
            }
        }
    }

    public final Object c(Object obj) {
        String name;
        if (obj == null) {
            return JSONObject.NULL;
        }
        if (kotlin.jvm.internal.o.b(obj, JSONObject.NULL)) {
            return obj;
        }
        try {
            if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
                Package r06 = obj.getClass().getPackage();
                boolean z16 = false;
                if (r06 != null && (name = r06.getName()) != null && wk5.i0.w(name, "java.", false)) {
                    z16 = true;
                }
                if (z16) {
                    return obj.toString();
                }
                return null;
            }
            return obj;
        } catch (Exception unused) {
            return null;
        }
    }
}
