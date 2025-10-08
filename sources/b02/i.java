package b02;

import bv4.n0;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import es2.v;
import es2.y;
import es2.z;
import fs2.t;
import ht4.i0;
import ht4.o0;
import ht4.q0;
import java.util.LinkedList;
import vz1.g4;
import wq4.al0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes9.dex */
public class i extends es2.b {

    /* renamed from: e, reason: collision with root package name */
    public y f10557e;

    /* renamed from: f, reason: collision with root package name */
    public y f10558f;

    /* renamed from: g, reason: collision with root package name */
    public v f10559g;

    /* renamed from: h, reason: collision with root package name */
    public a f10560h;

    /* renamed from: i, reason: collision with root package name */
    public i0 f10561i;

    /* renamed from: m, reason: collision with root package name */
    public final o0 f10562m = new b(this);

    public static boolean j(e eVar) {
        tl0 tl0Var;
        LinkedList linkedList;
        al0 al0Var;
        return (eVar == null || (tl0Var = eVar.f10550e) == null || eVar.f10547b != 4 || (linkedList = tl0Var.f410838f) == null || linkedList.isEmpty() || (al0Var = ((zk0) tl0Var.f410838f.get(0)).A1) == null || al0Var.f394877x == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x02bf  */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int k(b02.i r28, b02.e r29) {
        /*
            Method dump skipped, instructions count: 861
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b02.i.k(b02.i, b02.e):int");
    }

    @Override // es2.w
    public fs2.c b(t tVar) {
        fs2.c hVar = tVar.f233110b == 1 ? new h(this, tVar) : new g(this, tVar);
        ((com.tencent.mm.plugin.fts.t) this.f10558f).b(-65536, hVar);
        return hVar;
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchFavoriteLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((d0) ((z) n0.c(z.class))).Ra()) {
            m2.j("MicroMsg.FTS.FTS5SearchFavoriteLogic", "Create Fail!", null);
            return false;
        }
        m2.j("MicroMsg.FTS.FTS5SearchFavoriteLogic", "Create Success!", null);
        this.f10557e = ((d0) ((z) n0.c(z.class))).f129183d;
        this.f10558f = ((d0) ((z) n0.c(z.class))).f129184e;
        this.f10560h = (a) ((d0) ((z) n0.c(z.class))).Ka(256);
        this.f10559g = ((d0) ((z) n0.c(z.class))).Ma();
        this.f10561i = ((o) ((g4) n0.c(g4.class))).Ta().Y0();
        ((com.tencent.mm.plugin.fts.t) this.f10557e).b(131122, new c(this, null));
        ((q0) ((o) ((g4) n0.c(g4.class))).Ta()).add(this.f10562m);
        return true;
    }

    @Override // es2.b
    public boolean i() {
        ((q0) ((o) ((g4) n0.c(g4.class))).Ta()).remove(this.f10562m);
        this.f10560h = null;
        this.f10557e = null;
        this.f10558f = null;
        return true;
    }

    public final int l(String[] strArr, int[] iArr, long j16, int i16, long j17, String str) {
        String str2;
        int i17;
        String str3 = strArr[0];
        String str4 = strArr[1];
        String str5 = strArr[2];
        if (str3 == null || str3.length() <= 0) {
            return 0;
        }
        if (str3.equalsIgnoreCase(str4)) {
            str5 = null;
            str2 = null;
        } else {
            str2 = str4;
        }
        String str6 = (str2 == null || !str2.equalsIgnoreCase(str5)) ? str5 : null;
        this.f10560h.J(196608, iArr[0], j16, str, j17, str3, i16);
        if (str2 == null || str2.length() <= 0) {
            i17 = 1;
        } else {
            this.f10560h.J(196608, iArr[1], j16, str, j17, str2, i16);
            i17 = 2;
        }
        if (str6 == null || str6.length() <= 0) {
            return i17;
        }
        this.f10560h.J(196608, iArr[2], j16, str, j17, str6, i16);
        return i17 + 1;
    }
}
