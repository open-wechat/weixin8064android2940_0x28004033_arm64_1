package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class uk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public n7 f245068d;

    /* renamed from: f, reason: collision with root package name */
    public String f245070f;

    /* renamed from: g, reason: collision with root package name */
    public int f245071g;

    /* renamed from: h, reason: collision with root package name */
    public String f245072h;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f245069e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f245073i = new boolean[6];

    static {
        new uk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public uk parseFrom(byte[] bArr) {
        return (uk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uk)) {
            return false;
        }
        uk ukVar = (uk) fVar;
        return oy0.f.a(this.f245068d, ukVar.f245068d) && oy0.f.a(this.f245069e, ukVar.f245069e) && oy0.f.a(this.f245070f, ukVar.f245070f) && oy0.f.a(Integer.valueOf(this.f245071g), Integer.valueOf(ukVar.f245071g)) && oy0.f.a(this.f245072h, ukVar.f245072h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245069e;
        boolean[] zArr = this.f245073i;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            n7 n7Var = this.f245068d;
            if (n7Var != null && zArr[1]) {
                aVar.i(1, n7Var.computeSize());
                this.f245068d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f245070f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245071g);
            }
            String str2 = this.f245072h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            n7 n7Var2 = this.f245068d;
            if (n7Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, n7Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            String str3 = this.f245070f;
            if (str3 != null && zArr[3]) {
                iG += gl5.a.j(3, str3);
            }
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f245071g);
            }
            String str4 = this.f245072h;
            return (str4 == null || !zArr[5]) ? iG : iG + gl5.a.j(5, str4);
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                n7 n7Var3 = new n7();
                if (bArr != null && bArr.length > 0) {
                    n7Var3.parseFrom(bArr);
                }
                this.f245068d = n7Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f245070f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f245071g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f245072h = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            n7 n7Var4 = new n7();
            if (bArr2 != null && bArr2.length > 0) {
                n7Var4.parseFrom(bArr2);
            }
            linkedList.add(n7Var4);
        }
        zArr[2] = true;
        return 0;
    }
}
