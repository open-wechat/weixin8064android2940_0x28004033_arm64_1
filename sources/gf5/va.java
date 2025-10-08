package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class va extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245340d;

    /* renamed from: e, reason: collision with root package name */
    public c80 f245341e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f245342f = new boolean[3];

    static {
        new va();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public va parseFrom(byte[] bArr) {
        return (va) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof va)) {
            return false;
        }
        va vaVar = (va) fVar;
        return oy0.f.a(this.f245340d, vaVar.f245340d) && oy0.f.a(this.f245341e, vaVar.f245341e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new va();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245342f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245340d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            c80 c80Var = this.f245341e;
            if (c80Var != null && zArr[2]) {
                aVar.i(2, c80Var.computeSize());
                this.f245341e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245340d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            c80 c80Var2 = this.f245341e;
            return (c80Var2 == null || !zArr[2]) ? iJ : iJ + gl5.a.i(2, c80Var2.computeSize());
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
            this.f245340d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            c80 c80Var3 = new c80();
            if (bArr != null && bArr.length > 0) {
                c80Var3.parseFrom(bArr);
            }
            this.f245341e = c80Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
