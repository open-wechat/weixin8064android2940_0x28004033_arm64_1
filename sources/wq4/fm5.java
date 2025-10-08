package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fm5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399187d;

    /* renamed from: e, reason: collision with root package name */
    public String f399188e;

    /* renamed from: f, reason: collision with root package name */
    public int f399189f;

    /* renamed from: g, reason: collision with root package name */
    public int f399190g;

    /* renamed from: h, reason: collision with root package name */
    public String f399191h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fm5)) {
            return false;
        }
        fm5 fm5Var = (fm5) fVar;
        return oy0.f.a(this.BaseRequest, fm5Var.BaseRequest) && oy0.f.a(this.f399187d, fm5Var.f399187d) && oy0.f.a(this.f399188e, fm5Var.f399188e) && oy0.f.a(Integer.valueOf(this.f399189f), Integer.valueOf(fm5Var.f399189f)) && oy0.f.a(Integer.valueOf(this.f399190g), Integer.valueOf(fm5Var.f399190g)) && oy0.f.a(this.f399191h, fm5Var.f399191h);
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
            String str = this.f399187d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399188e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f399189f);
            aVar.e(5, this.f399190g);
            String str3 = this.f399191h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f399187d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f399188e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f399189f) + gl5.a.e(5, this.f399190g);
            String str6 = this.f399191h;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        fm5 fm5Var = (fm5) objArr[1];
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
                    fm5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fm5Var.f399187d = aVar3.k(iIntValue);
                return 0;
            case 3:
                fm5Var.f399188e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fm5Var.f399189f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fm5Var.f399190g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fm5Var.f399191h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
