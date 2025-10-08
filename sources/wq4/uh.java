package wq4;

import com.tencent.mm.protocal.protobuf.GoodsObject;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class uh extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f411611d;

    /* renamed from: e, reason: collision with root package name */
    public int f411612e;

    /* renamed from: f, reason: collision with root package name */
    public int f411613f;

    /* renamed from: g, reason: collision with root package name */
    public long f411614g;

    /* renamed from: h, reason: collision with root package name */
    public GoodsObject f411615h;

    /* renamed from: i, reason: collision with root package name */
    public int f411616i;

    /* renamed from: m, reason: collision with root package name */
    public wh f411617m;

    /* renamed from: n, reason: collision with root package name */
    public nh f411618n;

    /* renamed from: o, reason: collision with root package name */
    public long f411619o;

    /* renamed from: p, reason: collision with root package name */
    public String f411620p;

    /* renamed from: q, reason: collision with root package name */
    public String f411621q;

    /* renamed from: r, reason: collision with root package name */
    public String f411622r;

    /* renamed from: s, reason: collision with root package name */
    public String f411623s;

    /* renamed from: t, reason: collision with root package name */
    public String f411624t;

    /* renamed from: u, reason: collision with root package name */
    public int f411625u;

    /* renamed from: v, reason: collision with root package name */
    public int f411626v;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f411627w = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public String f411628x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uh)) {
            return false;
        }
        uh uhVar = (uh) fVar;
        return oy0.f.a(this.BaseRequest, uhVar.BaseRequest) && oy0.f.a(this.f411611d, uhVar.f411611d) && oy0.f.a(Integer.valueOf(this.f411612e), Integer.valueOf(uhVar.f411612e)) && oy0.f.a(Integer.valueOf(this.f411613f), Integer.valueOf(uhVar.f411613f)) && oy0.f.a(Long.valueOf(this.f411614g), Long.valueOf(uhVar.f411614g)) && oy0.f.a(this.f411615h, uhVar.f411615h) && oy0.f.a(Integer.valueOf(this.f411616i), Integer.valueOf(uhVar.f411616i)) && oy0.f.a(this.f411617m, uhVar.f411617m) && oy0.f.a(this.f411618n, uhVar.f411618n) && oy0.f.a(Long.valueOf(this.f411619o), Long.valueOf(uhVar.f411619o)) && oy0.f.a(this.f411620p, uhVar.f411620p) && oy0.f.a(this.f411621q, uhVar.f411621q) && oy0.f.a(this.f411622r, uhVar.f411622r) && oy0.f.a(this.f411623s, uhVar.f411623s) && oy0.f.a(this.f411624t, uhVar.f411624t) && oy0.f.a(Integer.valueOf(this.f411625u), Integer.valueOf(uhVar.f411625u)) && oy0.f.a(Integer.valueOf(this.f411626v), Integer.valueOf(uhVar.f411626v)) && oy0.f.a(this.f411627w, uhVar.f411627w) && oy0.f.a(this.f411628x, uhVar.f411628x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411627w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f411611d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(11, this.f411612e);
            aVar.e(12, this.f411613f);
            aVar.h(18, this.f411614g);
            GoodsObject goodsObject = this.f411615h;
            if (goodsObject != null) {
                aVar.i(21, goodsObject.computeSize());
                this.f411615h.writeFields(aVar);
            }
            aVar.e(22, this.f411616i);
            wh whVar = this.f411617m;
            if (whVar != null) {
                aVar.i(23, whVar.computeSize());
                this.f411617m.writeFields(aVar);
            }
            nh nhVar = this.f411618n;
            if (nhVar != null) {
                aVar.i(26, nhVar.computeSize());
                this.f411618n.writeFields(aVar);
            }
            aVar.h(27, this.f411619o);
            String str = this.f411620p;
            if (str != null) {
                aVar.j(28, str);
            }
            String str2 = this.f411621q;
            if (str2 != null) {
                aVar.j(29, str2);
            }
            String str3 = this.f411622r;
            if (str3 != null) {
                aVar.j(30, str3);
            }
            String str4 = this.f411623s;
            if (str4 != null) {
                aVar.j(31, str4);
            }
            String str5 = this.f411624t;
            if (str5 != null) {
                aVar.j(32, str5);
            }
            aVar.e(33, this.f411625u);
            aVar.e(34, this.f411626v);
            aVar.g(35, 8, linkedList);
            String str6 = this.f411628x;
            if (str6 != null) {
                aVar.j(37, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f411611d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            int iE = i17 + gl5.a.e(11, this.f411612e) + gl5.a.e(12, this.f411613f) + gl5.a.h(18, this.f411614g);
            GoodsObject goodsObject2 = this.f411615h;
            if (goodsObject2 != null) {
                iE += gl5.a.i(21, goodsObject2.computeSize());
            }
            int iE2 = iE + gl5.a.e(22, this.f411616i);
            wh whVar2 = this.f411617m;
            if (whVar2 != null) {
                iE2 += gl5.a.i(23, whVar2.computeSize());
            }
            nh nhVar2 = this.f411618n;
            if (nhVar2 != null) {
                iE2 += gl5.a.i(26, nhVar2.computeSize());
            }
            int iH = iE2 + gl5.a.h(27, this.f411619o);
            String str7 = this.f411620p;
            if (str7 != null) {
                iH += gl5.a.j(28, str7);
            }
            String str8 = this.f411621q;
            if (str8 != null) {
                iH += gl5.a.j(29, str8);
            }
            String str9 = this.f411622r;
            if (str9 != null) {
                iH += gl5.a.j(30, str9);
            }
            String str10 = this.f411623s;
            if (str10 != null) {
                iH += gl5.a.j(31, str10);
            }
            String str11 = this.f411624t;
            if (str11 != null) {
                iH += gl5.a.j(32, str11);
            }
            int iE3 = iH + gl5.a.e(33, this.f411625u) + gl5.a.e(34, this.f411626v) + gl5.a.g(35, 8, linkedList);
            String str12 = this.f411628x;
            return str12 != null ? iE3 + gl5.a.j(37, str12) : iE3;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        uh uhVar = (uh) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                uhVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            uhVar.f411611d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 11) {
            uhVar.f411612e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 12) {
            uhVar.f411613f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 18) {
            uhVar.f411614g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 37) {
            uhVar.f411628x = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 21:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    GoodsObject goodsObject3 = new GoodsObject();
                    if (bArr3 != null && bArr3.length > 0) {
                        goodsObject3.parseFrom(bArr3);
                    }
                    uhVar.f411615h = goodsObject3;
                }
                return 0;
            case 22:
                uhVar.f411616i = aVar3.g(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    wh whVar3 = new wh();
                    if (bArr4 != null && bArr4.length > 0) {
                        whVar3.parseFrom(bArr4);
                    }
                    uhVar.f411617m = whVar3;
                }
                return 0;
            default:
                switch (iIntValue) {
                    case 26:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i27 = 0; i27 < size4; i27++) {
                            byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                            nh nhVar3 = new nh();
                            if (bArr5 != null && bArr5.length > 0) {
                                nhVar3.parseFrom(bArr5);
                            }
                            uhVar.f411618n = nhVar3;
                        }
                        return 0;
                    case 27:
                        uhVar.f411619o = aVar3.i(iIntValue);
                        return 0;
                    case 28:
                        uhVar.f411620p = aVar3.k(iIntValue);
                        return 0;
                    case 29:
                        uhVar.f411621q = aVar3.k(iIntValue);
                        return 0;
                    case 30:
                        uhVar.f411622r = aVar3.k(iIntValue);
                        return 0;
                    case 31:
                        uhVar.f411623s = aVar3.k(iIntValue);
                        return 0;
                    case 32:
                        uhVar.f411624t = aVar3.k(iIntValue);
                        return 0;
                    case 33:
                        uhVar.f411625u = aVar3.g(iIntValue);
                        return 0;
                    case 34:
                        uhVar.f411626v = aVar3.g(iIntValue);
                        return 0;
                    case 35:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i28 = 0; i28 < size5; i28++) {
                            byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                            kh khVar = new kh();
                            if (bArr6 != null && bArr6.length > 0) {
                                khVar.parseFrom(bArr6);
                            }
                            uhVar.f411627w.add(khVar);
                        }
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
