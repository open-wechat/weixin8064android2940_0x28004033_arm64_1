package jq3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.io.IOException;
import wq4.br5;
import wq4.n64;
import yy0.j1;

/* loaded from: classes9.dex */
public abstract class v {
    public static iv0.r a(n64 n64Var) {
        if (n64Var == null) {
            return null;
        }
        try {
            iv0.r rVar = new iv0.r();
            rVar.f272620t = "wx5aa333606550dfd5";
            rVar.f272607d = 4;
            rVar.f272608e = String.valueOf(n64Var.f405419e);
            rVar.f272609f = n64Var.f405435x;
            rVar.f272612i = n64Var.f405423i;
            rVar.f272617q = n64Var.f405433v;
            rVar.f272610g = n64Var.f405421g;
            rVar.f272611h = n64Var.f405422h;
            rVar.f272616p = n64Var.f405432u;
            String str = n64Var.f405428q;
            rVar.f272614n = str;
            rVar.f272615o = str;
            rVar.P = n64Var.f405420f;
            String str2 = n64Var.f405425n;
            if (str2 == null) {
                str2 = "";
            }
            rVar.f272613m = str2;
            String str3 = n64Var.f405426o;
            if (str3 == null) {
                str3 = "";
            }
            rVar.f272624x = str3;
            rVar.T = true;
            return rVar;
        } catch (Exception e16) {
            m2.n("MicroMsg.ShakeMusicLogic", e16, "", new Object[0]);
            m2.s("MicroMsg.ShakeMusicLogic", "get music wrapper bytes fail", null);
            return null;
        }
    }

    public static iv0.r b(byte[] bArr, long j16) {
        if (bArr != null && bArr.length > 0) {
            try {
                br5 br5Var = (br5) new br5().parseFrom(bArr);
                iv0.r rVar = new iv0.r();
                rVar.f272607d = 4;
                rVar.f272608e = String.valueOf(br5Var.f395877e);
                rVar.f272609f = br5Var.f395878f;
                rVar.f272612i = j1.f(br5Var.f395881i);
                String strF = j1.f(br5Var.f395882m);
                rVar.f272613m = strF;
                rVar.f272618r = kq3.d.b(strF);
                rVar.f272617q = j1.f(br5Var.f395886q);
                rVar.f272610g = j1.f(br5Var.f395879g);
                rVar.f272611h = j1.f(br5Var.f395880h);
                rVar.f272616p = j1.f(br5Var.f395885p);
                rVar.f272614n = j1.f(br5Var.f395883n);
                rVar.f272615o = j1.f(br5Var.f395884o);
                return rVar;
            } catch (Exception e16) {
                m2.n("MicroMsg.ShakeMusicLogic", e16, "", new Object[0]);
                m2.s("MicroMsg.ShakeMusicLogic", "get music wrapper bytes fail", null);
            }
        }
        return null;
    }

    public static String c() {
        if (!rg0.j1.a()) {
            m2.s("MicroMsg.ShakeMusicLogic", "getSaveDirPath: acc stg has not set uin", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("shakemusic/");
        r6 r6Var = new r6(sb6.toString());
        if (!r6Var.m() || !r6Var.w()) {
            m2.s("MicroMsg.ShakeMusicLogic", "storage dir[%s] not perpare, try to create it", r6Var.o());
            r6Var.H();
        }
        r6 r6Var2 = new r6(r6Var, ".nomedia");
        if (!r6Var2.m()) {
            m2.s("MicroMsg.ShakeMusicLogic", "no media file[%s] not exists, try to create it", r6Var.o());
            try {
                r6Var2.k();
            } catch (IOException e16) {
                m2.n("MicroMsg.ShakeMusicLogic", e16, "", new Object[0]);
            }
        }
        if (!r6Var.m()) {
            m2.s("MicroMsg.ShakeMusicLogic", "create storage dir fail", null);
            return null;
        }
        return r6Var.o() + "/";
    }
}
