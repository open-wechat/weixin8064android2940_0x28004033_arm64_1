package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class k7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241548d;

    /* renamed from: e, reason: collision with root package name */
    public u8 f241549e;

    /* renamed from: f, reason: collision with root package name */
    public String f241550f;

    /* renamed from: g, reason: collision with root package name */
    public u8 f241551g;

    /* renamed from: h, reason: collision with root package name */
    public u8 f241552h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f241553i = new boolean[6];

    static {
        new k7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k7 parseFrom(byte[] bArr) {
        return (k7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k7)) {
            return false;
        }
        k7 k7Var = (k7) fVar;
        return oy0.f.a(this.f241548d, k7Var.f241548d) && oy0.f.a(this.f241549e, k7Var.f241549e) && oy0.f.a(this.f241550f, k7Var.f241550f) && oy0.f.a(this.f241551g, k7Var.f241551g) && oy0.f.a(this.f241552h, k7Var.f241552h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f241553i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241548d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            u8 u8Var = this.f241549e;
            if (u8Var != null && zArr[2]) {
                aVar.i(2, u8Var.computeSize());
                this.f241549e.writeFields(aVar);
            }
            String str2 = this.f241550f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            u8 u8Var2 = this.f241551g;
            if (u8Var2 != null && zArr[4]) {
                aVar.i(4, u8Var2.computeSize());
                this.f241551g.writeFields(aVar);
            }
            u8 u8Var3 = this.f241552h;
            if (u8Var3 != null && zArr[5]) {
                aVar.i(5, u8Var3.computeSize());
                this.f241552h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f241548d;
            if (str3 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str3);
            }
            u8 u8Var4 = this.f241549e;
            if (u8Var4 != null && zArr[2]) {
                i17 += gl5.a.i(2, u8Var4.computeSize());
            }
            String str4 = this.f241550f;
            if (str4 != null && zArr[3]) {
                i17 += gl5.a.j(3, str4);
            }
            u8 u8Var5 = this.f241551g;
            if (u8Var5 != null && zArr[4]) {
                i17 += gl5.a.i(4, u8Var5.computeSize());
            }
            u8 u8Var6 = this.f241552h;
            return (u8Var6 == null || !zArr[5]) ? i17 : i17 + gl5.a.i(5, u8Var6.computeSize());
        }
        if (i16 == 2) {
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
            this.f241548d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                u8 u8Var7 = new u8();
                if (bArr != null && bArr.length > 0) {
                    u8Var7.parseFrom(bArr);
                }
                this.f241549e = u8Var7;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241550f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                u8 u8Var8 = new u8();
                if (bArr2 != null && bArr2.length > 0) {
                    u8Var8.parseFrom(bArr2);
                }
                this.f241551g = u8Var8;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            u8 u8Var9 = new u8();
            if (bArr3 != null && bArr3.length > 0) {
                u8Var9.parseFrom(bArr3);
            }
            this.f241552h = u8Var9;
        }
        zArr[5] = true;
        return 0;
    }
}
