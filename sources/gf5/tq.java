package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class tq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244755d;

    /* renamed from: e, reason: collision with root package name */
    public vq f244756e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244757f = new boolean[3];

    static {
        new tq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq parseFrom(byte[] bArr) {
        return (tq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tq)) {
            return false;
        }
        tq tqVar = (tq) fVar;
        return oy0.f.a(this.f244755d, tqVar.f244755d) && oy0.f.a(this.f244756e, tqVar.f244756e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244757f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244755d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            vq vqVar = this.f244756e;
            if (vqVar != null && zArr[2]) {
                aVar.i(2, vqVar.computeSize());
                this.f244756e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244755d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            vq vqVar2 = this.f244756e;
            return (vqVar2 == null || !zArr[2]) ? iJ : iJ + gl5.a.i(2, vqVar2.computeSize());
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
            this.f244755d = aVar3.k(iIntValue);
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
            vq vqVar3 = new vq();
            if (bArr != null && bArr.length > 0) {
                vqVar3.parseFrom(bArr);
            }
            this.f244756e = vqVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
