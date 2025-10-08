package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f394541d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f394542e;

    /* renamed from: f, reason: collision with root package name */
    public String f394543f;

    /* renamed from: g, reason: collision with root package name */
    public String f394544g;

    /* renamed from: h, reason: collision with root package name */
    public String f394545h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a9)) {
            return false;
        }
        a9 a9Var = (a9) fVar;
        return oy0.f.a(this.f394541d, a9Var.f394541d) && oy0.f.a(this.f394542e, a9Var.f394542e) && oy0.f.a(this.f394543f, a9Var.f394543f) && oy0.f.a(this.f394544g, a9Var.f394544g) && oy0.f.a(this.f394545h, a9Var.f394545h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394541d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f394542e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394543f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f394544g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f394545h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str5 = this.f394542e;
            if (str5 != null) {
                iG += gl5.a.j(2, str5);
            }
            String str6 = this.f394543f;
            if (str6 != null) {
                iG += gl5.a.j(3, str6);
            }
            String str7 = this.f394544g;
            if (str7 != null) {
                iG += gl5.a.j(4, str7);
            }
            String str8 = this.f394545h;
            return str8 != null ? iG + gl5.a.j(5, str8) : iG;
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
        a9 a9Var = (a9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                b9 b9Var = new b9();
                if (bArr2 != null && bArr2.length > 0) {
                    b9Var.parseFrom(bArr2);
                }
                a9Var.f394541d.add(b9Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            a9Var.f394542e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a9Var.f394543f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a9Var.f394544g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        a9Var.f394545h = aVar3.k(iIntValue);
        return 0;
    }
}
