package qm1;

import android.text.TextUtils;
import com.tencent.mm.plugin.card.ui.p0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h extends a {
    @Override // qm1.a, qm1.g
    public boolean a() {
        return false;
    }

    @Override // qm1.a, qm1.g
    public boolean c() {
        return false;
    }

    @Override // qm1.a, qm1.g
    public boolean e() {
        return false;
    }

    @Override // qm1.a, qm1.g
    public boolean f() {
        return !this.f338067d && this.f338066c.x0().S == 1;
    }

    @Override // qm1.a, qm1.g
    public boolean g() {
        if (super.g() || f()) {
            return true;
        }
        return this.f338066c.i() && this.f338067d;
    }

    @Override // qm1.a, qm1.g
    public boolean i() {
        return false;
    }

    @Override // qm1.a, qm1.g
    public boolean k() {
        return false;
    }

    @Override // qm1.a, qm1.g
    public boolean n() {
        return this.f338065b.f89725a == 3;
    }

    @Override // qm1.a, qm1.g
    public boolean p() {
        return this.f338067d;
    }

    @Override // qm1.a, qm1.g
    public boolean q() {
        return this.f338067d && super.q();
    }

    @Override // qm1.a, qm1.g
    public boolean r() {
        ArrayList arrayListH = nm1.f.h(this.f338066c.f());
        p0 p0Var = this.f338065b;
        if ((!p0Var.f89731g || p0Var.f89725a == 4) && !TextUtils.isEmpty(this.f338066c.a())) {
            return true;
        }
        return (this.f338065b.f89731g && arrayListH.size() > 0) || (!TextUtils.isEmpty(this.f338066c.a()) && n());
    }

    @Override // qm1.a
    public void x() {
        super.x();
    }
}
