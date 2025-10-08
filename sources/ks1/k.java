package ks1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public d f293918d;

    /* renamed from: e */
    public e f293919e;

    /* renamed from: f */
    public g f293920f;

    /* renamed from: g */
    public l f293921g;

    /* renamed from: h */
    public b f293922h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.f293918d, kVar.f293918d) && oy0.f.a(this.f293919e, kVar.f293919e) && oy0.f.a(this.f293920f, kVar.f293920f) && oy0.f.a(this.f293921g, kVar.f293921g) && oy0.f.a(this.f293922h, kVar.f293922h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            d dVar = this.f293918d;
            if (dVar != null) {
                aVar.i(1, dVar.computeSize());
                this.f293918d.writeFields(aVar);
            }
            e eVar = this.f293919e;
            if (eVar != null) {
                aVar.i(2, eVar.computeSize());
                this.f293919e.writeFields(aVar);
            }
            g gVar = this.f293920f;
            if (gVar != null) {
                aVar.i(3, gVar.computeSize());
                this.f293920f.writeFields(aVar);
            }
            l lVar = this.f293921g;
            if (lVar != null) {
                aVar.i(4, lVar.computeSize());
                this.f293921g.writeFields(aVar);
            }
            b bVar = this.f293922h;
            if (bVar != null) {
                aVar.i(5, bVar.computeSize());
                this.f293922h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            d dVar2 = this.f293918d;
            int i17 = dVar2 != null ? 0 + gl5.a.i(1, dVar2.computeSize()) : 0;
            e eVar2 = this.f293919e;
            if (eVar2 != null) {
                i17 += gl5.a.i(2, eVar2.computeSize());
            }
            g gVar2 = this.f293920f;
            if (gVar2 != null) {
                i17 += gl5.a.i(3, gVar2.computeSize());
            }
            l lVar2 = this.f293921g;
            if (lVar2 != null) {
                i17 += gl5.a.i(4, lVar2.computeSize());
            }
            b bVar2 = this.f293922h;
            return bVar2 != null ? i17 + gl5.a.i(5, bVar2.computeSize()) : i17;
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
        k kVar = (k) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                d dVar3 = new d();
                if (bArr != null && bArr.length > 0) {
                    dVar3.parseFrom(bArr);
                }
                kVar.f293918d = dVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                e eVar3 = new e();
                if (bArr2 != null && bArr2.length > 0) {
                    eVar3.parseFrom(bArr2);
                }
                kVar.f293919e = eVar3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                g gVar3 = new g();
                if (bArr3 != null && bArr3.length > 0) {
                    gVar3.parseFrom(bArr3);
                }
                kVar.f293920f = gVar3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                l lVar3 = new l();
                if (bArr4 != null && bArr4.length > 0) {
                    lVar3.parseFrom(bArr4);
                }
                kVar.f293921g = lVar3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            b bVar3 = new b();
            if (bArr5 != null && bArr5.length > 0) {
                bVar3.parseFrom(bArr5);
            }
            kVar.f293922h = bVar3;
        }
        return 0;
    }
}
