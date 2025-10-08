package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class w80 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f245749d;

    /* renamed from: e, reason: collision with root package name */
    public long f245750e;

    /* renamed from: f, reason: collision with root package name */
    public long f245751f;

    /* renamed from: g, reason: collision with root package name */
    public int f245752g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f245753h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f245754i = new boolean[7];

    static {
        new w80();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w80)) {
            return false;
        }
        w80 w80Var = (w80) fVar;
        return oy0.f.a(this.BaseRequest, w80Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f245749d), Long.valueOf(w80Var.f245749d)) && oy0.f.a(Long.valueOf(this.f245750e), Long.valueOf(w80Var.f245750e)) && oy0.f.a(Long.valueOf(this.f245751f), Long.valueOf(w80Var.f245751f)) && oy0.f.a(Integer.valueOf(this.f245752g), Integer.valueOf(w80Var.f245752g)) && oy0.f.a(this.f245753h, w80Var.f245753h);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f245754i[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245753h;
        int iE = 0;
        boolean[] zArr = this.f245754i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f245749d);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245750e);
            }
            if (zArr[4]) {
                aVar.h(4, this.f245751f);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245752g);
            }
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f245749d);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f245750e);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f245751f);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f245752g);
            }
            return iE + gl5.a.g(6, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.BaseRequest = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f245749d = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245750e = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245751f = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245752g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    j90 j90Var = new j90();
                    if (bArr2 != null && bArr2.length > 0) {
                        j90Var.parseFrom(bArr2);
                    }
                    linkedList.add(j90Var);
                }
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (w80) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f245754i[1] = true;
        return this;
    }
}
