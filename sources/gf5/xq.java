package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246176d;

    /* renamed from: e, reason: collision with root package name */
    public rq f246177e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f246178f = new boolean[3];

    static {
        new xq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xq parseFrom(byte[] bArr) {
        return (xq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xq)) {
            return false;
        }
        xq xqVar = (xq) fVar;
        return oy0.f.a(Integer.valueOf(this.f246176d), Integer.valueOf(xqVar.f246176d)) && oy0.f.a(this.f246177e, xqVar.f246177e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246178f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246176d);
            }
            rq rqVar = this.f246177e;
            if (rqVar != null && zArr[2]) {
                aVar.i(2, rqVar.computeSize());
                this.f246177e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246176d) : 0;
            rq rqVar2 = this.f246177e;
            return (rqVar2 == null || !zArr[2]) ? iE : iE + gl5.a.i(2, rqVar2.computeSize());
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
            this.f246176d = aVar3.g(iIntValue);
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
            rq rqVar3 = new rq();
            if (bArr != null && bArr.length > 0) {
                rqVar3.parseFrom(bArr);
            }
            this.f246177e = rqVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
