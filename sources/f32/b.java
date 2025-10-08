package f32;

import ah0.v;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import g32.i4;
import j42.i0;
import nt0.kc;
import oh5.l;
import ph5.b0;
import qp2.u;
import to2.i2;
import wq4.al2;
import wq4.ih2;
import wq4.jh2;
import wq4.rq0;
import xp2.d;

/* loaded from: classes2.dex */
public final class b extends u {

    /* renamed from: p, reason: collision with root package name */
    public static long f225762p;

    /* renamed from: g, reason: collision with root package name */
    public final o f225763g;

    /* renamed from: h, reason: collision with root package name */
    public u0 f225764h;

    /* renamed from: i, reason: collision with root package name */
    public final long f225765i;

    /* renamed from: m, reason: collision with root package name */
    public final long f225766m;

    /* renamed from: n, reason: collision with root package name */
    public final String f225767n;

    /* renamed from: o, reason: collision with root package name */
    public final int f225768o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderItem finderItem, long j16, int i16, String content, al2 al2Var, boolean z16, long j17, long j18) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        kotlin.jvm.internal.o.g(content, "content");
        long jC = kc.c();
        this.f225765i = jC;
        long id6 = finderItem.getId();
        this.f225766m = id6;
        this.f225767n = content;
        this.f225768o = i16;
        long j19 = f225762p;
        if (jC < j19) {
            f225762p = 1 + j19;
            this.f225765i = j19;
        }
        f225762p = this.f225765i;
        ih2 ih2Var = new ih2();
        i4 i4Var = i4.f235504a;
        ih2Var.set(1, i4Var.b(7143, al2Var));
        i4Var.h((rq0) ih2Var.getCustom(1), b0.c(new l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(id6))), al2Var);
        ih2Var.set(8, String.valueOf(this.f225765i));
        ih2Var.set(2, Long.valueOf(id6));
        ih2Var.set(9, finderItem.getObjectNonceId());
        ih2Var.set(5, content);
        ih2Var.set(3, Long.valueOf(j16));
        ih2Var.set(6, Long.valueOf(i16));
        if (i16 == 2) {
            ih2Var.set(10, Long.valueOf(j17));
        }
        boolean zC = i0.C(finderItem.getFeedObject());
        ih2Var.set(7, Integer.valueOf((zC || z16 || a20.f118939a.W0() == 1) ? 2 : 1));
        if (ih2Var.getInteger(7) == 2) {
            ih2Var.set(12, zC ? finderItem.getFeedObject().getUsername() : np2.c.f(al2Var));
        }
        ih2Var.set(11, Integer.valueOf(((i2) d05.u.f207372a.e(w6.class).a(i2.class)).B3(id6) + 1));
        ih2Var.set(13, Long.valueOf(j18));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpostbulletcomment";
        lVar.f66577d = 7143;
        lVar.f66574a = ih2Var;
        lVar.f66575b = new jh2();
        this.f225763g = lVar.a();
        m2.j("FinderBulletPostCgi", "NetSceneFinderBulletPost videoObjectId=" + v.t(id6) + ", videoTimeStamp=" + j16 + ", content=" + content + ", feed_play_times=" + ih2Var.getInteger(11) + " finder_username=" + ih2Var.getString(12) + ' ', null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f225764h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        d dVar = d.f425846a;
        dVar.d(i17, i18, x8.K0(str) ? a3.f181960a.getString(R.string.nzm) : str);
        dVar.f(i17, i18, x8.K0(str) ? a3.f181960a.getString(R.string.cpd) : str);
        String string = x8.K0(str) ? a3.f181960a.getString(R.string.nzm) : str;
        if (i17 == 4 && i18 == -4301 && string != null) {
            dVar.m(string);
        }
        String string2 = x8.K0(str) ? a3.f181960a.getString(R.string.f47293ng2) : str;
        if (i17 == 4 && i18 == -4011 && string2 != null) {
            dVar.m(string2);
        }
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.nzl);
        }
        if (i17 == 4 && i18 == -4012 && str != null) {
            dVar.m(str);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f225764h = u0Var;
        return dispatch(sVar, this.f225763g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 7143;
    }
}
