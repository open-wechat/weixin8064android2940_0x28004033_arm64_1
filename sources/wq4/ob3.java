package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ob3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406413d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f406414e;

    /* renamed from: f, reason: collision with root package name */
    public int f406415f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f406416g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f406417h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f406418i;

    static {
        new ob3();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ob3)) {
            return false;
        }
        ob3 ob3Var = (ob3) fVar;
        return oy0.f.a(Integer.valueOf(this.f406413d), Integer.valueOf(ob3Var.f406413d)) && oy0.f.a(this.f406414e, ob3Var.f406414e) && oy0.f.a(Integer.valueOf(this.f406415f), Integer.valueOf(ob3Var.f406415f)) && oy0.f.a(Boolean.valueOf(this.f406416g), Boolean.valueOf(ob3Var.f406416g)) && oy0.f.a(Boolean.valueOf(this.f406417h), Boolean.valueOf(ob3Var.f406417h)) && oy0.f.a(Boolean.valueOf(this.f406418i), Boolean.valueOf(ob3Var.f406418i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ob3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406413d);
            nh5 nh5Var = this.f406414e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f406414e.writeFields(aVar);
            }
            aVar.e(3, this.f406415f);
            aVar.a(4, this.f406416g);
            aVar.a(5, this.f406417h);
            aVar.a(6, this.f406418i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406413d) + 0;
            nh5 nh5Var2 = this.f406414e;
            if (nh5Var2 != null) {
                iE += gl5.a.i(2, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(3, this.f406415f) + gl5.a.a(4, this.f406416g) + gl5.a.a(5, this.f406417h) + gl5.a.a(6, this.f406418i);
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
        switch (iIntValue) {
            case 1:
                this.f406413d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    this.f406414e = nh5Var3;
                }
                return 0;
            case 3:
                this.f406415f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f406416g = aVar3.c(iIntValue);
                return 0;
            case 5:
                this.f406417h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f406418i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ob3) super.parseFrom(bArr);
    }
}
