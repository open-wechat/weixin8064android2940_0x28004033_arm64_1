package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h f386322d;

    /* renamed from: e, reason: collision with root package name */
    public String f386323e;

    /* renamed from: f, reason: collision with root package name */
    public String f386324f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(this.f386322d, dVar.f386322d) && oy0.f.a(this.f386323e, dVar.f386323e) && oy0.f.a(this.f386324f, dVar.f386324f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h hVar = this.f386322d;
            if (hVar != null) {
                aVar.i(1, hVar.computeSize());
                this.f386322d.writeFields(aVar);
            }
            String str = this.f386323e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386324f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            h hVar2 = this.f386322d;
            int i17 = hVar2 != null ? 0 + gl5.a.i(1, hVar2.computeSize()) : 0;
            String str3 = this.f386323e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f386324f;
            return str4 != null ? i17 + gl5.a.j(3, str4) : i17;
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
        d dVar = (d) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                dVar.f386323e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            dVar.f386324f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            h hVar3 = new h();
            if (bArr != null && bArr.length > 0) {
                hVar3.parseFrom(bArr);
            }
            dVar.f386322d = hVar3;
        }
        return 0;
    }
}
