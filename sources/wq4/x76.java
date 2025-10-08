package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class x76 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414076d;

    /* renamed from: e, reason: collision with root package name */
    public int f414077e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f414078f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f414079g;

    /* renamed from: h, reason: collision with root package name */
    public String f414080h;

    /* renamed from: i, reason: collision with root package name */
    public String f414081i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x76)) {
            return false;
        }
        x76 x76Var = (x76) fVar;
        return oy0.f.a(this.BaseRequest, x76Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f414076d), Integer.valueOf(x76Var.f414076d)) && oy0.f.a(Integer.valueOf(this.f414077e), Integer.valueOf(x76Var.f414077e)) && oy0.f.a(this.f414078f, x76Var.f414078f) && oy0.f.a(this.f414079g, x76Var.f414079g) && oy0.f.a(this.f414080h, x76Var.f414080h) && oy0.f.a(this.f414081i, x76Var.f414081i);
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
            aVar.e(2, this.f414076d);
            aVar.e(3, this.f414077e);
            nh5 nh5Var = this.f414078f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f414078f.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f414079g;
            if (nh5Var2 != null) {
                aVar.i(5, nh5Var2.computeSize());
                this.f414079g.writeFields(aVar);
            }
            String str = this.f414080h;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f414081i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414076d) + gl5.a.e(3, this.f414077e);
            nh5 nh5Var3 = this.f414078f;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(4, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f414079g;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(5, nh5Var4.computeSize());
            }
            String str3 = this.f414080h;
            if (str3 != null) {
                i17 += gl5.a.j(6, str3);
            }
            String str4 = this.f414081i;
            return str4 != null ? i17 + gl5.a.j(7, str4) : i17;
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
        x76 x76Var = (x76) objArr[1];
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
                    x76Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                x76Var.f414076d = aVar3.g(iIntValue);
                return 0;
            case 3:
                x76Var.f414077e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    x76Var.f414078f = nh5Var5;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    x76Var.f414079g = nh5Var6;
                }
                return 0;
            case 6:
                x76Var.f414080h = aVar3.k(iIntValue);
                return 0;
            case 7:
                x76Var.f414081i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
