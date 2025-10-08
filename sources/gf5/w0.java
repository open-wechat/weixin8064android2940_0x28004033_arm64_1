package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class w0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f245656d;

    /* renamed from: e, reason: collision with root package name */
    public j70 f245657e;

    /* renamed from: f, reason: collision with root package name */
    public long f245658f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f245659g = new boolean[4];

    static {
        new w0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w0 parseFrom(byte[] bArr) {
        return (w0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) fVar;
        return oy0.f.a(Long.valueOf(this.f245656d), Long.valueOf(w0Var.f245656d)) && oy0.f.a(this.f245657e, w0Var.f245657e) && oy0.f.a(Long.valueOf(this.f245658f), Long.valueOf(w0Var.f245658f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245659g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245656d);
            }
            j70 j70Var = this.f245657e;
            if (j70Var != null && zArr[2]) {
                aVar.i(2, j70Var.computeSize());
                this.f245657e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245658f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f245656d) : 0;
            j70 j70Var2 = this.f245657e;
            if (j70Var2 != null && zArr[2]) {
                iH += gl5.a.i(2, j70Var2.computeSize());
            }
            return zArr[3] ? iH + gl5.a.h(3, this.f245658f) : iH;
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
            this.f245656d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f245658f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            j70 j70Var3 = new j70();
            if (bArr != null && bArr.length > 0) {
                j70Var3.parseFrom(bArr);
            }
            this.f245657e = j70Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
