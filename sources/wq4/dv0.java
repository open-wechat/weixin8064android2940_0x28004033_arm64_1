package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class dv0 extends df5 {
    public com.tencent.mm.protobuf.g B;
    public o17 C;
    public o86 D;
    public com.tencent.mm.protobuf.g F;
    public int G;
    public iz3 H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f397652J;
    public lh1 K;
    public i35 L;
    public int M;
    public int N;
    public int P;
    public long Q;
    public hu1 R;
    public int S;
    public int T;
    public l35 U;
    public int V;
    public com.tencent.mm.protobuf.g W;

    /* renamed from: d, reason: collision with root package name */
    public rq0 f397653d;

    /* renamed from: e, reason: collision with root package name */
    public String f397654e;

    /* renamed from: f, reason: collision with root package name */
    public FinderObjectDesc f397655f;

    /* renamed from: g, reason: collision with root package name */
    public String f397656g;

    /* renamed from: h, reason: collision with root package name */
    public String f397657h;

    /* renamed from: i, reason: collision with root package name */
    public int f397658i;

    /* renamed from: m, reason: collision with root package name */
    public int f397659m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397660n;

    /* renamed from: p, reason: collision with root package name */
    public k52 f397662p;

    /* renamed from: q, reason: collision with root package name */
    public int f397663q;

    /* renamed from: v, reason: collision with root package name */
    public String f397668v;

    /* renamed from: w, reason: collision with root package name */
    public int f397669w;

    /* renamed from: x, reason: collision with root package name */
    public int f397670x;

    /* renamed from: y, reason: collision with root package name */
    public og1 f397671y;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f397661o = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f397664r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public LinkedList f397665s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public LinkedList f397666t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public LinkedList f397667u = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public LinkedList f397672z = new LinkedList();
    public LinkedList A = new LinkedList();
    public LinkedList E = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dv0)) {
            return false;
        }
        dv0 dv0Var = (dv0) fVar;
        return oy0.f.a(this.BaseRequest, dv0Var.BaseRequest) && oy0.f.a(this.f397653d, dv0Var.f397653d) && oy0.f.a(this.f397654e, dv0Var.f397654e) && oy0.f.a(this.f397655f, dv0Var.f397655f) && oy0.f.a(this.f397656g, dv0Var.f397656g) && oy0.f.a(this.f397657h, dv0Var.f397657h) && oy0.f.a(Integer.valueOf(this.f397658i), Integer.valueOf(dv0Var.f397658i)) && oy0.f.a(Integer.valueOf(this.f397659m), Integer.valueOf(dv0Var.f397659m)) && oy0.f.a(this.f397660n, dv0Var.f397660n) && oy0.f.a(this.f397661o, dv0Var.f397661o) && oy0.f.a(this.f397662p, dv0Var.f397662p) && oy0.f.a(Integer.valueOf(this.f397663q), Integer.valueOf(dv0Var.f397663q)) && oy0.f.a(this.f397664r, dv0Var.f397664r) && oy0.f.a(this.f397665s, dv0Var.f397665s) && oy0.f.a(this.f397666t, dv0Var.f397666t) && oy0.f.a(this.f397667u, dv0Var.f397667u) && oy0.f.a(this.f397668v, dv0Var.f397668v) && oy0.f.a(Integer.valueOf(this.f397669w), Integer.valueOf(dv0Var.f397669w)) && oy0.f.a(Integer.valueOf(this.f397670x), Integer.valueOf(dv0Var.f397670x)) && oy0.f.a(this.f397671y, dv0Var.f397671y) && oy0.f.a(this.f397672z, dv0Var.f397672z) && oy0.f.a(this.A, dv0Var.A) && oy0.f.a(this.B, dv0Var.B) && oy0.f.a(this.C, dv0Var.C) && oy0.f.a(this.D, dv0Var.D) && oy0.f.a(this.E, dv0Var.E) && oy0.f.a(this.F, dv0Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(dv0Var.G)) && oy0.f.a(this.H, dv0Var.H) && oy0.f.a(this.I, dv0Var.I) && oy0.f.a(Integer.valueOf(this.f397652J), Integer.valueOf(dv0Var.f397652J)) && oy0.f.a(this.K, dv0Var.K) && oy0.f.a(this.L, dv0Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(dv0Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(dv0Var.N)) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(dv0Var.P)) && oy0.f.a(Long.valueOf(this.Q), Long.valueOf(dv0Var.Q)) && oy0.f.a(this.R, dv0Var.R) && oy0.f.a(Integer.valueOf(this.S), Integer.valueOf(dv0Var.S)) && oy0.f.a(Integer.valueOf(this.T), Integer.valueOf(dv0Var.T)) && oy0.f.a(this.U, dv0Var.U) && oy0.f.a(Integer.valueOf(this.V), Integer.valueOf(dv0Var.V)) && oy0.f.a(this.W, dv0Var.W);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x021a  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.dv0.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397661o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            rq0 rq0Var = this.f397653d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f397653d.writeFields(aVar);
            }
            String str = this.f397654e;
            if (str != null) {
                aVar.j(3, str);
            }
            FinderObjectDesc finderObjectDesc = this.f397655f;
            if (finderObjectDesc != null) {
                aVar.i(4, finderObjectDesc.computeSize());
                this.f397655f.writeFields(aVar);
            }
            String str2 = this.f397656g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f397657h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f397658i);
            aVar.e(8, this.f397659m);
            com.tencent.mm.protobuf.g gVar = this.f397660n;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            aVar.g(10, 8, linkedList);
            k52 k52Var = this.f397662p;
            if (k52Var != null) {
                aVar.i(11, k52Var.computeSize());
                this.f397662p.writeFields(aVar);
            }
            aVar.e(12, this.f397663q);
            aVar.g(13, 1, this.f397664r);
            aVar.g(14, 1, this.f397665s);
            aVar.g(15, 1, this.f397666t);
            aVar.g(16, 1, this.f397667u);
            String str4 = this.f397668v;
            if (str4 != null) {
                aVar.j(17, str4);
            }
            aVar.e(18, this.f397669w);
            aVar.e(19, this.f397670x);
            og1 og1Var = this.f397671y;
            if (og1Var != null) {
                aVar.i(20, og1Var.computeSize());
                this.f397671y.writeFields(aVar);
            }
            aVar.g(21, 1, this.f397672z);
            aVar.g(22, 1, this.A);
            com.tencent.mm.protobuf.g gVar2 = this.B;
            if (gVar2 != null) {
                aVar.b(23, gVar2);
            }
            o17 o17Var = this.C;
            if (o17Var != null) {
                aVar.i(24, o17Var.computeSize());
                this.C.writeFields(aVar);
            }
            o86 o86Var = this.D;
            if (o86Var != null) {
                aVar.i(25, o86Var.computeSize());
                this.D.writeFields(aVar);
            }
            aVar.g(26, 1, this.E);
            com.tencent.mm.protobuf.g gVar3 = this.F;
            if (gVar3 != null) {
                aVar.b(27, gVar3);
            }
            aVar.e(28, this.G);
            iz3 iz3Var = this.H;
            if (iz3Var != null) {
                aVar.i(29, iz3Var.computeSize());
                this.H.writeFields(aVar);
            }
            String str5 = this.I;
            if (str5 != null) {
                aVar.j(30, str5);
            }
            aVar.e(31, this.f397652J);
            lh1 lh1Var = this.K;
            if (lh1Var != null) {
                aVar.i(32, lh1Var.computeSize());
                this.K.writeFields(aVar);
            }
            i35 i35Var = this.L;
            if (i35Var != null) {
                aVar.i(33, i35Var.computeSize());
                this.L.writeFields(aVar);
            }
            aVar.e(34, this.M);
            aVar.e(37, this.N);
            aVar.e(40, this.P);
            aVar.h(42, this.Q);
            hu1 hu1Var = this.R;
            if (hu1Var != null) {
                aVar.i(43, hu1Var.computeSize());
                this.R.writeFields(aVar);
            }
            aVar.e(44, this.S);
            aVar.e(45, this.T);
            l35 l35Var = this.U;
            if (l35Var != null) {
                aVar.i(46, l35Var.computeSize());
                this.U.writeFields(aVar);
            }
            aVar.e(48, this.V);
            com.tencent.mm.protobuf.g gVar4 = this.W;
            if (gVar4 != null) {
                aVar.b(49, gVar4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            rq0 rq0Var2 = this.f397653d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str6 = this.f397654e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            FinderObjectDesc finderObjectDesc2 = this.f397655f;
            if (finderObjectDesc2 != null) {
                i17 += gl5.a.i(4, finderObjectDesc2.computeSize());
            }
            String str7 = this.f397656g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f397657h;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            int iE = i17 + gl5.a.e(7, this.f397658i) + gl5.a.e(8, this.f397659m);
            com.tencent.mm.protobuf.g gVar5 = this.f397660n;
            if (gVar5 != null) {
                iE += gl5.a.b(9, gVar5);
            }
            int iG = iE + gl5.a.g(10, 8, linkedList);
            k52 k52Var2 = this.f397662p;
            if (k52Var2 != null) {
                iG += gl5.a.i(11, k52Var2.computeSize());
            }
            int iE2 = iG + gl5.a.e(12, this.f397663q) + gl5.a.g(13, 1, this.f397664r) + gl5.a.g(14, 1, this.f397665s) + gl5.a.g(15, 1, this.f397666t) + gl5.a.g(16, 1, this.f397667u);
            String str9 = this.f397668v;
            if (str9 != null) {
                iE2 += gl5.a.j(17, str9);
            }
            int iE3 = iE2 + gl5.a.e(18, this.f397669w) + gl5.a.e(19, this.f397670x);
            og1 og1Var2 = this.f397671y;
            if (og1Var2 != null) {
                iE3 += gl5.a.i(20, og1Var2.computeSize());
            }
            int iG2 = iE3 + gl5.a.g(21, 1, this.f397672z) + gl5.a.g(22, 1, this.A);
            com.tencent.mm.protobuf.g gVar6 = this.B;
            if (gVar6 != null) {
                iG2 += gl5.a.b(23, gVar6);
            }
            o17 o17Var2 = this.C;
            if (o17Var2 != null) {
                iG2 += gl5.a.i(24, o17Var2.computeSize());
            }
            o86 o86Var2 = this.D;
            if (o86Var2 != null) {
                iG2 += gl5.a.i(25, o86Var2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(26, 1, this.E);
            com.tencent.mm.protobuf.g gVar7 = this.F;
            if (gVar7 != null) {
                iG3 += gl5.a.b(27, gVar7);
            }
            int iE4 = iG3 + gl5.a.e(28, this.G);
            iz3 iz3Var2 = this.H;
            if (iz3Var2 != null) {
                iE4 += gl5.a.i(29, iz3Var2.computeSize());
            }
            String str10 = this.I;
            if (str10 != null) {
                iE4 += gl5.a.j(30, str10);
            }
            int iE5 = iE4 + gl5.a.e(31, this.f397652J);
            lh1 lh1Var2 = this.K;
            if (lh1Var2 != null) {
                iE5 += gl5.a.i(32, lh1Var2.computeSize());
            }
            i35 i35Var2 = this.L;
            if (i35Var2 != null) {
                iE5 += gl5.a.i(33, i35Var2.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(34, this.M) + gl5.a.e(37, this.N) + gl5.a.e(40, this.P) + gl5.a.h(42, this.Q);
            hu1 hu1Var2 = this.R;
            if (hu1Var2 != null) {
                iE6 += gl5.a.i(43, hu1Var2.computeSize());
            }
            int iE7 = iE6 + gl5.a.e(44, this.S) + gl5.a.e(45, this.T);
            l35 l35Var2 = this.U;
            if (l35Var2 != null) {
                iE7 += gl5.a.i(46, l35Var2.computeSize());
            }
            int iE8 = iE7 + gl5.a.e(48, this.V);
            com.tencent.mm.protobuf.g gVar8 = this.W;
            return gVar8 != null ? iE8 + gl5.a.b(49, gVar8) : iE8;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f397664r.clear();
            this.f397665s.clear();
            this.f397666t.clear();
            this.f397667u.clear();
            this.f397672z.clear();
            this.A.clear();
            this.E.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        dv0 dv0Var = (dv0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    dv0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr3 != null && bArr3.length > 0) {
                        rq0Var3.parseFrom(bArr3);
                    }
                    dv0Var.f397653d = rq0Var3;
                }
                return 0;
            case 3:
                dv0Var.f397654e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    FinderObjectDesc finderObjectDesc3 = new FinderObjectDesc();
                    if (bArr4 != null && bArr4.length > 0) {
                        finderObjectDesc3.parseFrom(bArr4);
                    }
                    dv0Var.f397655f = finderObjectDesc3;
                }
                return 0;
            case 5:
                dv0Var.f397656g = aVar3.k(iIntValue);
                return 0;
            case 6:
                dv0Var.f397657h = aVar3.k(iIntValue);
                return 0;
            case 7:
                dv0Var.f397658i = aVar3.g(iIntValue);
                return 0;
            case 8:
                dv0Var.f397659m = aVar3.g(iIntValue);
                return 0;
            case 9:
                dv0Var.f397660n = aVar3.d(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    xr2 xr2Var = new xr2();
                    if (bArr5 != null && bArr5.length > 0) {
                        xr2Var.parseFrom(bArr5);
                    }
                    dv0Var.f397661o.add(xr2Var);
                }
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    k52 k52Var3 = new k52();
                    if (bArr6 != null && bArr6.length > 0) {
                        k52Var3.parseFrom(bArr6);
                    }
                    dv0Var.f397662p = k52Var3;
                }
                return 0;
            case 12:
                dv0Var.f397663q = aVar3.g(iIntValue);
                return 0;
            case 13:
                dv0Var.f397664r.add(aVar3.k(iIntValue));
                return 0;
            case 14:
                dv0Var.f397665s.add(aVar3.k(iIntValue));
                return 0;
            case 15:
                dv0Var.f397666t.add(aVar3.k(iIntValue));
                return 0;
            case 16:
                dv0Var.f397667u.add(aVar3.k(iIntValue));
                return 0;
            case 17:
                dv0Var.f397668v = aVar3.k(iIntValue);
                return 0;
            case 18:
                dv0Var.f397669w = aVar3.g(iIntValue);
                return 0;
            case 19:
                dv0Var.f397670x = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    og1 og1Var3 = new og1();
                    if (bArr7 != null && bArr7.length > 0) {
                        og1Var3.parseFrom(bArr7);
                    }
                    dv0Var.f397671y = og1Var3;
                }
                return 0;
            case 21:
                dv0Var.f397672z.add(aVar3.k(iIntValue));
                return 0;
            case 22:
                dv0Var.A.add(aVar3.k(iIntValue));
                return 0;
            case 23:
                dv0Var.B = aVar3.d(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    o17 o17Var3 = new o17();
                    if (bArr8 != null && bArr8.length > 0) {
                        o17Var3.parseFrom(bArr8);
                    }
                    dv0Var.C = o17Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    o86 o86Var3 = new o86();
                    if (bArr9 != null && bArr9.length > 0) {
                        o86Var3.parseFrom(bArr9);
                    }
                    dv0Var.D = o86Var3;
                }
                return 0;
            case 26:
                dv0Var.E.add(aVar3.k(iIntValue));
                return 0;
            case 27:
                dv0Var.F = aVar3.d(iIntValue);
                return 0;
            case 28:
                dv0Var.G = aVar3.g(iIntValue);
                return 0;
            case 29:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    iz3 iz3Var3 = new iz3();
                    if (bArr10 != null && bArr10.length > 0) {
                        iz3Var3.parseFrom(bArr10);
                    }
                    dv0Var.H = iz3Var3;
                }
                return 0;
            case 30:
                dv0Var.I = aVar3.k(iIntValue);
                return 0;
            case 31:
                dv0Var.f397652J = aVar3.g(iIntValue);
                return 0;
            case 32:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    lh1 lh1Var3 = new lh1();
                    if (bArr11 != null && bArr11.length > 0) {
                        lh1Var3.parseFrom(bArr11);
                    }
                    dv0Var.K = lh1Var3;
                }
                return 0;
            case 33:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    i35 i35Var3 = new i35();
                    if (bArr12 != null && bArr12.length > 0) {
                        i35Var3.parseFrom(bArr12);
                    }
                    dv0Var.L = i35Var3;
                }
                return 0;
            case 34:
                dv0Var.M = aVar3.g(iIntValue);
                return 0;
            case 35:
            case 36:
            case 38:
            case 39:
            case 41:
            case 47:
            default:
                return -1;
            case 37:
                dv0Var.N = aVar3.g(iIntValue);
                return 0;
            case 40:
                dv0Var.P = aVar3.g(iIntValue);
                return 0;
            case 42:
                dv0Var.Q = aVar3.i(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    hu1 hu1Var3 = new hu1();
                    if (bArr13 != null && bArr13.length > 0) {
                        hu1Var3.parseFrom(bArr13);
                    }
                    dv0Var.R = hu1Var3;
                }
                return 0;
            case 44:
                dv0Var.S = aVar3.g(iIntValue);
                return 0;
            case 45:
                dv0Var.T = aVar3.g(iIntValue);
                return 0;
            case 46:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    l35 l35Var3 = new l35();
                    if (bArr14 != null && bArr14.length > 0) {
                        l35Var3.parseFrom(bArr14);
                    }
                    dv0Var.U = l35Var3;
                }
                return 0;
            case 48:
                dv0Var.V = aVar3.g(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                dv0Var.W = aVar3.d(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, true);
            eVar.d(jSONObject, "finderBasereq", this.f397653d, true);
            eVar.d(jSONObject, "finderUsername", this.f397654e, true);
            eVar.d(jSONObject, "objectDesc", this.f397655f, true);
            eVar.d(jSONObject, ClientInfoTable.Columns.CLIENTID, this.f397656g, true);
            eVar.d(jSONObject, "applyUsername", this.f397657h, true);
            eVar.d(jSONObject, "businessType", Integer.valueOf(this.f397658i), true);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f397659m), true);
            eVar.d(jSONObject, "ticket", this.f397660n, true);
            eVar.d(jSONObject, "topic_info_list", this.f397661o, true);
            eVar.d(jSONObject, "tag_info", this.f397662p, true);
            eVar.d(jSONObject, "visibility_mode", Integer.valueOf(this.f397663q), true);
            eVar.d(jSONObject, "visibility_file_id_list", this.f397664r, true);
            eVar.d(jSONObject, "redpacket_refer_chatroom_id_list", this.f397665s, true);
            eVar.d(jSONObject, "visible_chatroom_id_list", this.f397666t, true);
            eVar.d(jSONObject, "visible_username_list", this.f397667u, true);
            eVar.d(jSONObject, "game_app_id", this.f397668v, true);
            eVar.d(jSONObject, "charge_flag", Integer.valueOf(this.f397669w), true);
            eVar.d(jSONObject, "charge_unit_price_in_wecoin", Integer.valueOf(this.f397670x), true);
            eVar.d(jSONObject, "bulletin", this.f397671y, true);
            eVar.d(jSONObject, "free_of_charge_chatroom_id_list", this.f397672z, true);
            eVar.d(jSONObject, "free_of_charge_username_list", this.A, true);
            eVar.d(jSONObject, "hardware_info", this.B, true);
            eVar.d(jSONObject, "wxa_game_live_info", this.C, true);
            eVar.d(jSONObject, "thirdparty_param", this.D, true);
            eVar.d(jSONObject, "free_of_charge_file_id_list", this.E, true);
            eVar.d(jSONObject, "spam_check_info", this.F, true);
            eVar.d(jSONObject, "acknowledge_spam_msg", Integer.valueOf(this.G), true);
            eVar.d(jSONObject, "live_room_img", this.H, true);
            eVar.d(jSONObject, "notice_id", this.I, true);
            eVar.d(jSONObject, "live_entrance_type", Integer.valueOf(this.f397652J), true);
            eVar.d(jSONObject, "client_status", this.K, true);
            eVar.d(jSONObject, "purchase_preview_info", this.L, true);
            eVar.d(jSONObject, "live_mode", Integer.valueOf(this.M), true);
            eVar.d(jSONObject, "charge_is_member_free", Integer.valueOf(this.N), true);
            eVar.d(jSONObject, "screen_orientation", Integer.valueOf(this.P), true);
            eVar.d(jSONObject, "charge_free_flag", Long.valueOf(this.Q), true);
            eVar.d(jSONObject, "live_mode_info", this.R, true);
            eVar.d(jSONObject, "notificationmsg_trigger_type", Integer.valueOf(this.S), true);
            eVar.d(jSONObject, "game_live_stream_type", Integer.valueOf(this.T), true);
            eVar.d(jSONObject, "purchase_mic_setting", this.U, true);
            eVar.d(jSONObject, "create_live_page_mode", Integer.valueOf(this.V), true);
            eVar.d(jSONObject, "create_live_bubble_buffer", this.W, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
