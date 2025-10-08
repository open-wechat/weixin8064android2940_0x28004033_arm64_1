package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class hn extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public z5 f400905d;

    /* renamed from: e, reason: collision with root package name */
    public String f400906e;

    /* renamed from: f, reason: collision with root package name */
    public int f400907f;

    /* renamed from: g, reason: collision with root package name */
    public int f400908g;

    /* renamed from: h, reason: collision with root package name */
    public long f400909h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hn)) {
            return false;
        }
        hn hnVar = (hn) fVar;
        return oy0.f.a(this.BaseRequest, hnVar.BaseRequest) && oy0.f.a(this.f400905d, hnVar.f400905d) && oy0.f.a(this.f400906e, hnVar.f400906e) && oy0.f.a(Integer.valueOf(this.f400907f), Integer.valueOf(hnVar.f400907f)) && oy0.f.a(Integer.valueOf(this.f400908g), Integer.valueOf(hnVar.f400908g)) && oy0.f.a(Long.valueOf(this.f400909h), Long.valueOf(hnVar.f400909h));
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
            z5 z5Var = this.f400905d;
            if (z5Var != null) {
                aVar.i(2, z5Var.computeSize());
                this.f400905d.writeFields(aVar);
            }
            String str = this.f400906e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f400907f);
            aVar.e(5, this.f400908g);
            aVar.h(6, this.f400909h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            z5 z5Var2 = this.f400905d;
            if (z5Var2 != null) {
                i17 += gl5.a.i(2, z5Var2.computeSize());
            }
            String str2 = this.f400906e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.f400907f) + gl5.a.e(5, this.f400908g) + gl5.a.h(6, this.f400909h);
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
        hn hnVar = (hn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    hnVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    z5 z5Var3 = new z5();
                    if (bArr2 != null && bArr2.length > 0) {
                        z5Var3.parseFrom(bArr2);
                    }
                    hnVar.f400905d = z5Var3;
                }
                return 0;
            case 3:
                hnVar.f400906e = aVar3.k(iIntValue);
                return 0;
            case 4:
                hnVar.f400907f = aVar3.g(iIntValue);
                return 0;
            case 5:
                hnVar.f400908g = aVar3.g(iIntValue);
                return 0;
            case 6:
                hnVar.f400909h = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
