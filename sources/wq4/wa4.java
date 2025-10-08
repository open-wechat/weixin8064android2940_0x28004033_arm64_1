package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class wa4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413238d;

    /* renamed from: e, reason: collision with root package name */
    public String f413239e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f413240f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f413241g;

    /* renamed from: h, reason: collision with root package name */
    public String f413242h;

    /* renamed from: i, reason: collision with root package name */
    public ta4 f413243i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wa4)) {
            return false;
        }
        wa4 wa4Var = (wa4) fVar;
        return oy0.f.a(this.f413238d, wa4Var.f413238d) && oy0.f.a(this.f413239e, wa4Var.f413239e) && oy0.f.a(this.f413240f, wa4Var.f413240f) && oy0.f.a(this.f413241g, wa4Var.f413241g) && oy0.f.a(this.f413242h, wa4Var.f413242h) && oy0.f.a(this.f413243i, wa4Var.f413243i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413240f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413238d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413239e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            String str3 = this.f413241g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f413242h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            ta4 ta4Var = this.f413243i;
            if (ta4Var != null) {
                aVar.i(6, ta4Var.computeSize());
                this.f413243i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f413238d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f413239e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList);
            String str7 = this.f413241g;
            if (str7 != null) {
                iG += gl5.a.j(4, str7);
            }
            String str8 = this.f413242h;
            if (str8 != null) {
                iG += gl5.a.j(5, str8);
            }
            ta4 ta4Var2 = this.f413243i;
            return ta4Var2 != null ? iG + gl5.a.i(6, ta4Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        wa4 wa4Var = (wa4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wa4Var.f413238d = aVar3.k(iIntValue);
                return 0;
            case 2:
                wa4Var.f413239e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    o00 o00Var = new o00();
                    if (bArr2 != null && bArr2.length > 0) {
                        o00Var.parseFrom(bArr2);
                    }
                    wa4Var.f413240f.add(o00Var);
                }
                return 0;
            case 4:
                wa4Var.f413241g = aVar3.k(iIntValue);
                return 0;
            case 5:
                wa4Var.f413242h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ta4 ta4Var3 = new ta4();
                    if (bArr3 != null && bArr3.length > 0) {
                        ta4Var3.parseFrom(bArr3);
                    }
                    wa4Var.f413243i = ta4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
