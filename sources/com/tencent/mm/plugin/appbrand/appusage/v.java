package com.tencent.mm.plugin.appbrand.appusage;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.app.h9;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@cv4.b
/* loaded from: classes8.dex */
public final class v extends bv4.w implements ht4.j0, y5 {

    /* renamed from: e, reason: collision with root package name */
    public static v f72176e;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f72177d = new AtomicBoolean(false);

    static {
        new q(null);
    }

    public static final void aa(v vVar, LocalUsageInfo localUsageInfo) {
        vVar.getClass();
        String strG0 = h9.ya().G0(h21.d1.a(localUsageInfo.f71955e), "true");
        kotlin.jvm.internal.o.d(strG0);
        if (Boolean.parseBoolean(strG0)) {
            return;
        }
        h9.ya().e(h21.d1.a(localUsageInfo.f71955e));
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int Fc(String str, int i16, boolean z16) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        w2 w2Var = (w2) h9.Ma(w2.class);
        kotlin.jvm.internal.o.d(str);
        return w2Var.e0(str, i16, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean Ff(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        w2 w2Var = (w2) h9.Ma(w2.class);
        kotlin.jvm.internal.o.d(str);
        return w2Var.O0(str, i16, true);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean N1(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return Z1(h21.q3.e(str), i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public List Ng(int i16, x5 x5Var) {
        w2 w2Var;
        if (i16 > 0 && (w2Var = (w2) h9.Ma(w2.class)) != null) {
            return w2Var.t0(i16, x5Var);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int P6() {
        return x2.h();
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean Z1(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        w2 w2Var = (w2) h9.Ma(w2.class);
        kotlin.jvm.internal.o.d(str);
        return w2Var.G0(str, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public List Zc(int i16, x5 x5Var, int i17) {
        w2 w2Var;
        if (i16 > 0 && (w2Var = (w2) h9.Ma(w2.class)) != null) {
            return w2Var.x0(i16, x5Var, i17);
        }
        return null;
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var) {
        add(o0Var, Looper.getMainLooper());
    }

    public final boolean da(List list, r rVar, boolean z16) {
        if (list == null) {
            if (!vs4.c.a()) {
                return false;
            }
            nh5.a.g("reorderList is NULL", false);
        }
        this.f72177d.set(true);
        u uVar = new u(this, list, z16, rVar);
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            ((rd5.t0) rd5.t0.f344539d).b(uVar, "MicroMsg.AppBrandCollectionStorageExport[collection]");
        } else {
            uVar.run();
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int getCount() {
        w2 w2Var = (w2) h9.Ma(w2.class);
        if (w2Var != null) {
            return w2Var.s0();
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    /* renamed from: if, reason: not valid java name */
    public boolean mo102if(List list, int i16) {
        r tVar = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionStorageExport[collection]", "reorder reason = " + i16, null);
        if (i16 == 0) {
            tVar = new t(this);
        } else if (i16 == 1) {
            tVar = new s(this);
        }
        return da(list, tVar, true);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int mb(String str, int i16) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        w2 w2Var = (w2) h9.Ma(w2.class);
        kotlin.jvm.internal.o.d(str);
        return w2Var.e0(str, i16, true);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        h9.aa().getClass();
        h9.Ra();
        f72176e = this;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        f72176e = null;
    }

    @Override // ht4.j0
    public void remove(ht4.o0 o0Var) {
        w2 w2Var = (w2) h9.Ma(w2.class);
        if (w2Var != null) {
            w2Var.remove(o0Var);
        }
        h21.s3 s3VarPa = h9.Pa();
        if (s3VarPa != null) {
            s3VarPa.remove(o0Var);
        }
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var, Looper looper) {
        w2 w2Var = (w2) h9.Ma(w2.class);
        if (w2Var != null) {
            w2Var.add(o0Var, looper);
        }
        h21.s3 s3VarPa = h9.Pa();
        if (s3VarPa != null) {
            s3VarPa.add(o0Var, looper);
        }
    }

    @Override // ht4.j0
    public void add(String str, ht4.o0 o0Var) {
        w2 w2Var = (w2) h9.Ma(w2.class);
        if (w2Var != null) {
            w2Var.add(str, o0Var);
        }
        h21.s3 s3VarPa = h9.Pa();
        if (s3VarPa != null) {
            s3VarPa.add(str, o0Var);
        }
    }
}
