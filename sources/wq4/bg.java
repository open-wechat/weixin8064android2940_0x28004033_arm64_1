package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class bg extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f395532d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f395533e;

    /* renamed from: f, reason: collision with root package name */
    public int f395534f;

    /* renamed from: g, reason: collision with root package name */
    public b17 f395535g;

    /* renamed from: h, reason: collision with root package name */
    public String f395536h;

    /* renamed from: i, reason: collision with root package name */
    public String f395537i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bg)) {
            return false;
        }
        bg bgVar = (bg) fVar;
        return oy0.f.a(this.BaseRequest, bgVar.BaseRequest) && oy0.f.a(this.f395532d, bgVar.f395532d) && oy0.f.a(Integer.valueOf(this.f395533e), Integer.valueOf(bgVar.f395533e)) && oy0.f.a(Integer.valueOf(this.f395534f), Integer.valueOf(bgVar.f395534f)) && oy0.f.a(this.f395535g, bgVar.f395535g) && oy0.f.a(this.f395536h, bgVar.f395536h) && oy0.f.a(this.f395537i, bgVar.f395537i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395532d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f395533e);
            aVar.e(4, this.f395534f);
            b17 b17Var = this.f395535g;
            if (b17Var != null) {
                aVar.i(5, b17Var.computeSize());
                this.f395535g.writeFields(aVar);
            }
            String str = this.f395536h;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f395537i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f395533e) + gl5.a.e(4, this.f395534f);
            b17 b17Var2 = this.f395535g;
            if (b17Var2 != null) {
                i17 += gl5.a.i(5, b17Var2.computeSize());
            }
            String str3 = this.f395536h;
            if (str3 != null) {
                i17 += gl5.a.j(6, str3);
            }
            String str4 = this.f395537i;
            return str4 != null ? i17 + gl5.a.j(7, str4) : i17;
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
        bg bgVar = (bg) objArr[1];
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
                    bgVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    w07 w07Var = new w07();
                    if (bArr3 != null && bArr3.length > 0) {
                        w07Var.parseFrom(bArr3);
                    }
                    bgVar.f395532d.add(w07Var);
                }
                return 0;
            case 3:
                bgVar.f395533e = aVar3.g(iIntValue);
                return 0;
            case 4:
                bgVar.f395534f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    b17 b17Var3 = new b17();
                    if (bArr4 != null && bArr4.length > 0) {
                        b17Var3.parseFrom(bArr4);
                    }
                    bgVar.f395535g = b17Var3;
                }
                return 0;
            case 6:
                bgVar.f395536h = aVar3.k(iIntValue);
                return 0;
            case 7:
                bgVar.f395537i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
