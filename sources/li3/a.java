package li3;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.c1;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import em0.j;
import java.util.HashMap;
import java.util.Map;
import js0.q7;
import kotlin.jvm.internal.o;
import tw4.u7;
import zj0.n0;

/* loaded from: classes3.dex */
public final class a extends c1 {

    /* renamed from: d */
    public final y f298282d;

    /* renamed from: e */
    public final j f298283e;

    /* renamed from: f */
    public final HashMap f298284f;

    /* renamed from: g */
    public final HashMap f298285g;

    /* renamed from: h */
    public final HashMap f298286h;

    /* renamed from: i */
    public final j0 f298287i;

    /* renamed from: m */
    public final j0 f298288m;

    /* renamed from: n */
    public boolean f298289n;

    /* renamed from: o */
    public final boolean f298290o;

    public a(y owner, j cameraUsage) {
        o.g(owner, "owner");
        o.g(cameraUsage, "cameraUsage");
        this.f298282d = owner;
        this.f298283e = cameraUsage;
        this.f298284f = new HashMap();
        this.f298285g = new HashMap();
        HashMap map = new HashMap();
        this.f298286h = map;
        this.f298287i = new j0();
        this.f298288m = new j0();
        map.put(10, new j0());
        map.put(11, new j0());
        map.put(12, new j0());
        map.put(13, new j0());
        map.put(14, new j0());
        map.put(15, new j0());
        map.put(16, new j0());
        ((q7) ((n0) bv4.n0.c(n0.class))).getClass();
        this.f298290o = as0.b.f8844a.a();
    }

    public static /* synthetic */ void I3(a aVar, int i16, int i17, Bundle bundle, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            bundle = null;
        }
        aVar.G3(i16, i17, bundle);
    }

    public static void J3(a aVar, int i16, boolean z16, Bundle bundle, boolean z17, boolean z18, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        boolean z19 = (i17 & 8) != 0 ? true : z17;
        boolean z26 = (i17 & 16) != 0 ? true : z18;
        j0 j0Var = (j0) aVar.f298285g.get(Integer.valueOf(i16));
        if (j0Var == null) {
            return;
        }
        j0Var.postValue(new c(i16, z16, bundle2, z19, z26));
    }

    public final int A3(int i16) {
        d dVar;
        j0 j0Var = (j0) this.f298286h.get(Integer.valueOf(i16));
        if (j0Var == null || (dVar = (d) j0Var.getValue()) == null) {
            return 4;
        }
        return dVar.f298299b;
    }

    public final boolean B3(int i16) {
        c cVar;
        j0 j0Var = (j0) this.f298285g.get(Integer.valueOf(i16));
        if (j0Var == null || (cVar = (c) j0Var.getValue()) == null) {
            return false;
        }
        return cVar.f298294b;
    }

    public final Integer C3(int i16) {
        for (Map.Entry entry : this.f298284f.entrySet()) {
            if (((Number) entry.getValue()).intValue() == i16) {
                return (Integer) entry.getKey();
            }
        }
        return null;
    }

    public final void D3(int i16, k0 observer) {
        o.g(observer, "observer");
        j0 j0Var = (j0) this.f298286h.get(Integer.valueOf(i16));
        if (j0Var == null) {
            return;
        }
        j0Var.observe(this.f298282d, observer);
    }

    public final void E3(k0 observer) {
        o.g(observer, "observer");
        this.f298288m.observe(this.f298282d, observer);
    }

    public final void F3(int i16, k0 observer) {
        o.g(observer, "observer");
        j0 j0Var = (j0) this.f298285g.get(Integer.valueOf(i16));
        if (j0Var == null) {
            return;
        }
        j0Var.observe(this.f298282d, observer);
    }

    public final void G3(int i16, int i17, Bundle bundle) {
        j0 j0Var = (j0) this.f298286h.get(Integer.valueOf(i16));
        if (j0Var == null) {
            return;
        }
        j0Var.postValue(new d(i16, i17, bundle));
    }

    public final void K3(int i16, boolean z16, Context context) {
        o.g(context, "context");
        if (z16) {
            return;
        }
        u7.m(context, is4.a.r(context, R.string.hm1));
        J3(this, i16, false, null, false, false, 28, null);
    }

    public final void L3(vi3.n0 value) {
        o.g(value, "value");
        this.f298287i.postValue(value);
    }
}
