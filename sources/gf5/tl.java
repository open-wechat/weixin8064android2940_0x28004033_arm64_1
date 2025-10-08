package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244727d;

    /* renamed from: e, reason: collision with root package name */
    public b60 f244728e;

    /* renamed from: f, reason: collision with root package name */
    public y50 f244729f;

    /* renamed from: g, reason: collision with root package name */
    public a60 f244730g;

    /* renamed from: h, reason: collision with root package name */
    public z50 f244731h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f244732i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f244733m = new boolean[7];

    static {
        new tl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tl parseFrom(byte[] bArr) {
        return (tl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tl)) {
            return false;
        }
        tl tlVar = (tl) fVar;
        return oy0.f.a(Integer.valueOf(this.f244727d), Integer.valueOf(tlVar.f244727d)) && oy0.f.a(this.f244728e, tlVar.f244728e) && oy0.f.a(this.f244729f, tlVar.f244729f) && oy0.f.a(this.f244730g, tlVar.f244730g) && oy0.f.a(this.f244731h, tlVar.f244731h) && oy0.f.a(this.f244732i, tlVar.f244732i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244732i;
        boolean[] zArr = this.f244733m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244727d);
            }
            b60 b60Var = this.f244728e;
            if (b60Var != null && zArr[2]) {
                aVar.i(2, b60Var.computeSize());
                this.f244728e.writeFields(aVar);
            }
            y50 y50Var = this.f244729f;
            if (y50Var != null && zArr[3]) {
                aVar.i(3, y50Var.computeSize());
                this.f244729f.writeFields(aVar);
            }
            a60 a60Var = this.f244730g;
            if (a60Var != null && zArr[4]) {
                aVar.i(4, a60Var.computeSize());
                this.f244730g.writeFields(aVar);
            }
            z50 z50Var = this.f244731h;
            if (z50Var != null && zArr[5]) {
                aVar.i(5, z50Var.computeSize());
                this.f244731h.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244727d) : 0;
            b60 b60Var2 = this.f244728e;
            if (b60Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, b60Var2.computeSize());
            }
            y50 y50Var2 = this.f244729f;
            if (y50Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, y50Var2.computeSize());
            }
            a60 a60Var2 = this.f244730g;
            if (a60Var2 != null && zArr[4]) {
                iE += gl5.a.i(4, a60Var2.computeSize());
            }
            z50 z50Var2 = this.f244731h;
            if (z50Var2 != null && zArr[5]) {
                iE += gl5.a.i(5, z50Var2.computeSize());
            }
            return iE + gl5.a.g(6, 8, linkedList);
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
                this.f244727d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    b60 b60Var3 = new b60();
                    if (bArr != null && bArr.length > 0) {
                        b60Var3.parseFrom(bArr);
                    }
                    this.f244728e = b60Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    y50 y50Var3 = new y50();
                    if (bArr2 != null && bArr2.length > 0) {
                        y50Var3.parseFrom(bArr2);
                    }
                    this.f244729f = y50Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    a60 a60Var3 = new a60();
                    if (bArr3 != null && bArr3.length > 0) {
                        a60Var3.parseFrom(bArr3);
                    }
                    this.f244730g = a60Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    z50 z50Var3 = new z50();
                    if (bArr4 != null && bArr4.length > 0) {
                        z50Var3.parseFrom(bArr4);
                    }
                    this.f244731h = z50Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    c60 c60Var = new c60();
                    if (bArr5 != null && bArr5.length > 0) {
                        c60Var.parseFrom(bArr5);
                    }
                    linkedList.add(c60Var);
                }
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
