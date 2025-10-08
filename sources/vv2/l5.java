package vv2;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f386596d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public n5 f386597e;

    /* renamed from: f, reason: collision with root package name */
    public String f386598f;

    /* renamed from: g, reason: collision with root package name */
    public String f386599g;

    /* renamed from: h, reason: collision with root package name */
    public i3 f386600h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l5)) {
            return false;
        }
        l5 l5Var = (l5) fVar;
        return oy0.f.a(this.f386596d, l5Var.f386596d) && oy0.f.a(this.f386597e, l5Var.f386597e) && oy0.f.a(this.f386598f, l5Var.f386598f) && oy0.f.a(this.f386599g, l5Var.f386599g) && oy0.f.a(this.f386600h, l5Var.f386600h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386596d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            n5 n5Var = this.f386597e;
            if (n5Var != null) {
                aVar.i(2, n5Var.computeSize());
                this.f386597e.writeFields(aVar);
            }
            String str = this.f386598f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f386599g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            i3 i3Var = this.f386600h;
            if (i3Var != null) {
                aVar.i(5, i3Var.computeSize());
                this.f386600h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            n5 n5Var2 = this.f386597e;
            if (n5Var2 != null) {
                iG += gl5.a.i(2, n5Var2.computeSize());
            }
            String str3 = this.f386598f;
            if (str3 != null) {
                iG += gl5.a.j(3, str3);
            }
            String str4 = this.f386599g;
            if (str4 != null) {
                iG += gl5.a.j(4, str4);
            }
            i3 i3Var2 = this.f386600h;
            return i3Var2 != null ? iG + gl5.a.i(5, i3Var2.computeSize()) : iG;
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
        l5 l5Var = (l5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                r5 r5Var = new r5();
                if (bArr2 != null && bArr2.length > 0) {
                    r5Var.parseFrom(bArr2);
                }
                l5Var.f386596d.add(r5Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                n5 n5Var3 = new n5();
                if (bArr3 != null && bArr3.length > 0) {
                    n5Var3.parseFrom(bArr3);
                }
                l5Var.f386597e = n5Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            l5Var.f386598f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            l5Var.f386599g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            i3 i3Var3 = new i3();
            if (bArr4 != null && bArr4.length > 0) {
                i3Var3.parseFrom(bArr4);
            }
            l5Var.f386600h = i3Var3;
        }
        return 0;
    }
}
