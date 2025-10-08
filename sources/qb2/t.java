package qb2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.ku1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class t implements fd {

    /* renamed from: a */
    public final ku1 f334924a;

    /* renamed from: b */
    public int f334925b;

    /* renamed from: c */
    public String f334926c;

    public t(ku1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f334924a = msg;
        this.f334925b = 1;
    }

    @Override // qb2.fd
    public th1 A() {
        return (th1) this.f334924a.getCustom(11);
    }

    @Override // qb2.fd
    public Object B() {
        return null;
    }

    @Override // qb2.fd
    public String C() {
        return this.f334924a.getString(14);
    }

    @Override // qb2.fd
    public String a() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334924a.getCustom(8);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getUsername();
    }

    @Override // qb2.fd
    public String e() {
        String string = this.f334924a.getString(9);
        return string == null ? "" : string;
    }

    @Override // qb2.fd
    public int getType() {
        return this.f334924a.getInteger(3);
    }

    @Override // qb2.fd
    public int h() {
        return this.f334924a.getInteger(17);
    }

    @Override // qb2.fd
    public String i() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334924a.getCustom(8);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getNickname();
    }

    @Override // qb2.fd
    public String j() {
        return this.f334924a.getString(2);
    }

    @Override // qb2.fd
    public boolean k() {
        return this.f334924a.getInteger(12) == 1;
    }

    @Override // qb2.fd
    public long l() {
        return this.f334924a.getLong(5);
    }

    @Override // qb2.fd
    public boolean m() {
        return this.f334924a.getBoolean(15);
    }

    @Override // qb2.fd
    public int o() {
        return this.f334924a.getInteger(13);
    }

    @Override // qb2.fd
    public th1 p() {
        return (th1) this.f334924a.getCustom(8);
    }

    @Override // qb2.fd
    public String r() {
        return "";
    }

    @Override // qb2.fd
    public String t() {
        String string = this.f334924a.getString(6);
        return string == null ? "" : string;
    }

    @Override // qb2.fd
    public String w() {
        return "";
    }

    @Override // qb2.fd
    public int x() {
        return this.f334924a.getInteger(16);
    }
}
