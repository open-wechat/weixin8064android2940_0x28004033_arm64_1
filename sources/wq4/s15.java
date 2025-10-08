package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class s15 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f409507d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f409508e;

    /* renamed from: f, reason: collision with root package name */
    public String f409509f;

    /* renamed from: g, reason: collision with root package name */
    public String f409510g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f409511h;

    /* renamed from: i, reason: collision with root package name */
    public int f409512i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s15)) {
            return false;
        }
        s15 s15Var = (s15) fVar;
        return oy0.f.a(this.f409507d, s15Var.f409507d) && oy0.f.a(this.f409508e, s15Var.f409508e) && oy0.f.a(this.f409509f, s15Var.f409509f) && oy0.f.a(this.f409510g, s15Var.f409510g) && oy0.f.a(Boolean.valueOf(this.f409511h), Boolean.valueOf(s15Var.f409511h)) && oy0.f.a(Integer.valueOf(this.f409512i), Integer.valueOf(s15Var.f409512i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409507d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f409508e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409509f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f409510g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.a(5, this.f409511h);
            aVar.e(6, this.f409512i);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str4 = this.f409508e;
            if (str4 != null) {
                iG += gl5.a.j(2, str4);
            }
            String str5 = this.f409509f;
            if (str5 != null) {
                iG += gl5.a.j(3, str5);
            }
            String str6 = this.f409510g;
            if (str6 != null) {
                iG += gl5.a.j(4, str6);
            }
            return iG + gl5.a.a(5, this.f409511h) + gl5.a.e(6, this.f409512i);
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
        s15 s15Var = (s15) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ol4 ol4Var = new ol4();
                    if (bArr2 != null && bArr2.length > 0) {
                        ol4Var.parseFrom(bArr2);
                    }
                    s15Var.f409507d.add(ol4Var);
                }
                return 0;
            case 2:
                s15Var.f409508e = aVar3.k(iIntValue);
                return 0;
            case 3:
                s15Var.f409509f = aVar3.k(iIntValue);
                return 0;
            case 4:
                s15Var.f409510g = aVar3.k(iIntValue);
                return 0;
            case 5:
                s15Var.f409511h = aVar3.c(iIntValue);
                return 0;
            case 6:
                s15Var.f409512i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
