package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class r4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386721d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386722e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f386723f;

    /* renamed from: g, reason: collision with root package name */
    public String f386724g;

    /* renamed from: h, reason: collision with root package name */
    public String f386725h;

    /* renamed from: i, reason: collision with root package name */
    public String f386726i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) fVar;
        return oy0.f.a(this.f386721d, r4Var.f386721d) && oy0.f.a(this.f386722e, r4Var.f386722e) && oy0.f.a(this.f386723f, r4Var.f386723f) && oy0.f.a(this.f386724g, r4Var.f386724g) && oy0.f.a(this.f386725h, r4Var.f386725h) && oy0.f.a(this.f386726i, r4Var.f386726i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386722e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386721d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f386723f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f386724g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f386725h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f386726i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f386721d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.g(2, 8, linkedList);
            String str7 = this.f386723f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f386724g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            String str9 = this.f386725h;
            if (str9 != null) {
                iJ += gl5.a.j(5, str9);
            }
            String str10 = this.f386726i;
            return str10 != null ? iJ + gl5.a.j(6, str10) : iJ;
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
        r4 r4Var = (r4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r4Var.f386721d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    s4 s4Var = new s4();
                    if (bArr2 != null && bArr2.length > 0) {
                        s4Var.parseFrom(bArr2);
                    }
                    r4Var.f386722e.add(s4Var);
                }
                return 0;
            case 3:
                r4Var.f386723f = aVar3.k(iIntValue);
                return 0;
            case 4:
                r4Var.f386724g = aVar3.k(iIntValue);
                return 0;
            case 5:
                r4Var.f386725h = aVar3.k(iIntValue);
                return 0;
            case 6:
                r4Var.f386726i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
