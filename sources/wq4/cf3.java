package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class cf3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f396357d;

    /* renamed from: e, reason: collision with root package name */
    public int f396358e;

    /* renamed from: f, reason: collision with root package name */
    public int f396359f;

    /* renamed from: g, reason: collision with root package name */
    public String f396360g;

    /* renamed from: h, reason: collision with root package name */
    public int f396361h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f396362i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cf3)) {
            return false;
        }
        cf3 cf3Var = (cf3) fVar;
        return oy0.f.a(this.BaseRequest, cf3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f396357d), Integer.valueOf(cf3Var.f396357d)) && oy0.f.a(Integer.valueOf(this.f396358e), Integer.valueOf(cf3Var.f396358e)) && oy0.f.a(Integer.valueOf(this.f396359f), Integer.valueOf(cf3Var.f396359f)) && oy0.f.a(this.f396360g, cf3Var.f396360g) && oy0.f.a(Integer.valueOf(this.f396361h), Integer.valueOf(cf3Var.f396361h)) && oy0.f.a(this.f396362i, cf3Var.f396362i);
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
            aVar.e(2, this.f396357d);
            aVar.e(3, this.f396358e);
            aVar.e(4, this.f396359f);
            String str = this.f396360g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f396361h);
            aVar.g(7, 8, this.f396362i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f396357d) + gl5.a.e(3, this.f396358e) + gl5.a.e(4, this.f396359f);
            String str2 = this.f396360g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            return i17 + gl5.a.e(6, this.f396361h) + gl5.a.g(7, 8, this.f396362i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396362i.clear();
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
        cf3 cf3Var = (cf3) objArr[1];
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
                    cf3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                cf3Var.f396357d = aVar3.g(iIntValue);
                return 0;
            case 3:
                cf3Var.f396358e = aVar3.g(iIntValue);
                return 0;
            case 4:
                cf3Var.f396359f = aVar3.g(iIntValue);
                return 0;
            case 5:
                cf3Var.f396360g = aVar3.k(iIntValue);
                return 0;
            case 6:
                cf3Var.f396361h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var.b(bArr3);
                    }
                    cf3Var.f396362i.add(oh5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
