package qi2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import sf2.j5;
import wq4.ag2;
import wq4.ew0;
import wq4.nu0;

/* loaded from: classes2.dex */
public final class m implements j5 {

    /* renamed from: d */
    public final ag2 f337394d;

    public m(ag2 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f337394d = info;
    }

    public final int a() {
        ew0 ew0Var;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null) {
                return nu0Var.getInteger(5);
            }
            return 0;
        }
        if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null) {
            return 0;
        }
        return ew0Var.getInteger(5);
    }

    public final FinderContact b() {
        ew0 ew0Var;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null) {
                return (FinderContact) nu0Var.getCustom(11);
            }
            return null;
        }
        if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null) {
            return null;
        }
        return (FinderContact) ew0Var.getCustom(11);
    }

    public final String c() {
        ew0 ew0Var;
        String string;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var == null || (string = nu0Var.getString(3)) == null) {
                return "";
            }
        } else if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null || (string = ew0Var.getString(3)) == null) {
            return "";
        }
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    public final String e() {
        ew0 ew0Var;
        String string;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var == null || (string = nu0Var.getString(2)) == null) {
                return "";
            }
        } else if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null || (string = ew0Var.getString(2)) == null) {
            return "";
        }
        return string;
    }

    public final int f() {
        ew0 ew0Var;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null) {
                return nu0Var.getInteger(4);
            }
            return 0;
        }
        if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null) {
            return 0;
        }
        return ew0Var.getInteger(4);
    }

    public final boolean g() {
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            dl2.d0 d0Var = dl2.d0.f214826a;
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (d0Var.b(nu0Var != null ? nu0Var.getLong(0) : 0L) != null) {
                return true;
            }
        } else if (q()) {
            dl2.d0 d0Var2 = dl2.d0.f214826a;
            ew0 ew0Var = (ew0) ag2Var.getCustom(1);
            if (d0Var2.b(ew0Var != null ? ew0Var.getLong(0) : 0L) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return m.class.hashCode();
    }

    public final int i() {
        ew0 ew0Var;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null) {
                return nu0Var.getInteger(10);
            }
            return 0;
        }
        if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null) {
            return 0;
        }
        return ew0Var.getInteger(10);
    }

    public final long j() {
        ew0 ew0Var;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null) {
                return nu0Var.getLong(8);
            }
            return 0L;
        }
        if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null) {
            return 0L;
        }
        return ew0Var.getLong(8);
    }

    public final String k() {
        ew0 ew0Var;
        String string;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var == null || (string = nu0Var.getString(1)) == null) {
                return "";
            }
        } else if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null || (string = ew0Var.getString(1)) == null) {
            return "";
        }
        return string;
    }

    public final long m() {
        ew0 ew0Var;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null) {
                return nu0Var.getLong(0);
            }
            return 0L;
        }
        if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null) {
            return 0L;
        }
        return ew0Var.getLong(0);
    }

    public final int n() {
        ag2 ag2Var = this.f337394d;
        if (ag2Var.getInteger(2) != 0) {
            return ag2Var.getInteger(2);
        }
        if (p()) {
            return 1;
        }
        return q() ? 2 : 0;
    }

    public final String o() {
        ew0 ew0Var;
        FinderContact finderContact;
        String username;
        FinderContact finderContact2;
        boolean zP = p();
        ag2 ag2Var = this.f337394d;
        if (zP) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var == null || (finderContact2 = (FinderContact) nu0Var.getCustom(11)) == null || (username = finderContact2.getUsername()) == null) {
                return "";
            }
        } else if (!q() || (ew0Var = (ew0) ag2Var.getCustom(1)) == null || (finderContact = (FinderContact) ew0Var.getCustom(11)) == null || (username = finderContact.getUsername()) == null) {
            return "";
        }
        return username;
    }

    public final boolean p() {
        nu0 nu0Var = (nu0) this.f337394d.getCustom(0);
        return (nu0Var != null ? nu0Var.getLong(0) : 0L) != 0;
    }

    public final boolean q() {
        ew0 ew0Var = (ew0) this.f337394d.getCustom(1);
        return (ew0Var != null ? ew0Var.getLong(0) : 0L) != 0;
    }
}
