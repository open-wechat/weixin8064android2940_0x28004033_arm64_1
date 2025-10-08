package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386377d;

    /* renamed from: e, reason: collision with root package name */
    public h f386378e;

    /* renamed from: f, reason: collision with root package name */
    public d f386379f;

    /* renamed from: g, reason: collision with root package name */
    public String f386380g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(Integer.valueOf(this.f386377d), Integer.valueOf(fVar2.f386377d)) && oy0.f.a(this.f386378e, fVar2.f386378e) && oy0.f.a(this.f386379f, fVar2.f386379f) && oy0.f.a(this.f386380g, fVar2.f386380g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386377d);
            h hVar = this.f386378e;
            if (hVar != null) {
                aVar.i(2, hVar.computeSize());
                this.f386378e.writeFields(aVar);
            }
            d dVar = this.f386379f;
            if (dVar != null) {
                aVar.i(3, dVar.computeSize());
                this.f386379f.writeFields(aVar);
            }
            String str = this.f386380g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386377d) + 0;
            h hVar2 = this.f386378e;
            if (hVar2 != null) {
                iE += gl5.a.i(2, hVar2.computeSize());
            }
            d dVar2 = this.f386379f;
            if (dVar2 != null) {
                iE += gl5.a.i(3, dVar2.computeSize());
            }
            String str2 = this.f386380g;
            return str2 != null ? iE + gl5.a.j(4, str2) : iE;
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fVar.f386377d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                h hVar3 = new h();
                if (bArr != null && bArr.length > 0) {
                    hVar3.parseFrom(bArr);
                }
                fVar.f386378e = hVar3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            fVar.f386380g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            d dVar3 = new d();
            if (bArr2 != null && bArr2.length > 0) {
                dVar3.parseFrom(bArr2);
            }
            fVar.f386379f = dVar3;
        }
        return 0;
    }
}
