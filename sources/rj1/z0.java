package rj1;

import android.content.Context;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class z0 extends bv4.w {

    /* renamed from: d */
    public tk1.b f346538d;

    /* renamed from: e */
    public xj1.n f346539e;

    /* renamed from: f */
    public xj1.c f346540f;

    /* renamed from: g */
    public xj1.i f346541g;

    /* renamed from: h */
    public xj1.h f346542h;

    /* renamed from: i */
    public ak1.b f346543i;

    public static tk1.b aa() {
        j1.b().c();
        if (sa().f346538d == null) {
            sa().f346538d = new tk1.b(j1.u().f345459f);
        }
        return sa().f346538d;
    }

    public static xj1.c da() {
        j1.b().c();
        if (sa().f346540f == null) {
            sa().f346540f = new xj1.c(((com.tencent.mm.plugin.brandservice.a) bv4.n0.c(com.tencent.mm.plugin.brandservice.a.class)).aa());
        }
        return sa().f346540f;
    }

    public static xj1.h fa() {
        j1.b().c();
        if (sa().f346542h == null) {
            sa().f346542h = new xj1.h(((com.tencent.mm.plugin.brandservice.a) bv4.n0.c(com.tencent.mm.plugin.brandservice.a.class)).aa());
            sa().f346542h.add(sa().f346542h);
        }
        return sa().f346542h;
    }

    public static xj1.n ga() {
        j1.b().c();
        if (sa().f346539e == null) {
            sa().f346539e = new xj1.n(((com.tencent.mm.plugin.brandservice.a) bv4.n0.c(com.tencent.mm.plugin.brandservice.a.class)).aa());
        }
        return sa().f346539e;
    }

    public static ak1.b ma() {
        j1.b().c();
        if (sa().f346543i == null) {
            sa().f346543i = new ak1.b(j1.u().f345459f);
        }
        return sa().f346543i;
    }

    public static z0 sa() {
        return (z0) bv4.n0.c(z0.class);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        com.tencent.wechat.iam.biz.o.f203015b.g(zj1.k.class.getName(), zj1.j.f445219a);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        if (sa().f346542h != null) {
            sa().f346542h.remove(sa().f346542h);
        }
        com.tencent.wechat.iam.biz.o.f203015b.h(zj1.k.class.getName());
    }
}
