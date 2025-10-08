package ng1;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes14.dex */
public class a extends zf1.f {

    /* renamed from: n */
    public static a f311045n;

    /* renamed from: k */
    public u f311046k;

    /* renamed from: l */
    public g f311047l;

    /* renamed from: m */
    public f f311048m;

    public static a h() {
        if (f311045n == null) {
            a aVar = new a();
            f311045n = aVar;
            zf1.a.a(aVar);
        }
        return f311045n;
    }

    @Override // zf1.a
    public void b() {
        f311045n = null;
    }

    @Override // zf1.f
    public void c(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        Context context = (Context) objArr[0];
        h().i().h();
        hg1.i.O();
        oq4.l.D(new Intent().setClassName(context, "com.tencent.mm.plugin.backup.bakoldlogic.bakoldmodel.BakOldUSBService"));
    }

    @Override // zf1.f
    public void f() {
    }

    @Override // zf1.f
    public void g() {
    }

    public f i() {
        if (this.f311048m == null) {
            this.f311048m = new f();
        }
        return this.f311048m;
    }

    public g j() {
        if (this.f311047l == null) {
            this.f311047l = new g();
        }
        return this.f311047l;
    }

    public u k() {
        if (this.f311046k == null) {
            this.f311046k = new u();
        }
        return this.f311046k;
    }
}
