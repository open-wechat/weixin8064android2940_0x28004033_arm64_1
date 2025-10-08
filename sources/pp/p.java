package pp;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public a f329336d;

    /* renamed from: e, reason: collision with root package name */
    public t f329337e;

    /* renamed from: f, reason: collision with root package name */
    public m f329338f;

    /* renamed from: g, reason: collision with root package name */
    public d f329339g;

    /* renamed from: h, reason: collision with root package name */
    public c f329340h;

    /* renamed from: i, reason: collision with root package name */
    public b f329341i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.f329336d, pVar.f329336d) && oy0.f.a(this.f329337e, pVar.f329337e) && oy0.f.a(this.f329338f, pVar.f329338f) && oy0.f.a(this.f329339g, pVar.f329339g) && oy0.f.a(this.f329340h, pVar.f329340h) && oy0.f.a(this.f329341i, pVar.f329341i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            a aVar2 = this.f329336d;
            if (aVar2 != null) {
                aVar.i(1, aVar2.computeSize());
                this.f329336d.writeFields(aVar);
            }
            t tVar = this.f329337e;
            if (tVar != null) {
                aVar.i(2, tVar.computeSize());
                this.f329337e.writeFields(aVar);
            }
            m mVar = this.f329338f;
            if (mVar != null) {
                aVar.i(3, mVar.computeSize());
                this.f329338f.writeFields(aVar);
            }
            d dVar = this.f329339g;
            if (dVar != null) {
                aVar.i(4, dVar.computeSize());
                this.f329339g.writeFields(aVar);
            }
            c cVar = this.f329340h;
            if (cVar != null) {
                aVar.i(5, cVar.computeSize());
                this.f329340h.writeFields(aVar);
            }
            b bVar = this.f329341i;
            if (bVar != null) {
                aVar.i(6, bVar.computeSize());
                this.f329341i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            a aVar3 = this.f329336d;
            int i17 = aVar3 != null ? 0 + gl5.a.i(1, aVar3.computeSize()) : 0;
            t tVar2 = this.f329337e;
            if (tVar2 != null) {
                i17 += gl5.a.i(2, tVar2.computeSize());
            }
            m mVar2 = this.f329338f;
            if (mVar2 != null) {
                i17 += gl5.a.i(3, mVar2.computeSize());
            }
            d dVar2 = this.f329339g;
            if (dVar2 != null) {
                i17 += gl5.a.i(4, dVar2.computeSize());
            }
            c cVar2 = this.f329340h;
            if (cVar2 != null) {
                i17 += gl5.a.i(5, cVar2.computeSize());
            }
            b bVar2 = this.f329341i;
            return bVar2 != null ? i17 + gl5.a.i(6, bVar2.computeSize()) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        p pVar = (p) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    a aVar6 = new a();
                    if (bArr != null && bArr.length > 0) {
                        aVar6.parseFrom(bArr);
                    }
                    pVar.f329336d = aVar6;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    t tVar3 = new t();
                    if (bArr2 != null && bArr2.length > 0) {
                        tVar3.parseFrom(bArr2);
                    }
                    pVar.f329337e = tVar3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    m mVar3 = new m();
                    if (bArr3 != null && bArr3.length > 0) {
                        mVar3.parseFrom(bArr3);
                    }
                    pVar.f329338f = mVar3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar5.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    d dVar3 = new d();
                    if (bArr4 != null && bArr4.length > 0) {
                        dVar3.parseFrom(bArr4);
                    }
                    pVar.f329339g = dVar3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar5.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    c cVar3 = new c();
                    if (bArr5 != null && bArr5.length > 0) {
                        cVar3.parseFrom(bArr5);
                    }
                    pVar.f329340h = cVar3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar5.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    b bVar3 = new b();
                    if (bArr6 != null && bArr6.length > 0) {
                        bVar3.parseFrom(bArr6);
                    }
                    pVar.f329341i = bVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
