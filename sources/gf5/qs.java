package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243790d;

    /* renamed from: e, reason: collision with root package name */
    public h30 f243791e;

    /* renamed from: f, reason: collision with root package name */
    public String f243792f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243793g = new boolean[4];

    static {
        new qs();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qs parseFrom(byte[] bArr) {
        return (qs) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qs)) {
            return false;
        }
        qs qsVar = (qs) fVar;
        return oy0.f.a(Long.valueOf(this.f243790d), Long.valueOf(qsVar.f243790d)) && oy0.f.a(this.f243791e, qsVar.f243791e) && oy0.f.a(this.f243792f, qsVar.f243792f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qs();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243793g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243790d);
            }
            h30 h30Var = this.f243791e;
            if (h30Var != null && zArr[2]) {
                aVar.i(2, h30Var.computeSize());
                this.f243791e.writeFields(aVar);
            }
            String str = this.f243792f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243790d) : 0;
            h30 h30Var2 = this.f243791e;
            if (h30Var2 != null && zArr[2]) {
                iH += gl5.a.i(2, h30Var2.computeSize());
            }
            String str2 = this.f243792f;
            return (str2 == null || !zArr[3]) ? iH : iH + gl5.a.j(3, str2);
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
            this.f243790d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f243792f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            h30 h30Var3 = new h30();
            if (bArr != null && bArr.length > 0) {
                h30Var3.parseFrom(bArr);
            }
            this.f243791e = h30Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
