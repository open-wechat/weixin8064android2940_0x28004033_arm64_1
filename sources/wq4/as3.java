package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class as3 extends df5 {

    /* renamed from: d */
    public String f395078d;

    /* renamed from: e */
    public LinkedList f395079e = new LinkedList();

    /* renamed from: f */
    public int f395080f;

    /* renamed from: g */
    public int f395081g;

    /* renamed from: h */
    public j17 f395082h;

    /* renamed from: i */
    public boolean f395083i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof as3)) {
            return false;
        }
        as3 as3Var = (as3) fVar;
        return oy0.f.a(this.BaseRequest, as3Var.BaseRequest) && oy0.f.a(this.f395078d, as3Var.f395078d) && oy0.f.a(this.f395079e, as3Var.f395079e) && oy0.f.a(Integer.valueOf(this.f395080f), Integer.valueOf(as3Var.f395080f)) && oy0.f.a(Integer.valueOf(this.f395081g), Integer.valueOf(as3Var.f395081g)) && oy0.f.a(this.f395082h, as3Var.f395082h) && oy0.f.a(Boolean.valueOf(this.f395083i), Boolean.valueOf(as3Var.f395083i));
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
            String str = this.f395078d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f395079e);
            aVar.e(4, this.f395080f);
            aVar.e(5, this.f395081g);
            j17 j17Var = this.f395082h;
            if (j17Var != null) {
                aVar.i(6, j17Var.computeSize());
                this.f395082h.writeFields(aVar);
            }
            aVar.a(7, this.f395083i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f395078d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f395079e) + gl5.a.e(4, this.f395080f) + gl5.a.e(5, this.f395081g);
            j17 j17Var2 = this.f395082h;
            if (j17Var2 != null) {
                iG += gl5.a.i(6, j17Var2.computeSize());
            }
            return iG + gl5.a.a(7, this.f395083i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f395079e.clear();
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
        as3 as3Var = (as3) objArr[1];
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
                    as3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                as3Var.f395078d = aVar3.k(iIntValue);
                return 0;
            case 3:
                as3Var.f395079e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                as3Var.f395080f = aVar3.g(iIntValue);
                return 0;
            case 5:
                as3Var.f395081g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    j17 j17Var3 = new j17();
                    if (bArr3 != null && bArr3.length > 0) {
                        j17Var3.parseFrom(bArr3);
                    }
                    as3Var.f395082h = j17Var3;
                }
                return 0;
            case 7:
                as3Var.f395083i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
