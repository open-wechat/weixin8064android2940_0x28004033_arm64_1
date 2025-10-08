package qb2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.jd1;
import wq4.ku1;
import wq4.th1;

/* loaded from: classes3.dex */
public class vc implements fd, id, gd, hd {

    /* renamed from: j, reason: collision with root package name */
    public static final uc f335029j = new uc(null);

    /* renamed from: a, reason: collision with root package name */
    public final ku1 f335030a;

    /* renamed from: b, reason: collision with root package name */
    public String f335031b;

    /* renamed from: c, reason: collision with root package name */
    public int f335032c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f335033d;

    /* renamed from: e, reason: collision with root package name */
    public int f335034e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f335035f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f335036g;

    /* renamed from: h, reason: collision with root package name */
    public String f335037h;

    /* renamed from: i, reason: collision with root package name */
    public jd1 f335038i;

    public vc(ku1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f335030a = msg;
        this.f335031b = "";
        this.f335037h = "";
    }

    @Override // qb2.fd
    public th1 A() {
        return (th1) this.f335030a.getCustom(11);
    }

    @Override // qb2.fd
    public Object B() {
        return null;
    }

    @Override // qb2.fd
    public String C() {
        return this.f335030a.getString(14);
    }

    public final void D(FinderContact finderContact, int i16) {
        ku1 ku1Var = this.f335030a;
        if (((th1) ku1Var.getCustom(8)) == null) {
            ku1Var.set(8, new th1());
        }
        th1 th1Var = (th1) ku1Var.getCustom(8);
        if (th1Var != null) {
            if (finderContact != null) {
                th1Var.set(0, finderContact);
            }
            th1Var.set(7, Integer.valueOf(i16));
        }
        if (finderContact != null) {
            ku1Var.set(0, finderContact.getNickname());
        }
    }

    @Override // qb2.fd
    public String a() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f335030a.getCustom(8);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getUsername();
    }

    @Override // qb2.kd
    public void b(boolean z16) {
        this.f335033d = z16;
    }

    @Override // qb2.id
    public void c(boolean z16) {
        this.f335035f = z16;
    }

    @Override // qb2.fd
    public String e() {
        String string = this.f335030a.getString(9);
        return string == null ? "" : string;
    }

    @Override // qb2.id
    public boolean f() {
        return this.f335036g;
    }

    @Override // qb2.fd
    public int g() {
        return this.f335032c;
    }

    @Override // qb2.fd
    public int getType() {
        return this.f335030a.getInteger(3);
    }

    @Override // qb2.fd
    public int h() {
        return this.f335030a.getInteger(17);
    }

    @Override // qb2.fd
    public String i() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f335030a.getCustom(8);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getNickname();
    }

    @Override // qb2.fd
    public String j() {
        return this.f335030a.getString(2);
    }

    @Override // qb2.fd
    public boolean k() {
        return this.f335030a.getInteger(12) == 1;
    }

    @Override // qb2.fd
    public long l() {
        return this.f335030a.getLong(5);
    }

    @Override // qb2.fd
    public boolean m() {
        return this.f335030a.getBoolean(15);
    }

    @Override // qb2.id
    public boolean n() {
        return this.f335035f;
    }

    @Override // qb2.fd
    public int o() {
        return this.f335030a.getInteger(13);
    }

    @Override // qb2.fd
    public th1 p() {
        return (th1) this.f335030a.getCustom(8);
    }

    @Override // qb2.id
    public int q() {
        return this.f335034e;
    }

    @Override // qb2.fd
    public String r() {
        return "";
    }

    public final boolean s() {
        return this.f335032c == 106;
    }

    @Override // qb2.fd
    public String t() {
        String string = this.f335030a.getString(6);
        return string == null ? "" : string;
    }

    @Override // qb2.id
    public void u(int i16) {
        this.f335034e = i16;
    }

    @Override // qb2.fd
    public String v() {
        return this.f335031b;
    }

    @Override // qb2.fd
    public String w() {
        return "";
    }

    @Override // qb2.fd
    public int x() {
        return this.f335030a.getInteger(16);
    }

    @Override // qb2.kd
    public boolean y() {
        return this.f335033d;
    }

    @Override // qb2.id
    public void z(boolean z16) {
        this.f335036g = z16;
    }
}
