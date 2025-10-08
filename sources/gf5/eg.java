package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class eg extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239659d;

    /* renamed from: e, reason: collision with root package name */
    public fg f239660e;

    /* renamed from: f, reason: collision with root package name */
    public fg f239661f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239662g = new boolean[4];

    static {
        new eg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public eg parseFrom(byte[] bArr) {
        return (eg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eg)) {
            return false;
        }
        eg egVar = (eg) fVar;
        return oy0.f.a(this.f239659d, egVar.f239659d) && oy0.f.a(this.f239660e, egVar.f239660e) && oy0.f.a(this.f239661f, egVar.f239661f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new eg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239662g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239659d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            fg fgVar = this.f239660e;
            if (fgVar != null && zArr[2]) {
                aVar.i(2, fgVar.computeSize());
                this.f239660e.writeFields(aVar);
            }
            fg fgVar2 = this.f239661f;
            if (fgVar2 != null && zArr[3]) {
                aVar.i(3, fgVar2.computeSize());
                this.f239661f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f239659d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            fg fgVar3 = this.f239660e;
            if (fgVar3 != null && zArr[2]) {
                i17 += gl5.a.i(2, fgVar3.computeSize());
            }
            fg fgVar4 = this.f239661f;
            return (fgVar4 == null || !zArr[3]) ? i17 : i17 + gl5.a.i(3, fgVar4.computeSize());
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
            this.f239659d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                fg fgVar5 = new fg();
                if (bArr != null && bArr.length > 0) {
                    fgVar5.parseFrom(bArr);
                }
                this.f239660e = fgVar5;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            fg fgVar6 = new fg();
            if (bArr2 != null && bArr2.length > 0) {
                fgVar6.parseFrom(bArr2);
            }
            this.f239661f = fgVar6;
        }
        zArr[3] = true;
        return 0;
    }
}
