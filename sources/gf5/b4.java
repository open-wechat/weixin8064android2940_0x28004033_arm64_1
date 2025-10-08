package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238474d;

    /* renamed from: e, reason: collision with root package name */
    public u8 f238475e;

    /* renamed from: f, reason: collision with root package name */
    public int f238476f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238477g = new boolean[4];

    static {
        new b4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b4 parseFrom(byte[] bArr) {
        return (b4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b4)) {
            return false;
        }
        b4 b4Var = (b4) fVar;
        return oy0.f.a(this.f238474d, b4Var.f238474d) && oy0.f.a(this.f238475e, b4Var.f238475e) && oy0.f.a(Integer.valueOf(this.f238476f), Integer.valueOf(b4Var.f238476f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238477g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238474d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            u8 u8Var = this.f238475e;
            if (u8Var != null && zArr[2]) {
                aVar.i(2, u8Var.computeSize());
                this.f238475e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238476f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f238474d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            u8 u8Var2 = this.f238475e;
            if (u8Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, u8Var2.computeSize());
            }
            return zArr[3] ? i17 + gl5.a.e(3, this.f238476f) : i17;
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
            this.f238474d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f238476f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            u8 u8Var3 = new u8();
            if (bArr != null && bArr.length > 0) {
                u8Var3.parseFrom(bArr);
            }
            this.f238475e = u8Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
