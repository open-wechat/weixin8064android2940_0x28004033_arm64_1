package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245258d;

    /* renamed from: f, reason: collision with root package name */
    public int f245260f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f245259e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f245261g = new boolean[4];

    static {
        new v50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v50 parseFrom(byte[] bArr) {
        return (v50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v50)) {
            return false;
        }
        v50 v50Var = (v50) fVar;
        return oy0.f.a(Integer.valueOf(this.f245258d), Integer.valueOf(v50Var.f245258d)) && oy0.f.a(this.f245259e, v50Var.f245259e) && oy0.f.a(Integer.valueOf(this.f245260f), Integer.valueOf(v50Var.f245260f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245259e;
        boolean[] zArr = this.f245261g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245258d);
            }
            aVar.g(2, 8, linkedList);
            if (zArr[3]) {
                aVar.e(3, this.f245260f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = (zArr[1] ? 0 + gl5.a.e(1, this.f245258d) : 0) + gl5.a.g(2, 8, linkedList);
            return zArr[3] ? iE + gl5.a.e(3, this.f245260f) : iE;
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
            this.f245258d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f245260f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            s50 s50Var = new s50();
            if (bArr != null && bArr.length > 0) {
                s50Var.parseFrom(bArr);
            }
            linkedList.add(s50Var);
        }
        zArr[2] = true;
        return 0;
    }
}
