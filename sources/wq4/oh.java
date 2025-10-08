package wq4;

import com.tencent.mm.protocal.protobuf.GoodsObject;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class oh extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406547d;

    /* renamed from: e, reason: collision with root package name */
    public int f406548e;

    /* renamed from: f, reason: collision with root package name */
    public int f406549f;

    /* renamed from: g, reason: collision with root package name */
    public int f406550g;

    /* renamed from: h, reason: collision with root package name */
    public int f406551h;

    /* renamed from: i, reason: collision with root package name */
    public long f406552i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f406553m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f406554n;

    /* renamed from: o, reason: collision with root package name */
    public GoodsObject f406555o;

    /* renamed from: p, reason: collision with root package name */
    public int f406556p;

    /* renamed from: q, reason: collision with root package name */
    public int f406557q;

    /* renamed from: r, reason: collision with root package name */
    public nh f406558r;

    /* renamed from: s, reason: collision with root package name */
    public lh f406559s;

    /* renamed from: t, reason: collision with root package name */
    public mh f406560t;

    /* renamed from: u, reason: collision with root package name */
    public long f406561u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oh)) {
            return false;
        }
        oh ohVar = (oh) fVar;
        return oy0.f.a(this.BaseRequest, ohVar.BaseRequest) && oy0.f.a(this.f406547d, ohVar.f406547d) && oy0.f.a(Integer.valueOf(this.f406548e), Integer.valueOf(ohVar.f406548e)) && oy0.f.a(Integer.valueOf(this.f406549f), Integer.valueOf(ohVar.f406549f)) && oy0.f.a(Integer.valueOf(this.f406550g), Integer.valueOf(ohVar.f406550g)) && oy0.f.a(Integer.valueOf(this.f406551h), Integer.valueOf(ohVar.f406551h)) && oy0.f.a(Long.valueOf(this.f406552i), Long.valueOf(ohVar.f406552i)) && oy0.f.a(Boolean.valueOf(this.f406553m), Boolean.valueOf(ohVar.f406553m)) && oy0.f.a(Boolean.valueOf(this.f406554n), Boolean.valueOf(ohVar.f406554n)) && oy0.f.a(this.f406555o, ohVar.f406555o) && oy0.f.a(Integer.valueOf(this.f406556p), Integer.valueOf(ohVar.f406556p)) && oy0.f.a(Integer.valueOf(this.f406557q), Integer.valueOf(ohVar.f406557q)) && oy0.f.a(this.f406558r, ohVar.f406558r) && oy0.f.a(this.f406559s, ohVar.f406559s) && oy0.f.a(this.f406560t, ohVar.f406560t) && oy0.f.a(Long.valueOf(this.f406561u), Long.valueOf(ohVar.f406561u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f406547d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(11, this.f406548e);
            aVar.e(12, this.f406549f);
            aVar.e(16, this.f406550g);
            aVar.e(17, this.f406551h);
            aVar.h(18, this.f406552i);
            aVar.a(19, this.f406553m);
            aVar.a(20, this.f406554n);
            GoodsObject goodsObject = this.f406555o;
            if (goodsObject != null) {
                aVar.i(21, goodsObject.computeSize());
                this.f406555o.writeFields(aVar);
            }
            aVar.e(22, this.f406556p);
            aVar.e(23, this.f406557q);
            nh nhVar = this.f406558r;
            if (nhVar != null) {
                aVar.i(26, nhVar.computeSize());
                this.f406558r.writeFields(aVar);
            }
            lh lhVar = this.f406559s;
            if (lhVar != null) {
                aVar.i(31, lhVar.computeSize());
                this.f406559s.writeFields(aVar);
            }
            mh mhVar = this.f406560t;
            if (mhVar != null) {
                aVar.i(32, mhVar.computeSize());
                this.f406560t.writeFields(aVar);
            }
            aVar.h(50, this.f406561u);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f406547d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            int iE = i17 + gl5.a.e(11, this.f406548e) + gl5.a.e(12, this.f406549f) + gl5.a.e(16, this.f406550g) + gl5.a.e(17, this.f406551h) + gl5.a.h(18, this.f406552i) + gl5.a.a(19, this.f406553m) + gl5.a.a(20, this.f406554n);
            GoodsObject goodsObject2 = this.f406555o;
            if (goodsObject2 != null) {
                iE += gl5.a.i(21, goodsObject2.computeSize());
            }
            int iE2 = iE + gl5.a.e(22, this.f406556p) + gl5.a.e(23, this.f406557q);
            nh nhVar2 = this.f406558r;
            if (nhVar2 != null) {
                iE2 += gl5.a.i(26, nhVar2.computeSize());
            }
            lh lhVar2 = this.f406559s;
            if (lhVar2 != null) {
                iE2 += gl5.a.i(31, lhVar2.computeSize());
            }
            mh mhVar2 = this.f406560t;
            if (mhVar2 != null) {
                iE2 += gl5.a.i(32, mhVar2.computeSize());
            }
            return iE2 + gl5.a.h(50, this.f406561u);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        oh ohVar = (oh) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                ohVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ohVar.f406547d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 11) {
            ohVar.f406548e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 12) {
            ohVar.f406549f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 26) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                nh nhVar3 = new nh();
                if (bArr2 != null && bArr2.length > 0) {
                    nhVar3.parseFrom(bArr2);
                }
                ohVar.f406558r = nhVar3;
            }
            return 0;
        }
        if (iIntValue == 50) {
            ohVar.f406561u = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 31) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                lh lhVar3 = new lh();
                if (bArr3 != null && bArr3.length > 0) {
                    lhVar3.parseFrom(bArr3);
                }
                ohVar.f406559s = lhVar3;
            }
            return 0;
        }
        if (iIntValue == 32) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                mh mhVar3 = new mh();
                if (bArr4 != null && bArr4.length > 0) {
                    mhVar3.parseFrom(bArr4);
                }
                ohVar.f406560t = mhVar3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 16:
                ohVar.f406550g = aVar3.g(iIntValue);
                return 0;
            case 17:
                ohVar.f406551h = aVar3.g(iIntValue);
                return 0;
            case 18:
                ohVar.f406552i = aVar3.i(iIntValue);
                return 0;
            case 19:
                ohVar.f406553m = aVar3.c(iIntValue);
                return 0;
            case 20:
                ohVar.f406554n = aVar3.c(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    GoodsObject goodsObject3 = new GoodsObject();
                    if (bArr5 != null && bArr5.length > 0) {
                        goodsObject3.parseFrom(bArr5);
                    }
                    ohVar.f406555o = goodsObject3;
                }
                return 0;
            case 22:
                ohVar.f406556p = aVar3.g(iIntValue);
                return 0;
            case 23:
                ohVar.f406557q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
