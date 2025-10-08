package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qe extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public pe f243681d;

    /* renamed from: e, reason: collision with root package name */
    public je f243682e;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243684g;

    /* renamed from: h, reason: collision with root package name */
    public String f243685h;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f243683f = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243686i = new boolean[6];

    static {
        new qe();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qe parseFrom(byte[] bArr) {
        return (qe) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qe)) {
            return false;
        }
        qe qeVar = (qe) fVar;
        return oy0.f.a(this.f243681d, qeVar.f243681d) && oy0.f.a(this.f243682e, qeVar.f243682e) && oy0.f.a(this.f243683f, qeVar.f243683f) && oy0.f.a(this.f243684g, qeVar.f243684g) && oy0.f.a(this.f243685h, qeVar.f243685h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qe();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243683f;
        boolean[] zArr = this.f243686i;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            pe peVar = this.f243681d;
            if (peVar != null && zArr[1]) {
                aVar.i(1, peVar.computeSize());
                this.f243681d.writeFields(aVar);
            }
            je jeVar = this.f243682e;
            if (jeVar != null && zArr[2]) {
                aVar.i(2, jeVar.computeSize());
                this.f243682e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f243684g;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            String str = this.f243685h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            pe peVar2 = this.f243681d;
            if (peVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, peVar2.computeSize());
            }
            je jeVar2 = this.f243682e;
            if (jeVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, jeVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f243684g;
            if (gVar2 != null && zArr[4]) {
                iG += gl5.a.b(4, gVar2);
            }
            String str2 = this.f243685h;
            return (str2 == null || !zArr[5]) ? iG : iG + gl5.a.j(5, str2);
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                pe peVar3 = new pe();
                if (bArr != null && bArr.length > 0) {
                    peVar3.parseFrom(bArr);
                }
                this.f243681d = peVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                je jeVar3 = new je();
                if (bArr2 != null && bArr2.length > 0) {
                    jeVar3.parseFrom(bArr2);
                }
                this.f243682e = jeVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f243684g = aVar3.d(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f243685h = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            pe peVar4 = new pe();
            if (bArr3 != null && bArr3.length > 0) {
                peVar4.parseFrom(bArr3);
            }
            linkedList.add(peVar4);
        }
        zArr[3] = true;
        return 0;
    }
}
