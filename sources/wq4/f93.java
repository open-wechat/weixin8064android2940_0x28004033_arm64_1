package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f398883d;

    /* renamed from: e, reason: collision with root package name */
    public String f398884e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f398885f;

    /* renamed from: g, reason: collision with root package name */
    public long f398886g;

    /* renamed from: h, reason: collision with root package name */
    public String f398887h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f398888i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f398889m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f93)) {
            return false;
        }
        f93 f93Var = (f93) fVar;
        return oy0.f.a(this.BaseResponse, f93Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f398883d), Long.valueOf(f93Var.f398883d)) && oy0.f.a(this.f398884e, f93Var.f398884e) && oy0.f.a(Boolean.valueOf(this.f398885f), Boolean.valueOf(f93Var.f398885f)) && oy0.f.a(Long.valueOf(this.f398886g), Long.valueOf(f93Var.f398886g)) && oy0.f.a(this.f398887h, f93Var.f398887h) && oy0.f.a(this.f398888i, f93Var.f398888i) && oy0.f.a(this.f398889m, f93Var.f398889m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398888i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.h(2, this.f398883d);
            String str = this.f398884e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f398885f);
            aVar.h(5, this.f398886g);
            String str2 = this.f398887h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList);
            aVar.g(8, 8, this.f398889m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f398883d);
            String str3 = this.f398884e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iA = i17 + gl5.a.a(4, this.f398885f) + gl5.a.h(5, this.f398886g);
            String str4 = this.f398887h;
            if (str4 != null) {
                iA += gl5.a.j(6, str4);
            }
            return iA + gl5.a.g(7, 8, linkedList) + gl5.a.g(8, 8, this.f398889m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f398889m.clear();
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
        f93 f93Var = (f93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    f93Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                f93Var.f398883d = aVar3.i(iIntValue);
                return 0;
            case 3:
                f93Var.f398884e = aVar3.k(iIntValue);
                return 0;
            case 4:
                f93Var.f398885f = aVar3.c(iIntValue);
                return 0;
            case 5:
                f93Var.f398886g = aVar3.i(iIntValue);
                return 0;
            case 6:
                f93Var.f398887h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fr frVar = new fr();
                    if (bArr3 != null && bArr3.length > 0) {
                        frVar.parseFrom(bArr3);
                    }
                    f93Var.f398888i.add(frVar);
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    br brVar = new br();
                    if (bArr4 != null && bArr4.length > 0) {
                        brVar.parseFrom(bArr4);
                    }
                    f93Var.f398889m.add(brVar);
                }
                return 0;
            default:
                return -1;
        }
    }
}
