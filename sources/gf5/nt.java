package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242821d;

    /* renamed from: f, reason: collision with root package name */
    public String f242823f;

    /* renamed from: g, reason: collision with root package name */
    public xd f242824g;

    /* renamed from: h, reason: collision with root package name */
    public String f242825h;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f242822e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242826i = new boolean[6];

    static {
        new nt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nt parseFrom(byte[] bArr) {
        return (nt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nt)) {
            return false;
        }
        nt ntVar = (nt) fVar;
        return oy0.f.a(Integer.valueOf(this.f242821d), Integer.valueOf(ntVar.f242821d)) && oy0.f.a(this.f242822e, ntVar.f242822e) && oy0.f.a(this.f242823f, ntVar.f242823f) && oy0.f.a(this.f242824g, ntVar.f242824g) && oy0.f.a(this.f242825h, ntVar.f242825h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242822e;
        boolean[] zArr = this.f242826i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242821d);
            }
            aVar.g(2, 1, linkedList);
            String str = this.f242823f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            xd xdVar = this.f242824g;
            if (xdVar != null && zArr[4]) {
                aVar.i(4, xdVar.computeSize());
                this.f242824g.writeFields(aVar);
            }
            String str2 = this.f242825h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = (zArr[1] ? 0 + gl5.a.e(1, this.f242821d) : 0) + gl5.a.g(2, 1, linkedList);
            String str3 = this.f242823f;
            if (str3 != null && zArr[3]) {
                iE += gl5.a.j(3, str3);
            }
            xd xdVar2 = this.f242824g;
            if (xdVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, xdVar2.computeSize());
            }
            String str4 = this.f242825h;
            return (str4 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str4);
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
            this.f242821d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            linkedList.add(aVar3.k(iIntValue));
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242823f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            this.f242825h = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            xd xdVar3 = new xd();
            if (bArr != null && bArr.length > 0) {
                xdVar3.parseFrom(bArr);
            }
            this.f242824g = xdVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
