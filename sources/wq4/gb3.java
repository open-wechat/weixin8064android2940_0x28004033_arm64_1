package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gb3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399751d;

    /* renamed from: e, reason: collision with root package name */
    public int f399752e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f399753f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f399754g;

    /* renamed from: h, reason: collision with root package name */
    public int f399755h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gb3)) {
            return false;
        }
        gb3 gb3Var = (gb3) fVar;
        return oy0.f.a(this.BaseRequest, gb3Var.BaseRequest) && oy0.f.a(this.f399751d, gb3Var.f399751d) && oy0.f.a(Integer.valueOf(this.f399752e), Integer.valueOf(gb3Var.f399752e)) && oy0.f.a(this.f399753f, gb3Var.f399753f) && oy0.f.a(this.f399754g, gb3Var.f399754g) && oy0.f.a(Integer.valueOf(this.f399755h), Integer.valueOf(gb3Var.f399755h));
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
            String str = this.f399751d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f399752e);
            aVar.g(4, 8, this.f399753f);
            String str2 = this.f399754g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f399755h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f399751d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f399752e) + gl5.a.g(4, 8, this.f399753f);
            String str4 = this.f399754g;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            return iE + gl5.a.e(6, this.f399755h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f399753f.clear();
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
        gb3 gb3Var = (gb3) objArr[1];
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
                    gb3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gb3Var.f399751d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gb3Var.f399752e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var.b(bArr3);
                    }
                    gb3Var.f399753f.add(oh5Var);
                }
                return 0;
            case 5:
                gb3Var.f399754g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gb3Var.f399755h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
