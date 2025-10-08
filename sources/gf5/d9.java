package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class d9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xd f239253d;

    /* renamed from: f, reason: collision with root package name */
    public xd f239255f;

    /* renamed from: g, reason: collision with root package name */
    public String f239256g;

    /* renamed from: h, reason: collision with root package name */
    public String f239257h;

    /* renamed from: i, reason: collision with root package name */
    public xd f239258i;

    /* renamed from: m, reason: collision with root package name */
    public String f239259m;

    /* renamed from: n, reason: collision with root package name */
    public xd f239260n;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f239254e = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f239261o = new boolean[9];

    static {
        new d9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d9 parseFrom(byte[] bArr) {
        return (d9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d9)) {
            return false;
        }
        d9 d9Var = (d9) fVar;
        return oy0.f.a(this.f239253d, d9Var.f239253d) && oy0.f.a(this.f239254e, d9Var.f239254e) && oy0.f.a(this.f239255f, d9Var.f239255f) && oy0.f.a(this.f239256g, d9Var.f239256g) && oy0.f.a(this.f239257h, d9Var.f239257h) && oy0.f.a(this.f239258i, d9Var.f239258i) && oy0.f.a(this.f239259m, d9Var.f239259m) && oy0.f.a(this.f239260n, d9Var.f239260n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239254e;
        int i17 = 0;
        boolean[] zArr = this.f239261o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xd xdVar = this.f239253d;
            if (xdVar != null && zArr[1]) {
                aVar.i(1, xdVar.computeSize());
                this.f239253d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            xd xdVar2 = this.f239255f;
            if (xdVar2 != null && zArr[3]) {
                aVar.i(3, xdVar2.computeSize());
                this.f239255f.writeFields(aVar);
            }
            String str = this.f239256g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f239257h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            xd xdVar3 = this.f239258i;
            if (xdVar3 != null && zArr[6]) {
                aVar.i(6, xdVar3.computeSize());
                this.f239258i.writeFields(aVar);
            }
            String str3 = this.f239259m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            xd xdVar4 = this.f239260n;
            if (xdVar4 != null && zArr[8]) {
                aVar.i(8, xdVar4.computeSize());
                this.f239260n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            xd xdVar5 = this.f239253d;
            if (xdVar5 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, xdVar5.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            xd xdVar6 = this.f239255f;
            if (xdVar6 != null && zArr[3]) {
                iG += gl5.a.i(3, xdVar6.computeSize());
            }
            String str4 = this.f239256g;
            if (str4 != null && zArr[4]) {
                iG += gl5.a.j(4, str4);
            }
            String str5 = this.f239257h;
            if (str5 != null && zArr[5]) {
                iG += gl5.a.j(5, str5);
            }
            xd xdVar7 = this.f239258i;
            if (xdVar7 != null && zArr[6]) {
                iG += gl5.a.i(6, xdVar7.computeSize());
            }
            String str6 = this.f239259m;
            if (str6 != null && zArr[7]) {
                iG += gl5.a.j(7, str6);
            }
            xd xdVar8 = this.f239260n;
            return (xdVar8 == null || !zArr[8]) ? iG : iG + gl5.a.i(8, xdVar8.computeSize());
        }
        if (i16 == 2) {
            linkedList.clear();
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    xd xdVar9 = new xd();
                    if (bArr != null && bArr.length > 0) {
                        xdVar9.parseFrom(bArr);
                    }
                    this.f239253d = xdVar9;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    y8 y8Var = new y8();
                    if (bArr2 != null && bArr2.length > 0) {
                        y8Var.parseFrom(bArr2);
                    }
                    linkedList.add(y8Var);
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    xd xdVar10 = new xd();
                    if (bArr3 != null && bArr3.length > 0) {
                        xdVar10.parseFrom(bArr3);
                    }
                    this.f239255f = xdVar10;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f239256g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239257h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    xd xdVar11 = new xd();
                    if (bArr4 != null && bArr4.length > 0) {
                        xdVar11.parseFrom(bArr4);
                    }
                    this.f239258i = xdVar11;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f239259m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    xd xdVar12 = new xd();
                    if (bArr5 != null && bArr5.length > 0) {
                        xdVar12.parseFrom(bArr5);
                    }
                    this.f239260n = xdVar12;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
