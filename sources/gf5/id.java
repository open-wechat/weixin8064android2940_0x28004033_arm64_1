package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class id extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240977d;

    /* renamed from: e, reason: collision with root package name */
    public String f240978e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240979f;

    /* renamed from: g, reason: collision with root package name */
    public jd f240980g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240981h = new boolean[5];

    static {
        new id();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public id parseFrom(byte[] bArr) {
        return (id) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof id)) {
            return false;
        }
        id idVar = (id) fVar;
        return oy0.f.a(Integer.valueOf(this.f240977d), Integer.valueOf(idVar.f240977d)) && oy0.f.a(this.f240978e, idVar.f240978e) && oy0.f.a(this.f240979f, idVar.f240979f) && oy0.f.a(this.f240980g, idVar.f240980g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new id();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240981h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240977d);
            }
            String str = this.f240978e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f240979f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            jd jdVar = this.f240980g;
            if (jdVar != null && zArr[4]) {
                aVar.i(4, jdVar.computeSize());
                this.f240980g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240977d) : 0;
            String str2 = this.f240978e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240979f;
            if (gVar2 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            jd jdVar2 = this.f240980g;
            return (jdVar2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, jdVar2.computeSize());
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
            this.f240977d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240978e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240979f = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            this.f240980g = jdVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
