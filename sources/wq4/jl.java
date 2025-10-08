package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jl extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f402497d;

    /* renamed from: e */
    public final LinkedList f402498e = new LinkedList();

    /* renamed from: f */
    public int f402499f;

    /* renamed from: g */
    public String f402500g;

    /* renamed from: h */
    public String f402501h;

    /* renamed from: i */
    public String f402502i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jl)) {
            return false;
        }
        jl jlVar = (jl) fVar;
        return oy0.f.a(this.f402497d, jlVar.f402497d) && oy0.f.a(this.f402498e, jlVar.f402498e) && oy0.f.a(Integer.valueOf(this.f402499f), Integer.valueOf(jlVar.f402499f)) && oy0.f.a(this.f402500g, jlVar.f402500g) && oy0.f.a(this.f402501h, jlVar.f402501h) && oy0.f.a(this.f402502i, jlVar.f402502i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402498e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402497d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f402499f);
            String str2 = this.f402500g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f402501h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f402502i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f402497d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f402499f);
            String str6 = this.f402500g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            String str7 = this.f402501h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            String str8 = this.f402502i;
            return str8 != null ? iJ + gl5.a.j(6, str8) : iJ;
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
        jl jlVar = (jl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jlVar.f402497d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    rj rjVar = new rj();
                    if (bArr2 != null && bArr2.length > 0) {
                        rjVar.parseFrom(bArr2);
                    }
                    jlVar.f402498e.add(rjVar);
                }
                return 0;
            case 3:
                jlVar.f402499f = aVar3.g(iIntValue);
                return 0;
            case 4:
                jlVar.f402500g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jlVar.f402501h = aVar3.k(iIntValue);
                return 0;
            case 6:
                jlVar.f402502i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
