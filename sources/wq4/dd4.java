package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class dd4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397285d;

    /* renamed from: e, reason: collision with root package name */
    public int f397286e;

    /* renamed from: g, reason: collision with root package name */
    public int f397288g;

    /* renamed from: i, reason: collision with root package name */
    public String f397290i;

    /* renamed from: m, reason: collision with root package name */
    public int f397291m;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f397287f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f397289h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dd4)) {
            return false;
        }
        dd4 dd4Var = (dd4) fVar;
        return oy0.f.a(this.BaseRequest, dd4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f397285d), Integer.valueOf(dd4Var.f397285d)) && oy0.f.a(Integer.valueOf(this.f397286e), Integer.valueOf(dd4Var.f397286e)) && oy0.f.a(this.f397287f, dd4Var.f397287f) && oy0.f.a(Integer.valueOf(this.f397288g), Integer.valueOf(dd4Var.f397288g)) && oy0.f.a(this.f397289h, dd4Var.f397289h) && oy0.f.a(this.f397290i, dd4Var.f397290i) && oy0.f.a(Integer.valueOf(this.f397291m), Integer.valueOf(dd4Var.f397291m));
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
            aVar.e(2, this.f397285d);
            aVar.e(3, this.f397286e);
            aVar.g(4, 8, this.f397287f);
            aVar.e(5, this.f397288g);
            aVar.g(6, 8, this.f397289h);
            String str = this.f397290i;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.e(8, this.f397291m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397285d) + gl5.a.e(3, this.f397286e) + gl5.a.g(4, 8, this.f397287f) + gl5.a.e(5, this.f397288g) + gl5.a.g(6, 8, this.f397289h);
            String str2 = this.f397290i;
            if (str2 != null) {
                i17 += gl5.a.j(7, str2);
            }
            return i17 + gl5.a.e(8, this.f397291m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f397287f.clear();
            this.f397289h.clear();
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
        dd4 dd4Var = (dd4) objArr[1];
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
                    dd4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                dd4Var.f397285d = aVar3.g(iIntValue);
                return 0;
            case 3:
                dd4Var.f397286e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    cd4 cd4Var = new cd4();
                    if (bArr3 != null && bArr3.length > 0) {
                        cd4Var.parseFrom(bArr3);
                    }
                    dd4Var.f397287f.add(cd4Var);
                }
                return 0;
            case 5:
                dd4Var.f397288g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    fd4 fd4Var = new fd4();
                    if (bArr4 != null && bArr4.length > 0) {
                        fd4Var.parseFrom(bArr4);
                    }
                    dd4Var.f397289h.add(fd4Var);
                }
                return 0;
            case 7:
                dd4Var.f397290i = aVar3.k(iIntValue);
                return 0;
            case 8:
                dd4Var.f397291m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
