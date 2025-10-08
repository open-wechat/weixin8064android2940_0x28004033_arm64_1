package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239424d;

    /* renamed from: e, reason: collision with root package name */
    public String f239425e;

    /* renamed from: f, reason: collision with root package name */
    public String f239426f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f239427g;

    /* renamed from: h, reason: collision with root package name */
    public oz f239428h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239429i = new boolean[6];

    static {
        new dx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dx parseFrom(byte[] bArr) {
        return (dx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dx)) {
            return false;
        }
        dx dxVar = (dx) fVar;
        return oy0.f.a(this.f239424d, dxVar.f239424d) && oy0.f.a(this.f239425e, dxVar.f239425e) && oy0.f.a(this.f239426f, dxVar.f239426f) && oy0.f.a(Boolean.valueOf(this.f239427g), Boolean.valueOf(dxVar.f239427g)) && oy0.f.a(this.f239428h, dxVar.f239428h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f239429i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239424d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239425e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239426f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.a(4, this.f239427g);
            }
            oz ozVar = this.f239428h;
            if (ozVar != null && zArr[5]) {
                aVar.i(5, ozVar.computeSize());
                this.f239428h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f239424d;
            if (str4 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f239425e;
            if (str5 != null && zArr[2]) {
                iA += gl5.a.j(2, str5);
            }
            String str6 = this.f239426f;
            if (str6 != null && zArr[3]) {
                iA += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f239427g);
            }
            oz ozVar2 = this.f239428h;
            return (ozVar2 == null || !zArr[5]) ? iA : iA + gl5.a.i(5, ozVar2.computeSize());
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
            this.f239424d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239425e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239426f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239427g = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oz ozVar3 = new oz();
            if (bArr != null && bArr.length > 0) {
                ozVar3.parseFrom(bArr);
            }
            this.f239428h = ozVar3;
        }
        zArr[5] = true;
        return 0;
    }
}
