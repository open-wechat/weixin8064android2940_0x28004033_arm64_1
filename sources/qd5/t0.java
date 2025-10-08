package qd5;

import android.util.SparseArray;

/* loaded from: classes15.dex */
public class t0 extends d {

    /* renamed from: c, reason: collision with root package name */
    public String f335787c = null;

    /* renamed from: d, reason: collision with root package name */
    public final int f335788d;

    /* renamed from: e, reason: collision with root package name */
    public final pd5.e f335789e;

    /* renamed from: f, reason: collision with root package name */
    public final pd5.e f335790f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f335791g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f335792h;

    public t0(int i16, pd5.e eVar, pd5.e eVar2, boolean z16, boolean z17) {
        this.f335788d = -1;
        this.f335789e = null;
        this.f335790f = null;
        this.f335791g = false;
        this.f335792h = false;
        this.f335788d = i16;
        this.f335789e = eVar;
        this.f335791g = z16;
        this.f335792h = z17;
        this.f335790f = eVar2;
    }

    @Override // qd5.f
    public void c() {
        if (dd5.a.j() || !this.f335792h) {
            i();
        } else {
            gd5.h.a("Soter.TaskPrepareAuthKey", "soter: ask not found, but required to generate it. start generate", new Object[0]);
            jd5.b.d(new q0(this), false, this.f335790f);
        }
    }

    @Override // qd5.f
    public boolean d() {
        return true;
    }

    @Override // qd5.f
    public void f() {
        gd5.h.f("Soter.TaskPrepareAuthKey", "soter: cancelled prepare authkey: %s", this.f335787c);
        dd5.a.s(this.f335787c, false);
    }

    @Override // qd5.f
    public boolean g() {
        boolean zL;
        if (!md5.d.b().d()) {
            gd5.h.f("Soter.TaskPrepareAuthKey", "soter: not initialized yet", new Object[0]);
            b(new ld5.c(1008));
            return true;
        }
        if (!md5.d.b().e()) {
            gd5.h.f("Soter.TaskPrepareAuthKey", "soter: not support soter", new Object[0]);
            b(new ld5.c(2));
            return true;
        }
        SparseArray sparseArrayA = md5.d.b().a();
        int i16 = this.f335788d;
        String str = (String) sparseArrayA.get(i16, "");
        this.f335787c = str;
        if (gd5.l.b(str)) {
            gd5.h.f("Soter.TaskPrepareAuthKey", "soter: request prepare auth key scene: %d, but key name is not registered. Please make sure you register the scene in init", new Object[0]);
            b(new ld5.c(1009, String.format("auth scene %d not initialized in map", Integer.valueOf(i16))));
            return true;
        }
        boolean zJ = dd5.a.j();
        if (!zJ && dd5.a.i(this.f335787c)) {
            gd5.h.f("Soter.TaskPrepareAuthKey", "soter: no ask but has auth key. delete the auth key as well", new Object[0]);
            dd5.a.s(this.f335787c, false);
        }
        if (!zJ && !this.f335792h) {
            gd5.h.f("Soter.TaskPrepareAuthKey", "soter: has not generate app secure key yet and not require to generate it", new Object[0]);
            b(new ld5.c(3));
            return true;
        }
        if (dd5.a.i(this.f335787c)) {
            String str2 = this.f335787c;
            hd5.b bVar = dd5.a.f210295c;
            if (bVar == null) {
                gd5.h.b("Soter.SoterCore", "soter: isAuthKeyValid IMPL is null, not support soter", new Object[0]);
                zL = false;
            } else {
                zL = bVar.l(str2, true);
            }
            if (!zL) {
                gd5.h.f("Soter.TaskPrepareAuthKey", "soter: already has auth key but not valid. delete it already and re-generate", new Object[0]);
                return false;
            }
        }
        if (!dd5.a.i(this.f335787c) || this.f335791g) {
            if (this.f335789e == null) {
                gd5.h.f("Soter.TaskPrepareAuthKey", "soter: it is strongly recommended that you provide a net wrapper to check and upload AuthKey validation from server! Please make sure you upload it later", new Object[0]);
            }
            return false;
        }
        gd5.h.c("Soter.TaskPrepareAuthKey", "soter: already has key. do not need generate again", new Object[0]);
        b(new ld5.c(0, dd5.a.e(this.f335787c)));
        return true;
    }

    public final void i() {
        h(this.f335787c, 1);
        n.a().c(new od5.b(new od5.c(2, this.f335787c, false, this.f335791g, new r0(this), null)));
    }
}
