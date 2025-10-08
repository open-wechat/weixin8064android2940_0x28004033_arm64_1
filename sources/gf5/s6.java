package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class s6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public q6 f244176d;

    /* renamed from: e, reason: collision with root package name */
    public long f244177e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f244178f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244179g = new boolean[5];

    static {
        new s6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s6 parseFrom(byte[] bArr) {
        return (s6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s6)) {
            return false;
        }
        s6 s6Var = (s6) fVar;
        return oy0.f.a(this.f244176d, s6Var.f244176d) && oy0.f.a(Long.valueOf(this.f244177e), Long.valueOf(s6Var.f244177e)) && oy0.f.a(this.f244178f, s6Var.f244178f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244178f;
        boolean[] zArr = this.f244179g;
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q6 q6Var = this.f244176d;
            if (q6Var != null && zArr[1]) {
                aVar.i(1, q6Var.computeSize());
                this.f244176d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244177e);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            q6 q6Var2 = this.f244176d;
            if (q6Var2 != null && zArr[1]) {
                iH = 0 + gl5.a.i(1, q6Var2.computeSize());
            }
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f244177e);
            }
            return iH + gl5.a.g(4, 8, linkedList);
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                q6 q6Var3 = new q6();
                if (bArr != null && bArr.length > 0) {
                    q6Var3.parseFrom(bArr);
                }
                this.f244176d = q6Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244177e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            r6 r6Var = new r6();
            if (bArr2 != null && bArr2.length > 0) {
                r6Var.parseFrom(bArr2);
            }
            linkedList.add(r6Var);
        }
        zArr[4] = true;
        return 0;
    }
}
