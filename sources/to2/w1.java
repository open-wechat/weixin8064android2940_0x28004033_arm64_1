package to2;

import java.util.List;
import sf2.j5;

/* loaded from: classes2.dex */
public final class w1 extends d05.o0 {

    /* renamed from: e */
    public final v1 f366399e = new v1(1);

    /* renamed from: f */
    public final v1 f366400f = new v1(3);

    /* renamed from: g */
    public final v1 f366401g = new v1(4);

    /* renamed from: h */
    public final v1 f366402h = new v1(10000);

    /* renamed from: i */
    public final v1 f366403i = new v1(9);

    /* renamed from: m */
    public final v1 f366404m = new v1(104);

    public final void A3(int i16, List list) {
        if (list == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("[collectReadFeeds] commentScene=");
        sb6.append(i16);
        sb6.append(" readList=");
        sb6.append(list.size());
        sb6.append(" first=");
        j5 j5Var = (j5) ph5.n0.X(list);
        sb6.append(ah0.v.t(j5Var != null ? j5Var.getItemId() : 0L));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TabStreamUnreadVM", sb6.toString(), null);
        if (i16 != 1) {
            if (i16 == 25) {
                this.f366402h.b(list);
                return;
            }
            if (i16 != 120) {
                if (i16 != 171 && i16 != 155 && i16 != 156) {
                    switch (i16) {
                        case 18:
                            v1 v1Var = this.f366399e;
                            v1Var.b(list);
                            v1Var.a();
                            break;
                        case 19:
                        case 20:
                            v1 v1Var2 = this.f366401g;
                            v1Var2.b(list);
                            v1Var2.a();
                            break;
                    }
                    return;
                }
                v1 v1Var3 = this.f366400f;
                v1Var3.b(list);
                v1Var3.a();
                return;
            }
        }
        this.f366404m.b(list);
    }

    public final boolean B3(long j16) {
        return this.f366400f.c(j16) || this.f366399e.c(j16) || this.f366401g.c(j16);
    }

    public final boolean C3(int i16, long j16) {
        if (i16 == 1) {
            return this.f366399e.c(j16);
        }
        if (i16 == 9) {
            return this.f366403i.c(j16);
        }
        if (i16 == 104) {
            return this.f366404m.c(j16);
        }
        if (i16 == 10000) {
            return this.f366402h.c(j16);
        }
        if (i16 == 3) {
            return this.f366400f.c(j16);
        }
        if (i16 != 4) {
            return true;
        }
        return this.f366401g.c(j16);
    }
}
