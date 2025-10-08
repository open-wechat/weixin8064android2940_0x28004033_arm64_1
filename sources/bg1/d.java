package bg1;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes14.dex */
public class d extends zf1.f {

    /* renamed from: q */
    public static d f15390q;

    /* renamed from: k */
    public d0 f15391k;

    /* renamed from: l */
    public e f15392l;

    /* renamed from: m */
    public rg1.j f15393m;

    /* renamed from: n */
    public ag1.g f15394n;

    /* renamed from: o */
    public String f15395o = "tickit";

    /* renamed from: p */
    public PowerManager.WakeLock f15396p = null;

    public static d i() {
        if (f15390q == null) {
            d dVar = new d();
            f15390q = dVar;
            zf1.a.a(dVar);
        }
        return f15390q;
    }

    @Override // zf1.a
    public void b() {
        f15390q = null;
    }

    @Override // zf1.f
    public void c(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        x3.h(new a(this, (String) objArr[0]));
    }

    @Override // zf1.f
    public void f() {
        m2.j("MicroMsg.BackupMoveModel", "startWakeLock", null);
        x3.h(new b(this));
    }

    @Override // zf1.f
    public void g() {
        m2.j("MicroMsg.BackupMoveModel", "stopWakeLock", null);
        x3.h(new c(this));
    }

    public ag1.g h() {
        if (this.f15394n == null) {
            this.f15394n = new ag1.g();
        }
        return this.f15394n;
    }

    public e j() {
        if (this.f15392l == null) {
            this.f15392l = new e();
        }
        return this.f15392l;
    }

    public d0 k() {
        if (this.f15391k == null) {
            this.f15391k = new d0();
        }
        return this.f15391k;
    }

    public rg1.j l() {
        if (this.f15393m == null) {
            this.f15393m = new rg1.j();
        }
        return this.f15393m;
    }
}
