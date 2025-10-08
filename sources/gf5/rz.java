package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rz extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f244112d;

    /* renamed from: e */
    public String f244113e;

    /* renamed from: f */
    public jx f244114f;

    /* renamed from: g */
    public oz f244115g;

    /* renamed from: h */
    public final boolean[] f244116h = new boolean[5];

    static {
        new rz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public rz parseFrom(byte[] bArr) {
        return (rz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rz)) {
            return false;
        }
        rz rzVar = (rz) fVar;
        return oy0.f.a(this.f244112d, rzVar.f244112d) && oy0.f.a(this.f244113e, rzVar.f244113e) && oy0.f.a(this.f244114f, rzVar.f244114f) && oy0.f.a(this.f244115g, rzVar.f244115g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244116h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244112d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244113e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            jx jxVar = this.f244114f;
            if (jxVar != null && zArr[3]) {
                aVar.i(3, jxVar.computeSize());
                this.f244114f.writeFields(aVar);
            }
            oz ozVar = this.f244115g;
            if (ozVar != null && zArr[4]) {
                aVar.i(4, ozVar.computeSize());
                this.f244115g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244112d;
            if (str3 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f244113e;
            if (str4 != null && zArr[2]) {
                i17 += gl5.a.j(2, str4);
            }
            jx jxVar2 = this.f244114f;
            if (jxVar2 != null && zArr[3]) {
                i17 += gl5.a.i(3, jxVar2.computeSize());
            }
            oz ozVar2 = this.f244115g;
            return (ozVar2 == null || !zArr[4]) ? i17 : i17 + gl5.a.i(4, ozVar2.computeSize());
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
            this.f244112d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244113e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jx jxVar3 = new jx();
                if (bArr != null && bArr.length > 0) {
                    jxVar3.parseFrom(bArr);
                }
                this.f244114f = jxVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            oz ozVar3 = new oz();
            if (bArr2 != null && bArr2.length > 0) {
                ozVar3.parseFrom(bArr2);
            }
            this.f244115g = ozVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
