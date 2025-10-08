package f32;

import ah0.v;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import d05.u;
import dz0.w6;
import g32.i4;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.l;
import ph5.b0;
import to2.i2;
import wq4.al2;
import wq4.ih2;
import wq4.jh2;
import wq4.rq0;
import zo.d;

/* loaded from: classes2.dex */
public final class a extends d {

    /* renamed from: p, reason: collision with root package name */
    public static long f225760p;

    /* renamed from: o, reason: collision with root package name */
    public final long f225761o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(al2 al2Var, long j16, String objectNonceId, String content, long j17, int i16, int i17, long j18, long j19, int i18, i iVar) {
        super(al2Var);
        int i19 = (i18 & 32) != 0 ? 0 : i16;
        long j26 = (i18 & 128) != 0 ? 0L : j18;
        long j27 = (i18 & 256) == 0 ? j19 : 0L;
        o.g(objectNonceId, "objectNonceId");
        o.g(content, "content");
        long jC = kc.c();
        this.f225761o = jC;
        long j28 = f225760p;
        if (jC < j28) {
            f225760p = 1 + j28;
            this.f225761o = j28;
        }
        f225760p = this.f225761o;
        ih2 ih2Var = new ih2();
        i4 i4Var = i4.f235504a;
        ih2Var.set(1, i4Var.b(7143, al2Var));
        i4Var.h((rq0) ih2Var.getCustom(1), b0.c(new l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(j16))), al2Var);
        ih2Var.set(8, String.valueOf(this.f225761o));
        ih2Var.set(2, Long.valueOf(j16));
        ih2Var.set(9, objectNonceId);
        ih2Var.set(5, content);
        ih2Var.set(3, Long.valueOf(j17));
        ih2Var.set(6, Long.valueOf(i19));
        if (i19 == 2) {
            ih2Var.set(10, Long.valueOf(j27));
        }
        ih2Var.set(7, Integer.valueOf(i17));
        if (i17 == 2) {
            ih2Var.set(12, np2.c.f(al2Var));
        }
        ih2Var.set(11, Integer.valueOf(((i2) u.f207372a.e(w6.class).a(i2.class)).B3(j16) + 1));
        ih2Var.set(13, Long.valueOf(j26));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpostbulletcomment";
        lVar.f66577d = 7143;
        lVar.f66574a = ih2Var;
        lVar.f66575b = new jh2();
        k(lVar.a());
        m2.j("FinderBulletPostCgi", "NetSceneFinderBulletPost videoObjectId=" + v.t(j16) + ", videoTimeStamp=" + j17 + ", content=" + content + ", feed_play_times=" + ih2Var.getInteger(11) + " finder_username=" + ih2Var.getString(12) + ' ', null);
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, f fVar, n1 n1Var) {
        jh2 resp = (jh2) fVar;
        o.g(resp, "resp");
        xp2.d dVar = xp2.d.f425846a;
        dVar.d(i16, i17, x8.K0(str) ? a3.f181960a.getString(R.string.nzm) : str);
        dVar.f(i16, i17, x8.K0(str) ? a3.f181960a.getString(R.string.cpd) : str);
        String string = x8.K0(str) ? a3.f181960a.getString(R.string.nzm) : str;
        if (i16 == 4 && i17 == -4301 && string != null) {
            dVar.m(string);
        }
        String string2 = x8.K0(str) ? a3.f181960a.getString(R.string.f47293ng2) : str;
        if (i16 == 4 && i17 == -4011 && string2 != null) {
            dVar.m(string2);
        }
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.nzl);
        }
        if (i16 == 4 && i17 == -4012 && str != null) {
            dVar.m(str);
        }
    }
}
