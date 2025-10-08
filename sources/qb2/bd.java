package qb2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.ab1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class bd implements fd {

    /* renamed from: a, reason: collision with root package name */
    public final xa1 f334205a;

    public bd(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f334205a = msg;
    }

    @Override // qb2.fd
    public th1 A() {
        return (th1) this.f334205a.getCustom(0);
    }

    @Override // qb2.fd
    public Object B() {
        return null;
    }

    @Override // qb2.fd
    public String C() {
        return this.f334205a.getString(11);
    }

    @Override // qb2.fd
    public String a() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334205a.getCustom(13);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getUsername();
    }

    @Override // qb2.fd
    public String e() {
        String string = this.f334205a.getString(14);
        return string == null ? "" : string;
    }

    @Override // qb2.fd
    public int getType() {
        return this.f334205a.getInteger(1);
    }

    @Override // qb2.fd
    public String i() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334205a.getCustom(13);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getNickname();
    }

    @Override // qb2.fd
    public String j() {
        com.tencent.mm.protobuf.g byteString = this.f334205a.getByteString(4);
        if (byteString == null) {
            return "";
        }
        ab1 ab1Var = new ab1();
        try {
            ab1Var.parseFrom(byteString.g());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
        }
        String string = ab1Var.getString(0);
        return string == null ? "" : string;
    }

    @Override // qb2.fd
    public boolean k() {
        return this.f334205a.getInteger(9) == 1;
    }

    @Override // qb2.fd
    public long l() {
        return this.f334205a.getLong(12);
    }

    @Override // qb2.fd
    public boolean m() {
        return false;
    }

    @Override // qb2.fd
    public int o() {
        return this.f334205a.getInteger(10);
    }

    @Override // qb2.fd
    public th1 p() {
        return (th1) this.f334205a.getCustom(13);
    }

    @Override // qb2.fd
    public String r() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334205a.getCustom(0);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getUsername();
    }

    @Override // qb2.fd
    public String t() {
        String string = this.f334205a.getString(2);
        return string == null ? "" : string;
    }

    @Override // qb2.fd
    public String w() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f334205a.getCustom(13);
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) {
            return null;
        }
        return finderContact.getNickname();
    }

    @Override // qb2.fd
    public int x() {
        return 0;
    }
}
