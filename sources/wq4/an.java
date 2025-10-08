package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class an extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public LinkedList f394907d = new LinkedList();

    /* renamed from: e */
    public LinkedList f394908e = new LinkedList();

    /* renamed from: f */
    public String f394909f;

    /* renamed from: g */
    public String f394910g;

    /* renamed from: h */
    public String f394911h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof an)) {
            return false;
        }
        an anVar = (an) fVar;
        return oy0.f.a(this.f394907d, anVar.f394907d) && oy0.f.a(this.f394908e, anVar.f394908e) && oy0.f.a(this.f394909f, anVar.f394909f) && oy0.f.a(this.f394910g, anVar.f394910g) && oy0.f.a(this.f394911h, anVar.f394911h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f394907d);
            aVar.g(2, 8, this.f394908e);
            String str = this.f394909f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f394910g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f394911h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f394907d) + 0 + gl5.a.g(2, 8, this.f394908e);
            String str4 = this.f394909f;
            if (str4 != null) {
                iG += gl5.a.j(3, str4);
            }
            String str5 = this.f394910g;
            if (str5 != null) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.f394911h;
            return str6 != null ? iG + gl5.a.j(5, str6) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f394907d.clear();
            this.f394908e.clear();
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
        an anVar = (an) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                nm0 nm0Var = new nm0();
                if (bArr2 != null && bArr2.length > 0) {
                    nm0Var.parseFrom(bArr2);
                }
                anVar.f394907d.add(nm0Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                anVar.f394909f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                anVar.f394910g = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            anVar.f394911h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            mm0 mm0Var = new mm0();
            if (bArr3 != null && bArr3.length > 0) {
                mm0Var.parseFrom(bArr3);
            }
            anVar.f394908e.add(mm0Var);
        }
        return 0;
    }
}
