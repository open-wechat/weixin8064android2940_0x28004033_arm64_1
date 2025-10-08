package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class s90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244218d;

    /* renamed from: e, reason: collision with root package name */
    public String f244219e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f244220f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244221g = new boolean[4];

    static {
        new s90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s90 parseFrom(byte[] bArr) {
        return (s90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s90)) {
            return false;
        }
        s90 s90Var = (s90) fVar;
        return oy0.f.a(Integer.valueOf(this.f244218d), Integer.valueOf(s90Var.f244218d)) && oy0.f.a(this.f244219e, s90Var.f244219e) && oy0.f.a(this.f244220f, s90Var.f244220f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244220f;
        boolean[] zArr = this.f244221g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244218d);
            }
            String str = this.f244219e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244218d) : 0;
            String str2 = this.f244219e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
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
            this.f244218d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244219e = aVar3.k(iIntValue);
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
            t90 t90Var = new t90();
            if (bArr != null && bArr.length > 0) {
                t90Var.parseFrom(bArr);
            }
            linkedList.add(t90Var);
        }
        zArr[3] = true;
        return 0;
    }
}
