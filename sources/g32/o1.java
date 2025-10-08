package g32;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import nt0.kc;
import wq4.al2;
import wq4.cd2;
import wq4.e81;
import wq4.f81;
import wq4.hs6;
import wq4.kd;
import wq4.nh5;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class o1 extends qp2.j {

    /* renamed from: w */
    public static long f235604w;

    /* renamed from: t */
    public final jm2.v1 f235605t;

    /* renamed from: u */
    public final String f235606u;

    /* renamed from: v */
    public final e81 f235607v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(jm2.v1 action, al2 al2Var) {
        int i16;
        rq0 rq0Var;
        LinkedList<cd2> list;
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(action, "action");
        this.f235605t = action;
        this.f235606u = "Finder.CgiFinderLikeComment";
        long jC = kc.c();
        long j16 = f235604w;
        if (jC < j16) {
            f235604w = 1 + j16;
            jC = j16;
        }
        f235604w = jC;
        e81 e81Var = new e81();
        this.f235607v = e81Var;
        a20 a20Var = a20.f118939a;
        long j17 = action.f281210d;
        e81Var.set(1, Long.valueOf(j17));
        e81Var.set(8, action.f281211e);
        e81Var.set(2, Long.valueOf(action.f281212f.D0().getCommentId()));
        e81Var.set(4, Long.valueOf(jC));
        int i17 = action.f281214h;
        if (i17 == 1) {
            FinderItem finderItemH = cl2.k.f24702a.h(j17);
            e81Var.set(6, j42.i0.C(finderItemH != null ? finderItemH.getFeedObject() : null) ? finderItemH != null ? finderItemH.field_username : null : np2.c.f(al2Var));
        }
        i4 i4Var = i4.f235504a;
        e81Var.set(9, i4Var.b(3710, al2Var));
        e81Var.set(7, Integer.valueOf(i17));
        switch (action.f281213g.ordinal()) {
            case 0:
                i16 = 1;
                break;
            case 1:
                i16 = 2;
                break;
            case 2:
                i16 = 7;
                break;
            case 3:
                i16 = 9;
                break;
            case 4:
                i16 = 10;
                break;
            case 5:
                i16 = 11;
                break;
            case 6:
                i16 = 12;
                break;
            default:
                throw new oh5.j();
        }
        e81Var.set(3, Integer.valueOf(i16));
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        rq0 rq0Var2 = (rq0) e81Var.getCustom(9);
        e81Var.set(10, f3Var.Md(j17, rq0Var2 != null ? rq0Var2.getInteger(1) : 0));
        rq0 rq0Var3 = (rq0) e81Var.getCustom(9);
        rq0 rq0Var4 = (rq0) e81Var.getCustom(9);
        i4Var.h(rq0Var3, ph5.b0.c(new oh5.l(Integer.valueOf(rq0Var4 != null ? rq0Var4.getInteger(1) : 0), Long.valueOf(j17))), al2Var);
        String str = action.f281219m;
        String strR = str != null ? wk5.i0.r(str, ";", ",", false) : null;
        if (!(strR == null || strR.length() == 0) && (rq0Var = (rq0) e81Var.getCustom(9)) != null && (list = rq0Var.getList(7)) != null) {
            for (cd2 cd2Var : list) {
                i4 i4Var2 = i4.f235504a;
                String string = cd2Var.getString(5);
                if (string == null) {
                    string = "";
                }
                cd2Var.set(5, i4.l(i4Var2, string, strR, false, 4, null));
            }
        }
        jm2.v1 v1Var = this.f235605t;
        int i18 = v1Var.f281218l;
        if (i18 > 0 && v1Var.f281217k != null) {
            this.f235607v.set(20, Integer.valueOf(i18));
            this.f235607v.set(19, this.f235605t.f281217k);
        }
        if (this.f235607v.getInteger(3) == 1) {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            xc3.r rVar = xc3.r.INSTANCE;
            nh5Var.d(rVar.Ug("ce_feed_comment_like"));
            hs6Var.f401006e = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(rVar.l());
            hs6Var.f401007f = nh5Var2;
            rq0 rq0Var5 = (rq0) this.f235607v.getCustom(9);
            if (rq0Var5 != null) {
                rq0Var5.set(2, new com.tencent.mm.protobuf.g(hs6Var.toByteArray()));
            }
            yo3.l.INSTANCE.Zf(540999690, 4);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        e81 e81Var2 = this.f235607v;
        lVar.f66574a = e81Var2;
        f81 f81Var = new f81();
        f81Var.set(0, new kd());
        kd kdVar = (kd) f81Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = f81Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlike";
        lVar.f66577d = 3710;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j(this.f235606u, "CgiFinderLikeComment init " + e81Var2.getLong(1) + " and userName " + e81Var2.getString(6) + " comment:" + this.f235605t.f281212f, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        f81 resp = (f81) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235606u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        xp2.d dVar = xp2.d.f425846a;
        dVar.h(i16, i17, str);
        dVar.f(i16, i17, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d1g));
        if (this.f235605t.f281213g != jm2.w1.f281229i) {
            dVar.d(i16, i17, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d1i));
            return;
        }
        dVar.d(i16, i17, x8.K0(str) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nzi) : str);
        String string = x8.K0(str) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nzm) : str;
        if (i16 == 4 && i17 == -4301 && string != null) {
            dVar.m(string);
        }
        String string2 = x8.K0(str) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ng2) : str;
        if (i16 == 4 && i17 == -4011 && string2 != null) {
            dVar.m(string2);
        }
        if (x8.K0(str)) {
            str = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nzl);
        }
        if (i16 == 4 && i17 == -4012 && str != null) {
            dVar.m(str);
        }
    }
}
