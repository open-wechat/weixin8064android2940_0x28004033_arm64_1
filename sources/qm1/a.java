package qm1;

import android.text.TextUtils;
import cm1.j;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import nt0.w1;
import um1.a0;

/* loaded from: classes13.dex */
public class a implements g {

    /* renamed from: a, reason: collision with root package name */
    public MMActivity f338064a;

    /* renamed from: b, reason: collision with root package name */
    public p0 f338065b;

    /* renamed from: c, reason: collision with root package name */
    public j f338066c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f338067d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f338068e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f338069f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f338070g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f338071h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f338072i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f338073j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f338074k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f338075l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f338076m = false;

    public a(MMActivity mMActivity) {
        this.f338064a = mMActivity;
    }

    @Override // qm1.g
    public boolean a() {
        return ((TextUtils.isEmpty(this.f338066c.q0().f416322o) ^ true) && w() && v()) || this.f338067d;
    }

    @Override // qm1.g
    public boolean b() {
        return false;
    }

    @Override // qm1.g
    public boolean c() {
        return this.f338066c.x0().I != null;
    }

    @Override // qm1.g
    public boolean d() {
        return false;
    }

    @Override // qm1.g
    public boolean e() {
        return (this.f338066c.q0().f416331x == null || TextUtils.isEmpty(this.f338066c.q0().f416331x.f409521d)) ? false : true;
    }

    @Override // qm1.g
    public boolean f() {
        return false;
    }

    @Override // qm1.g
    public boolean g() {
        return !TextUtils.isEmpty(this.f338066c.x0().F);
    }

    @Override // qm1.g
    public boolean h() {
        if (this.f338066c.q0().f416324q == null || this.f338066c.q0().f416324q.size() < 1) {
            return false;
        }
        return (w() && v()) || this.f338067d;
    }

    @Override // qm1.g
    public boolean i() {
        int i16;
        return (this.f338065b.f89725a == 6 && (!this.f338066c.C() || this.f338066c.w())) || (i16 = this.f338065b.f89725a) == 5 || (i16 == 23 && this.f338066c.y());
    }

    @Override // qm1.g
    public boolean j() {
        return false;
    }

    @Override // qm1.g
    public boolean k() {
        return !this.f338066c.C();
    }

    @Override // qm1.g
    public boolean l() {
        return this instanceof b;
    }

    @Override // qm1.g
    public boolean m() {
        return this.f338068e;
    }

    @Override // qm1.g
    public boolean n() {
        return false;
    }

    @Override // qm1.g
    public boolean o() {
        return !this.f338066c.d();
    }

    @Override // qm1.g
    public boolean p() {
        return true;
    }

    @Override // qm1.g
    public boolean q() {
        return (this.f338066c.x0().M == null || this.f338066c.x0().M.f404797g == null || this.f338066c.x0().M.f404797g.size() <= 0 || TextUtils.isEmpty((CharSequence) this.f338066c.x0().M.f404797g.get(0))) ? false : true;
    }

    @Override // qm1.g
    public boolean r() {
        return false;
    }

    public String s() {
        return !TextUtils.isEmpty(this.f338066c.x0().T) ? this.f338066c.x0().T : this.f338066c.q0().f416325r == 0 ? this.f338064a.getString(R.string.aug) : this.f338066c.q0().f416326s == 0 ? !TextUtils.isEmpty(this.f338066c.x0().f397591z) ? this.f338066c.x0().f397591z : this.f338064a.getString(R.string.ara) : "";
    }

    public boolean t() {
        return !this.f338066c.a0() && (a0.u(this.f338065b.f89725a) || a0.w(this.f338065b.f89725a) || this.f338065b.f89725a == 23);
    }

    public boolean u() {
        return !this.f338066c.w() && this.f338065b.f89725a == 6;
    }

    public boolean v() {
        int i16;
        int i17 = this.f338065b.f89725a;
        return i17 == 3 || (i17 == 6 && this.f338066c.q0().f416321n == 0) || (i16 = this.f338065b.f89725a) == 4 || i16 == 5 || i16 == 15;
    }

    public boolean w() {
        return this.f338066c.q0().f416314d == 0 || this.f338066c.q0().f416314d == 1 || this.f338066c.q0().f416314d == 2;
    }

    public void x() {
        m2.j("MicroMsg.CardBaseShowLogic", "updateAcceptState()", null);
        if (!a0.u(this.f338065b.f89725a) && !a0.w(this.f338065b.f89725a)) {
            int i16 = this.f338065b.f89725a;
            if (i16 == 6) {
                if (this.f338066c.w()) {
                    this.f338068e = true;
                    this.f338069f = true;
                    this.f338072i = false;
                } else if (this.f338066c.C()) {
                    this.f338075l = true;
                    this.f338072i = true;
                    this.f338070g = true;
                    this.f338071h = true;
                } else {
                    this.f338068e = false;
                    this.f338069f = false;
                    this.f338072i = false;
                    this.f338070g = true;
                }
            } else if (a0.v(i16)) {
                this.f338068e = false;
                this.f338069f = false;
                this.f338070g = true;
                if (this.f338066c.C()) {
                    this.f338075l = true;
                    this.f338072i = true;
                    this.f338071h = true;
                } else {
                    this.f338076m = true;
                }
            } else if (this.f338065b.f89725a == 23) {
                if (this.f338066c.a0()) {
                    this.f338068e = true;
                    this.f338069f = true;
                    this.f338072i = false;
                    this.f338073j = true;
                } else {
                    this.f338068e = true;
                    this.f338069f = false;
                    this.f338072i = false;
                    this.f338073j = true;
                }
                if (!TextUtils.isEmpty(this.f338065b.f89728d) && !this.f338065b.f89728d.equals(w1.s()) && !this.f338066c.y()) {
                    m2.j("MicroMsg.CardBaseShowLogic", " detail page", null);
                    this.f338068e = false;
                    this.f338069f = false;
                    this.f338070g = true;
                    if (this.f338066c.C()) {
                        this.f338075l = true;
                        this.f338072i = true;
                        this.f338071h = true;
                    }
                }
            }
        } else if (this.f338066c.a0()) {
            this.f338068e = true;
            this.f338069f = true;
            this.f338074k = true;
            this.f338072i = true;
            this.f338073j = true;
        } else if (this.f338066c.a0()) {
            this.f338068e = false;
            this.f338069f = false;
            this.f338072i = false;
        } else {
            this.f338068e = true;
            this.f338069f = false;
            if (this.f338066c.e()) {
                this.f338075l = true;
                this.f338072i = true;
                this.f338071h = true;
            } else {
                this.f338072i = false;
            }
            this.f338073j = true;
        }
        if (this.f338066c.e()) {
            this.f338068e = false;
            this.f338069f = false;
            m2.j("MicroMsg.CardBaseShowLogic", "need direct jump!", null);
        } else {
            m2.j("MicroMsg.CardBaseShowLogic", "not need direct jump!", null);
        }
        if (this.f338067d) {
            this.f338068e = false;
            this.f338069f = false;
            m2.j("MicroMsg.CardBaseShowLogic", "updateAcceptView to gone!", null);
        } else if (this.f338068e) {
            this.f338067d = false;
            m2.j("MicroMsg.CardBaseShowLogic", "set mIsAcceptedCard is false!", null);
        } else {
            this.f338067d = true;
            m2.j("MicroMsg.CardBaseShowLogic", "set mIsAcceptedCard is true", null);
        }
        m2.j("MicroMsg.CardBaseShowLogic", "mIsAcceptedCard:" + this.f338067d, null);
    }
}
