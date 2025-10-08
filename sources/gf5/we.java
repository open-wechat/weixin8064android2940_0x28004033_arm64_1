package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class we extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f245817d;

    /* renamed from: e */
    public String f245818e;

    /* renamed from: f */
    public xd f245819f;

    /* renamed from: g */
    public ue f245820g;

    /* renamed from: h */
    public String f245821h;

    /* renamed from: i */
    public final boolean[] f245822i = new boolean[7];

    static {
        new we();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public we parseFrom(byte[] bArr) {
        return (we) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof we)) {
            return false;
        }
        we weVar = (we) fVar;
        return oy0.f.a(this.f245817d, weVar.f245817d) && oy0.f.a(this.f245818e, weVar.f245818e) && oy0.f.a(this.f245819f, weVar.f245819f) && oy0.f.a(this.f245820g, weVar.f245820g) && oy0.f.a(this.f245821h, weVar.f245821h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new we();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f245822i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245817d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f245818e;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            xd xdVar = this.f245819f;
            if (xdVar != null && zArr[4]) {
                aVar.i(4, xdVar.computeSize());
                this.f245819f.writeFields(aVar);
            }
            ue ueVar = this.f245820g;
            if (ueVar != null && zArr[5]) {
                aVar.i(5, ueVar.computeSize());
                this.f245820g.writeFields(aVar);
            }
            String str3 = this.f245821h;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f245817d;
            if (str4 != null && zArr[2]) {
                i17 = 0 + gl5.a.j(2, str4);
            }
            String str5 = this.f245818e;
            if (str5 != null && zArr[3]) {
                i17 += gl5.a.j(3, str5);
            }
            xd xdVar2 = this.f245819f;
            if (xdVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, xdVar2.computeSize());
            }
            ue ueVar2 = this.f245820g;
            if (ueVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, ueVar2.computeSize());
            }
            String str6 = this.f245821h;
            return (str6 == null || !zArr[6]) ? i17 : i17 + gl5.a.j(6, str6);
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
        if (iIntValue == 2) {
            this.f245817d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245818e = aVar3.k(iIntValue);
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
                this.f245819f = xdVar3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue != 6) {
                return -1;
            }
            this.f245821h = aVar3.k(iIntValue);
            zArr[6] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ue ueVar3 = new ue();
            if (bArr2 != null && bArr2.length > 0) {
                ueVar3.parseFrom(bArr2);
            }
            this.f245820g = ueVar3;
        }
        zArr[5] = true;
        return 0;
    }
}
