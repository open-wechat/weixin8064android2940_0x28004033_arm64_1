package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class ku5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403460d;

    /* renamed from: f, reason: collision with root package name */
    public gi0 f403462f;

    /* renamed from: g, reason: collision with root package name */
    public u4 f403463g;

    /* renamed from: i, reason: collision with root package name */
    public int f403465i;

    /* renamed from: m, reason: collision with root package name */
    public String f403466m;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f403461e = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f403464h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ku5)) {
            return false;
        }
        ku5 ku5Var = (ku5) fVar;
        return oy0.f.a(Integer.valueOf(this.f403460d), Integer.valueOf(ku5Var.f403460d)) && oy0.f.a(this.f403461e, ku5Var.f403461e) && oy0.f.a(this.f403462f, ku5Var.f403462f) && oy0.f.a(this.f403463g, ku5Var.f403463g) && oy0.f.a(this.f403464h, ku5Var.f403464h) && oy0.f.a(Integer.valueOf(this.f403465i), Integer.valueOf(ku5Var.f403465i)) && oy0.f.a(this.f403466m, ku5Var.f403466m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403460d);
            aVar.g(2, 8, this.f403461e);
            gi0 gi0Var = this.f403462f;
            if (gi0Var != null) {
                aVar.i(3, gi0Var.computeSize());
                this.f403462f.writeFields(aVar);
            }
            u4 u4Var = this.f403463g;
            if (u4Var != null) {
                aVar.i(4, u4Var.computeSize());
                this.f403463g.writeFields(aVar);
            }
            aVar.g(5, 8, this.f403464h);
            aVar.e(6, this.f403465i);
            String str = this.f403466m;
            if (str != null) {
                aVar.j(7, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403460d) + 0 + gl5.a.g(2, 8, this.f403461e);
            gi0 gi0Var2 = this.f403462f;
            if (gi0Var2 != null) {
                iE += gl5.a.i(3, gi0Var2.computeSize());
            }
            u4 u4Var2 = this.f403463g;
            if (u4Var2 != null) {
                iE += gl5.a.i(4, u4Var2.computeSize());
            }
            int iG = iE + gl5.a.g(5, 8, this.f403464h) + gl5.a.e(6, this.f403465i);
            String str2 = this.f403466m;
            return str2 != null ? iG + gl5.a.j(7, str2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f403461e.clear();
            this.f403464h.clear();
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
        ku5 ku5Var = (ku5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ku5Var.f403460d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    p15 p15Var = new p15();
                    if (bArr2 != null && bArr2.length > 0) {
                        p15Var.parseFrom(bArr2);
                    }
                    ku5Var.f403461e.add(p15Var);
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    gi0 gi0Var3 = new gi0();
                    if (bArr3 != null && bArr3.length > 0) {
                        gi0Var3.parseFrom(bArr3);
                    }
                    ku5Var.f403462f = gi0Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    u4 u4Var3 = new u4();
                    if (bArr4 != null && bArr4.length > 0) {
                        u4Var3.parseFrom(bArr4);
                    }
                    ku5Var.f403463g = u4Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    d85 d85Var = new d85();
                    if (bArr5 != null && bArr5.length > 0) {
                        d85Var.parseFrom(bArr5);
                    }
                    ku5Var.f403464h.add(d85Var);
                }
                return 0;
            case 6:
                ku5Var.f403465i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ku5Var.f403466m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
