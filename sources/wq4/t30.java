package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410432d;

    /* renamed from: e, reason: collision with root package name */
    public String f410433e;

    /* renamed from: f, reason: collision with root package name */
    public long f410434f;

    /* renamed from: g, reason: collision with root package name */
    public int f410435g;

    /* renamed from: h, reason: collision with root package name */
    public int f410436h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f410437i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t30)) {
            return false;
        }
        t30 t30Var = (t30) fVar;
        return oy0.f.a(this.f410432d, t30Var.f410432d) && oy0.f.a(this.f410433e, t30Var.f410433e) && oy0.f.a(Long.valueOf(this.f410434f), Long.valueOf(t30Var.f410434f)) && oy0.f.a(Integer.valueOf(this.f410435g), Integer.valueOf(t30Var.f410435g)) && oy0.f.a(Integer.valueOf(this.f410436h), Integer.valueOf(t30Var.f410436h)) && oy0.f.a(this.f410437i, t30Var.f410437i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410437i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410432d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410433e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f410434f);
            aVar.e(4, this.f410435g);
            aVar.e(5, this.f410436h);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f410432d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f410433e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.h(3, this.f410434f) + gl5.a.e(4, this.f410435g) + gl5.a.e(5, this.f410436h) + gl5.a.g(6, 8, linkedList);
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
        t30 t30Var = (t30) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                t30Var.f410432d = aVar3.k(iIntValue);
                return 0;
            case 2:
                t30Var.f410433e = aVar3.k(iIntValue);
                return 0;
            case 3:
                t30Var.f410434f = aVar3.i(iIntValue);
                return 0;
            case 4:
                t30Var.f410435g = aVar3.g(iIntValue);
                return 0;
            case 5:
                t30Var.f410436h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    v30 v30Var = new v30();
                    if (bArr2 != null && bArr2.length > 0) {
                        v30Var.parseFrom(bArr2);
                    }
                    t30Var.f410437i.add(v30Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
