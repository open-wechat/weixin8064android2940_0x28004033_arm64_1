package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ve extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f245483d;

    /* renamed from: e */
    public String f245484e;

    /* renamed from: f */
    public xd f245485f;

    /* renamed from: g */
    public final LinkedList f245486g = new LinkedList();

    /* renamed from: h */
    public final boolean[] f245487h = new boolean[6];

    static {
        new ve();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ve parseFrom(byte[] bArr) {
        return (ve) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ve)) {
            return false;
        }
        ve veVar = (ve) fVar;
        return oy0.f.a(this.f245483d, veVar.f245483d) && oy0.f.a(this.f245484e, veVar.f245484e) && oy0.f.a(this.f245485f, veVar.f245485f) && oy0.f.a(this.f245486g, veVar.f245486g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ve();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245486g;
        boolean[] zArr = this.f245487h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245483d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f245484e;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            xd xdVar = this.f245485f;
            if (xdVar != null && zArr[4]) {
                aVar.i(4, xdVar.computeSize());
                this.f245485f.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f245483d;
            if (str3 != null && zArr[2]) {
                i17 = 0 + gl5.a.j(2, str3);
            }
            String str4 = this.f245484e;
            if (str4 != null && zArr[3]) {
                i17 += gl5.a.j(3, str4);
            }
            xd xdVar2 = this.f245485f;
            if (xdVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, xdVar2.computeSize());
            }
            return i17 + gl5.a.g(5, 8, linkedList);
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
        if (iIntValue == 2) {
            this.f245483d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245484e = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                xd xdVar3 = new xd();
                if (bArr != null && bArr.length > 0) {
                    xdVar3.parseFrom(bArr);
                }
                this.f245485f = xdVar3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ue ueVar = new ue();
            if (bArr2 != null && bArr2.length > 0) {
                ueVar.parseFrom(bArr2);
            }
            linkedList.add(ueVar);
        }
        zArr[5] = true;
        return 0;
    }
}
