package aj0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import bv4.n0;
import g70.f;
import h70.j;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import pp4.u;

/* loaded from: classes3.dex */
public abstract class a implements dj0.a {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f3734d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f3735e;

    public a(ViewGroup root, c broadcast) {
        o.g(root, "root");
        o.g(broadcast, "broadcast");
        this.f3734d = root;
        this.f3735e = new HashMap();
        broadcast.registerPlugin(this);
    }

    public static boolean r0(a aVar, String permission, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkPermission");
        }
        if ((i18 & 4) != 0) {
            i17 = aVar.hashCode();
        }
        aVar.getClass();
        o.g(permission, "permission");
        j jVar = (j) n0.c(j.class);
        Context context = aVar.f3734d.getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((f) jVar).getClass();
        boolean zA = u.a((Activity) context, permission, i16, "", "");
        if (!zA) {
            aVar.f3735e.put(Integer.valueOf(i16), Integer.valueOf(i17));
        }
        return zA;
    }

    public void A0(int i16, int i17, Intent intent) {
    }

    public boolean B0() {
        return false;
    }

    public void D0(LinkedHashMap micUserMap) {
        o.g(micUserMap, "micUserMap");
    }

    public abstract void E0(int i16);

    public void F0(int i16, int i17, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
    }

    public void G0(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        Integer num = (Integer) this.f3735e.get(Integer.valueOf(i16));
        if (num == null) {
            num = 0;
        }
        F0(i16, num.intValue(), permissions, grantResults);
    }

    public boolean H0() {
        return false;
    }

    public void I0() {
    }

    public void J0() {
    }

    public abstract void K0(int i16);

    public void L0() {
    }

    public abstract void M0(b bVar, Bundle bundle);

    public void N0() {
    }

    public abstract void O0();

    @Override // dj0.a
    public abstract String name();

    public void q0(int i16, int i17, Bundle bundle) {
    }

    public int s0() {
        Context context = this.f3734d.getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation();
    }

    public final ViewGroup t0() {
        return this.f3734d;
    }

    public int u0() {
        return this.f3734d.getVisibility();
    }

    public boolean v0() {
        return this.f3734d.getContext().getResources().getConfiguration().orientation == 2;
    }

    public void w0(boolean z16, int i16) {
    }

    public abstract void y0();
}
