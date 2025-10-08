package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fd3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398980d;

    /* renamed from: e, reason: collision with root package name */
    public String f398981e;

    /* renamed from: f, reason: collision with root package name */
    public int f398982f;

    /* renamed from: g, reason: collision with root package name */
    public int f398983g;

    /* renamed from: h, reason: collision with root package name */
    public int f398984h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398985i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fd3)) {
            return false;
        }
        fd3 fd3Var = (fd3) fVar;
        return oy0.f.a(this.BaseRequest, fd3Var.BaseRequest) && oy0.f.a(this.f398980d, fd3Var.f398980d) && oy0.f.a(this.f398981e, fd3Var.f398981e) && oy0.f.a(Integer.valueOf(this.f398982f), Integer.valueOf(fd3Var.f398982f)) && oy0.f.a(Integer.valueOf(this.f398983g), Integer.valueOf(fd3Var.f398983g)) && oy0.f.a(Integer.valueOf(this.f398984h), Integer.valueOf(fd3Var.f398984h)) && oy0.f.a(this.f398985i, fd3Var.f398985i);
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
            String str = this.f398980d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398981e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f398982f);
            aVar.e(5, this.f398983g);
            aVar.e(6, this.f398984h);
            com.tencent.mm.protobuf.g gVar = this.f398985i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f398980d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f398981e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f398982f) + gl5.a.e(5, this.f398983g) + gl5.a.e(6, this.f398984h);
            com.tencent.mm.protobuf.g gVar2 = this.f398985i;
            return gVar2 != null ? iE + gl5.a.b(7, gVar2) : iE;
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
        fd3 fd3Var = (fd3) objArr[1];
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
                    fd3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fd3Var.f398980d = aVar3.k(iIntValue);
                return 0;
            case 3:
                fd3Var.f398981e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fd3Var.f398982f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fd3Var.f398983g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fd3Var.f398984h = aVar3.g(iIntValue);
                return 0;
            case 7:
                fd3Var.f398985i = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
