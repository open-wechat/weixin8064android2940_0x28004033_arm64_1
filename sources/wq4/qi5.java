package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class qi5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f408303d;

    /* renamed from: e, reason: collision with root package name */
    public int f408304e;

    /* renamed from: f, reason: collision with root package name */
    public long f408305f;

    /* renamed from: g, reason: collision with root package name */
    public int f408306g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f408307h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f408308i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public nh f408309m;

    /* renamed from: n, reason: collision with root package name */
    public lh f408310n;

    /* renamed from: o, reason: collision with root package name */
    public mh f408311o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qi5)) {
            return false;
        }
        qi5 qi5Var = (qi5) fVar;
        return oy0.f.a(this.BaseRequest, qi5Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f408303d), Long.valueOf(qi5Var.f408303d)) && oy0.f.a(Integer.valueOf(this.f408304e), Integer.valueOf(qi5Var.f408304e)) && oy0.f.a(Long.valueOf(this.f408305f), Long.valueOf(qi5Var.f408305f)) && oy0.f.a(Integer.valueOf(this.f408306g), Integer.valueOf(qi5Var.f408306g)) && oy0.f.a(Boolean.valueOf(this.f408307h), Boolean.valueOf(qi5Var.f408307h)) && oy0.f.a(this.f408308i, qi5Var.f408308i) && oy0.f.a(this.f408309m, qi5Var.f408309m) && oy0.f.a(this.f408310n, qi5Var.f408310n) && oy0.f.a(this.f408311o, qi5Var.f408311o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408308i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.h(2, this.f408303d);
            aVar.e(5, this.f408304e);
            aVar.h(7, this.f408305f);
            aVar.e(9, this.f408306g);
            aVar.a(10, this.f408307h);
            aVar.g(8, 8, linkedList);
            nh nhVar = this.f408309m;
            if (nhVar != null) {
                aVar.i(101, nhVar.computeSize());
                this.f408309m.writeFields(aVar);
            }
            lh lhVar = this.f408310n;
            if (lhVar != null) {
                aVar.i(102, lhVar.computeSize());
                this.f408310n.writeFields(aVar);
            }
            mh mhVar = this.f408311o;
            if (mhVar != null) {
                aVar.i(103, mhVar.computeSize());
                this.f408311o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f408303d) + gl5.a.e(5, this.f408304e) + gl5.a.h(7, this.f408305f) + gl5.a.e(9, this.f408306g) + gl5.a.a(10, this.f408307h) + gl5.a.g(8, 8, linkedList);
            nh nhVar2 = this.f408309m;
            if (nhVar2 != null) {
                i17 += gl5.a.i(101, nhVar2.computeSize());
            }
            lh lhVar2 = this.f408310n;
            if (lhVar2 != null) {
                i17 += gl5.a.i(102, lhVar2.computeSize());
            }
            mh mhVar2 = this.f408311o;
            return mhVar2 != null ? i17 + gl5.a.i(103, mhVar2.computeSize()) : i17;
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
        qi5 qi5Var = (qi5) objArr[1];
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
                qi5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            qi5Var.f408303d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            qi5Var.f408304e = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 7:
                qi5Var.f408305f = aVar3.i(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    pi5 pi5Var = new pi5();
                    if (bArr3 != null && bArr3.length > 0) {
                        pi5Var.parseFrom(bArr3);
                    }
                    qi5Var.f408308i.add(pi5Var);
                }
                return 0;
            case 9:
                qi5Var.f408306g = aVar3.g(iIntValue);
                return 0;
            case 10:
                qi5Var.f408307h = aVar3.c(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 101:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i26 = 0; i26 < size3; i26++) {
                            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                            nh nhVar3 = new nh();
                            if (bArr4 != null && bArr4.length > 0) {
                                nhVar3.parseFrom(bArr4);
                            }
                            qi5Var.f408309m = nhVar3;
                        }
                        return 0;
                    case 102:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i27 = 0; i27 < size4; i27++) {
                            byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                            lh lhVar3 = new lh();
                            if (bArr5 != null && bArr5.length > 0) {
                                lhVar3.parseFrom(bArr5);
                            }
                            qi5Var.f408310n = lhVar3;
                        }
                        return 0;
                    case 103:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i28 = 0; i28 < size5; i28++) {
                            byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                            mh mhVar3 = new mh();
                            if (bArr6 != null && bArr6.length > 0) {
                                mhVar3.parseFrom(bArr6);
                            }
                            qi5Var.f408311o = mhVar3;
                        }
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
