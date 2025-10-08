package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class eh6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398210d;

    /* renamed from: e, reason: collision with root package name */
    public int f398211e;

    /* renamed from: f, reason: collision with root package name */
    public String f398212f;

    /* renamed from: g, reason: collision with root package name */
    public int f398213g;

    /* renamed from: i, reason: collision with root package name */
    public int f398215i;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f398214h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f398216m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eh6)) {
            return false;
        }
        eh6 eh6Var = (eh6) fVar;
        return oy0.f.a(this.BaseRequest, eh6Var.BaseRequest) && oy0.f.a(this.f398210d, eh6Var.f398210d) && oy0.f.a(Integer.valueOf(this.f398211e), Integer.valueOf(eh6Var.f398211e)) && oy0.f.a(this.f398212f, eh6Var.f398212f) && oy0.f.a(Integer.valueOf(this.f398213g), Integer.valueOf(eh6Var.f398213g)) && oy0.f.a(this.f398214h, eh6Var.f398214h) && oy0.f.a(Integer.valueOf(this.f398215i), Integer.valueOf(eh6Var.f398215i)) && oy0.f.a(this.f398216m, eh6Var.f398216m);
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
            String str = this.f398210d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f398211e);
            String str2 = this.f398212f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f398213g);
            aVar.g(6, 8, this.f398214h);
            aVar.e(7, this.f398215i);
            aVar.g(8, 8, this.f398216m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f398210d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f398211e);
            String str4 = this.f398212f;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            return iE + gl5.a.e(5, this.f398213g) + gl5.a.g(6, 8, this.f398214h) + gl5.a.e(7, this.f398215i) + gl5.a.g(8, 8, this.f398216m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f398214h.clear();
            this.f398216m.clear();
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
        eh6 eh6Var = (eh6) objArr[1];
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
                    eh6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                eh6Var.f398210d = aVar3.k(iIntValue);
                return 0;
            case 3:
                eh6Var.f398211e = aVar3.g(iIntValue);
                return 0;
            case 4:
                eh6Var.f398212f = aVar3.k(iIntValue);
                return 0;
            case 5:
                eh6Var.f398213g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fc4 fc4Var = new fc4();
                    if (bArr3 != null && bArr3.length > 0) {
                        fc4Var.parseFrom(bArr3);
                    }
                    eh6Var.f398214h.add(fc4Var);
                }
                return 0;
            case 7:
                eh6Var.f398215i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    j34 j34Var = new j34();
                    if (bArr4 != null && bArr4.length > 0) {
                        j34Var.parseFrom(bArr4);
                    }
                    eh6Var.f398216m.add(j34Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
