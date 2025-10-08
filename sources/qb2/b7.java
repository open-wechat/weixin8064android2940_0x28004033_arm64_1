package qb2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.cc1;
import wq4.ib1;
import wq4.ki1;
import wq4.qb1;
import wq4.sd1;
import wq4.tc1;
import wq4.th1;
import wq4.vc1;
import wq4.wu3;
import wq4.xa1;
import wq4.yc1;

/* loaded from: classes3.dex */
public final class b7 implements fd, id, jd {

    /* renamed from: a */
    public final xa1 f334193a;

    /* renamed from: b */
    public boolean f334194b;

    /* renamed from: c */
    public int f334195c;

    /* renamed from: d */
    public boolean f334196d;

    /* renamed from: e */
    public boolean f334197e;

    /* renamed from: f */
    public wu3 f334198f;

    /* renamed from: g */
    public String f334199g;

    public b7(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f334193a = msg;
        this.f334198f = wu3.SUCCESS;
    }

    @Override // qb2.fd
    public th1 A() {
        return (th1) this.f334193a.getCustom(0);
    }

    @Override // qb2.fd
    public Object B() {
        com.tencent.mm.protobuf.f vc1Var;
        byte[] bArrG;
        int type = getType();
        xa1 xa1Var = this.f334193a;
        if (type == 20002) {
            sd1 sd1Var = new sd1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            sd1Var.parseFrom(byteString != null ? byteString.g() : null);
            return sd1Var;
        }
        if (type == 20034) {
            cc1 cc1Var = new cc1();
            com.tencent.mm.protobuf.g byteString2 = xa1Var.getByteString(4);
            cc1Var.parseFrom(byteString2 != null ? byteString2.g() : null);
            return cc1Var.getList(1);
        }
        if (type == 20041) {
            qb1 qb1Var = new qb1();
            com.tencent.mm.protobuf.g byteString3 = xa1Var.getByteString(4);
            qb1Var.parseFrom(byteString3 != null ? byteString3.g() : null);
            return qb1Var;
        }
        if (type == 20078) {
            vc1Var = new vc1();
            com.tencent.mm.protobuf.g byteString4 = xa1Var.getByteString(4);
            bArrG = byteString4 != null ? byteString4.g() : null;
            if (bArrG != null) {
                try {
                    vc1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
        } else {
            if (type == 20112) {
                ib1 ib1Var = new ib1();
                com.tencent.mm.protobuf.g byteString5 = xa1Var.getByteString(4);
                byte[] bArrG2 = byteString5 != null ? byteString5.g() : null;
                if (bArrG2 == null) {
                    return null;
                }
                try {
                    ib1Var.parseFrom(bArrG2);
                    return ib1Var;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                    return null;
                }
            }
            if (type == 20122) {
                vc1Var = new tc1();
                com.tencent.mm.protobuf.g byteString6 = xa1Var.getByteString(4);
                bArrG = byteString6 != null ? byteString6.g() : null;
                if (bArrG != null) {
                    try {
                        vc1Var.parseFrom(bArrG);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e18);
                    }
                }
            } else {
                if (type != 20125) {
                    return null;
                }
                vc1Var = new yc1();
                com.tencent.mm.protobuf.g byteString7 = xa1Var.getByteString(4);
                bArrG = byteString7 != null ? byteString7.g() : null;
                if (bArrG != null) {
                    try {
                        vc1Var.parseFrom(bArrG);
                    } catch (Exception e19) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e19);
                    }
                }
            }
        }
        return vc1Var;
    }

    @Override // qb2.fd
    public String C() {
        return this.f334193a.getString(11);
    }

    @Override // qb2.fd
    public String a() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334193a.getCustom(13);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getUsername();
    }

    @Override // qb2.kd
    public void b(boolean z16) {
        this.f334194b = z16;
    }

    @Override // qb2.id
    public void c(boolean z16) {
        this.f334196d = z16;
    }

    @Override // qb2.fd
    public String e() {
        String string = this.f334193a.getString(14);
        return string == null ? "" : string;
    }

    @Override // qb2.id
    public boolean f() {
        return this.f334197e;
    }

    @Override // qb2.jd
    public wu3 getStatus() {
        return this.f334198f;
    }

    @Override // qb2.fd
    public int getType() {
        return this.f334193a.getInteger(1);
    }

    @Override // qb2.fd
    public String i() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334193a.getCustom(13);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getNickname();
    }

    @Override // qb2.fd
    public String j() {
        byte[] bArrG;
        int type = getType();
        if (type == 20001) {
            return "";
        }
        xa1 xa1Var = this.f334193a;
        if (type == 20002) {
            sd1 sd1Var = new sd1();
            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
            sd1Var.parseFrom(byteString != null ? byteString.g() : null);
            return sd1Var.getString(0);
        }
        if (type == 20032 || type == 20034) {
            cc1 cc1Var = new cc1();
            com.tencent.mm.protobuf.g byteString2 = xa1Var.getByteString(4);
            cc1Var.parseFrom(byteString2 != null ? byteString2.g() : null);
            return cc1Var.getString(0);
        }
        if (type == 20036) {
            ki1 ki1Var = new ki1();
            com.tencent.mm.protobuf.g byteString3 = xa1Var.getByteString(4);
            ki1Var.parseFrom(byteString3 != null ? byteString3.g() : null);
            return ki1Var.getString(0);
        }
        if (type == 20078) {
            vc1 vc1Var = new vc1();
            com.tencent.mm.protobuf.g byteString4 = xa1Var.getByteString(4);
            bArrG = byteString4 != null ? byteString4.g() : null;
            if (bArrG != null) {
                try {
                    vc1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            return vc1Var.getString(1);
        }
        if (type == 20112) {
            ib1 ib1Var = new ib1();
            com.tencent.mm.protobuf.g byteString5 = xa1Var.getByteString(4);
            byte[] bArrG2 = byteString5 != null ? byteString5.g() : null;
            if (bArrG2 == null) {
                ib1Var = null;
            } else {
                try {
                    ib1Var.parseFrom(bArrG2);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                }
            }
            if (ib1Var != null) {
                return ib1Var.getString(1);
            }
            return null;
        }
        if (type == 20122) {
            tc1 tc1Var = new tc1();
            com.tencent.mm.protobuf.g byteString6 = xa1Var.getByteString(4);
            bArrG = byteString6 != null ? byteString6.g() : null;
            if (bArrG != null) {
                try {
                    tc1Var.parseFrom(bArrG);
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e18);
                }
            }
            return tc1Var.getString(1);
        }
        if (type != 20125) {
            return "";
        }
        yc1 yc1Var = new yc1();
        com.tencent.mm.protobuf.g byteString7 = xa1Var.getByteString(4);
        bArrG = byteString7 != null ? byteString7.g() : null;
        if (bArrG != null) {
            try {
                yc1Var.parseFrom(bArrG);
            } catch (Exception e19) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e19);
            }
        }
        return yc1Var.getString(1);
    }

    @Override // qb2.fd
    public boolean k() {
        return this.f334193a.getInteger(9) == 1;
    }

    @Override // qb2.fd
    public long l() {
        return this.f334193a.getLong(12);
    }

    @Override // qb2.fd
    public boolean m() {
        if (getType() != 20002) {
            return false;
        }
        sd1 sd1Var = new sd1();
        com.tencent.mm.protobuf.g byteString = this.f334193a.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            sd1Var = null;
        } else {
            try {
                sd1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (sd1Var != null) {
            return sd1Var.getBoolean(3);
        }
        return false;
    }

    @Override // qb2.id
    public boolean n() {
        return this.f334196d;
    }

    @Override // qb2.fd
    public int o() {
        return this.f334193a.getInteger(10);
    }

    @Override // qb2.fd
    public th1 p() {
        return (th1) this.f334193a.getCustom(13);
    }

    @Override // qb2.id
    public int q() {
        return this.f334195c;
    }

    @Override // qb2.fd
    public String r() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334193a.getCustom(0);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getUsername();
    }

    @Override // qb2.jd
    public void s(wu3 wu3Var) {
        kotlin.jvm.internal.o.g(wu3Var, "<set-?>");
        this.f334198f = wu3Var;
    }

    @Override // qb2.fd
    public String t() {
        String string = this.f334193a.getString(2);
        return string == null ? "" : string;
    }

    @Override // qb2.id
    public void u(int i16) {
        this.f334195c = i16;
    }

    @Override // qb2.fd
    public String w() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334193a.getCustom(0);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getNickname();
    }

    @Override // qb2.fd
    public int x() {
        if (getType() != 20002) {
            return 0;
        }
        sd1 sd1Var = new sd1();
        com.tencent.mm.protobuf.g byteString = this.f334193a.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            sd1Var = null;
        } else {
            try {
                sd1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (sd1Var != null) {
            return sd1Var.getInteger(4);
        }
        return 0;
    }

    @Override // qb2.kd
    public boolean y() {
        return this.f334194b;
    }

    @Override // qb2.id
    public void z(boolean z16) {
        this.f334197e = z16;
    }
}
