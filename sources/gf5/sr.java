package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class sr extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public f9 f244380d;

    /* renamed from: e */
    public al f244381e;

    /* renamed from: f */
    public String f244382f;

    /* renamed from: g */
    public String f244383g;

    /* renamed from: h */
    public final boolean[] f244384h = new boolean[5];

    static {
        new sr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public sr parseFrom(byte[] bArr) {
        return (sr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sr)) {
            return false;
        }
        sr srVar = (sr) fVar;
        return oy0.f.a(this.f244380d, srVar.f244380d) && oy0.f.a(this.f244381e, srVar.f244381e) && oy0.f.a(this.f244382f, srVar.f244382f) && oy0.f.a(this.f244383g, srVar.f244383g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244384h;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f9 f9Var = this.f244380d;
            if (f9Var != null && zArr[1]) {
                aVar.i(1, f9Var.computeSize());
                this.f244380d.writeFields(aVar);
            }
            al alVar = this.f244381e;
            if (alVar != null && zArr[2]) {
                aVar.i(2, alVar.computeSize());
                this.f244381e.writeFields(aVar);
            }
            String str = this.f244382f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f244383g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            f9 f9Var2 = this.f244380d;
            if (f9Var2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, f9Var2.computeSize());
            }
            al alVar2 = this.f244381e;
            if (alVar2 != null && zArr[2]) {
                iJ += gl5.a.i(2, alVar2.computeSize());
            }
            String str3 = this.f244382f;
            if (str3 != null && zArr[3]) {
                iJ += gl5.a.j(3, str3);
            }
            String str4 = this.f244383g;
            return (str4 == null || !zArr[4]) ? iJ : iJ + gl5.a.j(4, str4);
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                f9 f9Var3 = new f9();
                if (bArr != null && bArr.length > 0) {
                    f9Var3.parseFrom(bArr);
                }
                this.f244380d = f9Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f244382f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f244383g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            al alVar3 = new al();
            if (bArr2 != null && bArr2.length > 0) {
                alVar3.parseFrom(bArr2);
            }
            this.f244381e = alVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
