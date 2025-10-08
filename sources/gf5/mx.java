package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242544d;

    /* renamed from: e, reason: collision with root package name */
    public long f242545e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f242546f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242547g = new boolean[4];

    static {
        new mx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mx parseFrom(byte[] bArr) {
        return (mx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mx)) {
            return false;
        }
        mx mxVar = (mx) fVar;
        return oy0.f.a(Integer.valueOf(this.f242544d), Integer.valueOf(mxVar.f242544d)) && oy0.f.a(Long.valueOf(this.f242545e), Long.valueOf(mxVar.f242545e)) && oy0.f.a(this.f242546f, mxVar.f242546f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242546f;
        boolean[] zArr = this.f242547g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242544d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f242545e);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242544d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f242545e);
            }
            return iE + gl5.a.g(3, 8, linkedList);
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
            this.f242544d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242545e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            u00 u00Var = new u00();
            if (bArr != null && bArr.length > 0) {
                u00Var.parseFrom(bArr);
            }
            linkedList.add(u00Var);
        }
        zArr[3] = true;
        return 0;
    }
}
