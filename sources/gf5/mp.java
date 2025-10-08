package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public f9 f242507d;

    /* renamed from: e, reason: collision with root package name */
    public long f242508e;

    /* renamed from: f, reason: collision with root package name */
    public sl f242509f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242510g = new boolean[4];

    static {
        new mp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mp parseFrom(byte[] bArr) {
        return (mp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mp)) {
            return false;
        }
        mp mpVar = (mp) fVar;
        return oy0.f.a(this.f242507d, mpVar.f242507d) && oy0.f.a(Long.valueOf(this.f242508e), Long.valueOf(mpVar.f242508e)) && oy0.f.a(this.f242509f, mpVar.f242509f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242510g;
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f9 f9Var = this.f242507d;
            if (f9Var != null && zArr[1]) {
                aVar.i(1, f9Var.computeSize());
                this.f242507d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f242508e);
            }
            sl slVar = this.f242509f;
            if (slVar != null && zArr[3]) {
                aVar.i(3, slVar.computeSize());
                this.f242509f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            f9 f9Var2 = this.f242507d;
            if (f9Var2 != null && zArr[1]) {
                iH = 0 + gl5.a.i(1, f9Var2.computeSize());
            }
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f242508e);
            }
            sl slVar2 = this.f242509f;
            return (slVar2 == null || !zArr[3]) ? iH : iH + gl5.a.i(3, slVar2.computeSize());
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
                this.f242507d = f9Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242508e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            sl slVar3 = new sl();
            if (bArr2 != null && bArr2.length > 0) {
                slVar3.parseFrom(bArr2);
            }
            this.f242509f = slVar3;
        }
        zArr[3] = true;
        return 0;
    }
}
