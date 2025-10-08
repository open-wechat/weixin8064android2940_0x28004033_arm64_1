package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class gq5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f400176d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f400177e;

    /* renamed from: f, reason: collision with root package name */
    public int f400178f;

    /* renamed from: g, reason: collision with root package name */
    public int f400179g;

    /* renamed from: h, reason: collision with root package name */
    public int f400180h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gq5)) {
            return false;
        }
        gq5 gq5Var = (gq5) fVar;
        return oy0.f.a(this.BaseRequest, gq5Var.BaseRequest) && oy0.f.a(Boolean.valueOf(this.f400176d), Boolean.valueOf(gq5Var.f400176d)) && oy0.f.a(Boolean.valueOf(this.f400177e), Boolean.valueOf(gq5Var.f400177e)) && oy0.f.a(Integer.valueOf(this.f400178f), Integer.valueOf(gq5Var.f400178f)) && oy0.f.a(Integer.valueOf(this.f400179g), Integer.valueOf(gq5Var.f400179g)) && oy0.f.a(Integer.valueOf(this.f400180h), Integer.valueOf(gq5Var.f400180h));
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
            aVar.a(2, this.f400176d);
            aVar.a(3, this.f400177e);
            aVar.e(4, this.f400178f);
            aVar.e(5, this.f400179g);
            aVar.e(6, this.f400180h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.a(2, this.f400176d) + gl5.a.a(3, this.f400177e) + gl5.a.e(4, this.f400178f) + gl5.a.e(5, this.f400179g) + gl5.a.e(6, this.f400180h);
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
        gq5 gq5Var = (gq5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    gq5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gq5Var.f400176d = aVar3.c(iIntValue);
                return 0;
            case 3:
                gq5Var.f400177e = aVar3.c(iIntValue);
                return 0;
            case 4:
                gq5Var.f400178f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gq5Var.f400179g = aVar3.g(iIntValue);
                return 0;
            case 6:
                gq5Var.f400180h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
