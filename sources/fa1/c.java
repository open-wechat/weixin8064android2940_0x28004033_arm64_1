package fa1;

import b93.v;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.s7;

/* loaded from: classes6.dex */
public class c extends v {

    /* renamed from: x */
    public final k6 f227595x;

    public c(s83.c cVar, k6 k6Var) {
        super(cVar);
        this.f227595x = k6Var;
        m2.j("MicroMsg.AppBrandMultiTaskHelper", "create, runtime:%s", Integer.valueOf(k6Var.hashCode()));
    }

    @Override // b93.b
    public void B(boolean z16) {
        j();
        super.B(z16);
    }

    @Override // b93.b
    public boolean F(int i16) {
        return i16 != 3;
    }

    @Override // b93.v
    public boolean U(int i16, boolean z16) {
        j();
        return super.U(i16, z16);
    }

    @Override // b93.b, b93.e
    public boolean c(int i16) {
        return i16 != 3;
    }

    @Override // b93.b, b93.e
    public void j() {
        try {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = this.f227595x.a0();
            if (appBrandInitConfigWCA0 != null) {
                this.f13397a.E0().set(5, appBrandInitConfigWCA0.f72850f);
                this.f13397a.E0().set(0, appBrandInitConfigWCA0.f72849e);
                if (this.f227595x.f70472o.f72851g == 1) {
                    this.f13397a.E0().set(8, a3.f181960a.getString(R.string.j9));
                } else if (this.f227595x.f70472o.f72851g == 2) {
                    this.f13397a.E0().set(8, a3.f181960a.getString(R.string.j8));
                } else {
                    this.f13397a.E0().set(8, null);
                }
                s7 s7Var = new s7();
                s7Var.set(0, appBrandInitConfigWCA0.f72848d);
                s7Var.set(1, appBrandInitConfigWCA0.f28810x);
                s7Var.set(2, Integer.valueOf(appBrandInitConfigWCA0.f72851g));
                s7Var.set(3, Integer.valueOf(appBrandInitConfigWCA0.f28816z));
                m2.j("MicroMsg.AppBrandMultiTaskHelper", "fillMultiTaskInfo username:%s,appid:%s,versionType:%d", s7Var.getString(1), s7Var.getString(0), Integer.valueOf(s7Var.getInteger(2)));
                this.f13397a.field_data = s7Var.toByteArray();
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandMultiTaskHelper", "onMenuMultiTaskSelected error, ex = " + e16.getMessage(), null);
        }
    }

    @Override // b93.b
    public boolean v() {
        return false;
    }

    @Override // b93.b
    public boolean x() {
        return ((e) this.f13431d).g();
    }

    @Override // b93.v, b93.b
    public void y(int i16, String str) {
        super.y(i16, str);
    }
}
