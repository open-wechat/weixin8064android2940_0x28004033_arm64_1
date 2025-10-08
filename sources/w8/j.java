package w8;

import android.os.Handler;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import t8.b0;
import t8.c0;
import t8.n0;
import t8.q0;

/* loaded from: classes15.dex */
public final class j implements c0, n, x8.j {

    /* renamed from: d */
    public final x8.n f389660d;

    /* renamed from: e */
    public final g f389661e;

    /* renamed from: f */
    public final int f389662f;

    /* renamed from: g */
    public final t8.h f389663g;

    /* renamed from: h */
    public final h9.b f389664h;

    /* renamed from: o */
    public b0 f389668o;

    /* renamed from: p */
    public int f389669p;

    /* renamed from: q */
    public q0 f389670q;

    /* renamed from: t */
    public t8.m f389673t;

    /* renamed from: i */
    public final IdentityHashMap f389665i = new IdentityHashMap();

    /* renamed from: m */
    public final p f389666m = new p();

    /* renamed from: n */
    public final Handler f389667n = new Handler();

    /* renamed from: r */
    public o[] f389671r = new o[0];

    /* renamed from: s */
    public o[] f389672s = new o[0];

    public j(x8.n nVar, g gVar, int i16, t8.h hVar, h9.b bVar) {
        this.f389660d = nVar;
        this.f389661e = gVar;
        this.f389662f = i16;
        this.f389663g = hVar;
        this.f389664h = bVar;
    }

    public static boolean g(x8.a aVar, String str) {
        String str2 = aVar.f421361b.f25706f;
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split("(\\s*,\\s*)|(\\s*$)")) {
            if (str3.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public final o a(int i16, x8.a[] aVarArr, Format format, List list, long j16) {
        return new o(i16, this, new f(this.f389660d, aVarArr, this.f389661e, this.f389666m, list), this.f389664h, j16, format, this.f389662f, this.f389663g);
    }

    @Override // t8.c0
    public long c(long j16) {
        o[] oVarArr = this.f389672s;
        if (oVarArr.length > 0) {
            boolean zX = oVarArr[0].x(j16, false);
            int i16 = 1;
            while (true) {
                o[] oVarArr2 = this.f389672s;
                if (i16 >= oVarArr2.length) {
                    break;
                }
                oVarArr2[i16].x(j16, zX);
                i16++;
            }
            if (zX) {
                this.f389666m.f389704a.clear();
            }
        }
        return j16;
    }

    @Override // t8.m0
    public void d(n0 n0Var) {
        if (this.f389670q == null) {
            return;
        }
        this.f389668o.d(this);
    }

    @Override // t8.c0
    public long e() {
        return -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x01d1  */
    @Override // t8.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f(g9.m[] r29, boolean[] r30, t8.l0[] r31, boolean[] r32, long r33) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.j.f(g9.m[], boolean[], t8.l0[], boolean[], long):long");
    }

    @Override // t8.n0
    public boolean h(long j16) {
        return this.f389673t.h(j16);
    }

    @Override // t8.c0
    public q0 j() {
        return this.f389670q;
    }

    @Override // t8.n0
    public long l() {
        return this.f389673t.l();
    }

    @Override // t8.n0
    public long m() {
        return this.f389673t.m();
    }

    @Override // t8.c0
    public void p() throws IOException {
        for (o oVar : this.f389671r) {
            oVar.f389690m.b();
            f fVar = oVar.f389686f;
            IOException iOException = fVar.f389635j;
            if (iOException != null) {
                throw iOException;
            }
            x8.a aVar = fVar.f389636k;
            if (aVar != null) {
                x8.i iVar = (x8.i) fVar.f389630e.f421431g.get(aVar);
                iVar.f421418e.b();
                IOException iOException2 = iVar.f421426p;
                if (iOException2 != null) {
                    throw iOException2;
                }
            }
        }
    }

    @Override // t8.c0
    public void q(long j16) {
        for (o oVar : this.f389672s) {
            int length = oVar.f389696s.length;
            for (int i16 = 0; i16 < length; i16++) {
                oVar.f389696s[i16].g(j16, false, oVar.C[i16]);
            }
        }
    }

    @Override // t8.c0
    public void r(b0 b0Var, long j16) {
        this.f389668o = b0Var;
        x8.n nVar = this.f389660d;
        ((ArrayList) nVar.f421434m).add(this);
        x8.b bVar = nVar.f421437p;
        ArrayList arrayList = new ArrayList(bVar.f421362c);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            x8.a aVar = (x8.a) arrayList.get(i16);
            if (aVar.f421361b.f25714q > 0 || g(aVar, "avc")) {
                arrayList2.add(aVar);
            } else if (g(aVar, "mp4a")) {
                arrayList3.add(aVar);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        } else if (arrayList3.size() < arrayList.size()) {
            arrayList.removeAll(arrayList3);
        }
        List list = bVar.f421363d;
        int size = list.size() + 1;
        List list2 = bVar.f421364e;
        int size2 = size + list2.size();
        this.f389671r = new o[size2];
        this.f389669p = size2;
        j9.a.a(!arrayList.isEmpty());
        x8.a[] aVarArr = new x8.a[arrayList.size()];
        arrayList.toArray(aVarArr);
        o oVarA = a(0, aVarArr, bVar.f421365f, bVar.f421366g, j16);
        this.f389671r[0] = oVarA;
        oVarA.f389686f.f389633h = true;
        if (!oVarA.f389699v) {
            oVarA.h(oVarA.E);
        }
        int i17 = 0;
        int i18 = 1;
        while (i17 < list.size()) {
            o oVarA2 = a(1, new x8.a[]{(x8.a) list.get(i17)}, null, Collections.emptyList(), j16);
            int i19 = i18 + 1;
            this.f389671r[i18] = oVarA2;
            if (!oVarA2.f389699v) {
                oVarA2.h(oVarA2.E);
            }
            i17++;
            i18 = i19;
        }
        int i26 = 0;
        while (i26 < list2.size()) {
            x8.a aVar2 = (x8.a) list2.get(i26);
            o oVarA3 = a(3, new x8.a[]{aVar2}, null, Collections.emptyList(), j16);
            oVarA3.k(0, -1).a(aVar2.f421361b);
            oVarA3.f389698u = true;
            oVarA3.v();
            this.f389671r[i18] = oVarA3;
            i26++;
            i18++;
        }
        this.f389672s = this.f389671r;
    }
}
