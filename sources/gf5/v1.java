package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245190d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245191e;

    /* renamed from: f, reason: collision with root package name */
    public x1 f245192f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f245193g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245194h = new boolean[7];

    static {
        new v1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v1 parseFrom(byte[] bArr) {
        return (v1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) fVar;
        return oy0.f.a(this.f245190d, v1Var.f245190d) && oy0.f.a(Boolean.valueOf(this.f245191e), Boolean.valueOf(v1Var.f245191e)) && oy0.f.a(this.f245192f, v1Var.f245192f) && oy0.f.a(this.f245193g, v1Var.f245193g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245193g;
        boolean[] zArr = this.f245194h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245190d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f245191e);
            }
            x1 x1Var = this.f245192f;
            if (x1Var != null && zArr[3]) {
                aVar.i(3, x1Var.computeSize());
                this.f245192f.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245190d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                i17 += gl5.a.a(2, this.f245191e);
            }
            x1 x1Var2 = this.f245192f;
            if (x1Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, x1Var2.computeSize());
            }
            return i17 + gl5.a.g(6, 8, linkedList);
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
            this.f245190d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245191e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                x1 x1Var3 = new x1();
                if (bArr != null && bArr.length > 0) {
                    x1Var3.parseFrom(bArr);
                }
                this.f245192f = x1Var3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            a2 a2Var = new a2();
            if (bArr2 != null && bArr2.length > 0) {
                a2Var.parseFrom(bArr2);
            }
            linkedList.add(a2Var);
        }
        zArr[6] = true;
        return 0;
    }
}
