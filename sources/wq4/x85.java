package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public af0 f414096d;

    /* renamed from: e, reason: collision with root package name */
    public String f414097e;

    /* renamed from: f, reason: collision with root package name */
    public int f414098f;

    /* renamed from: g, reason: collision with root package name */
    public String f414099g;

    /* renamed from: h, reason: collision with root package name */
    public int f414100h;

    static {
        new x85();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x85 parseFrom(byte[] bArr) {
        return (x85) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x85)) {
            return false;
        }
        x85 x85Var = (x85) fVar;
        return oy0.f.a(this.f414096d, x85Var.f414096d) && oy0.f.a(this.f414097e, x85Var.f414097e) && oy0.f.a(Integer.valueOf(this.f414098f), Integer.valueOf(x85Var.f414098f)) && oy0.f.a(this.f414099g, x85Var.f414099g) && oy0.f.a(Integer.valueOf(this.f414100h), Integer.valueOf(x85Var.f414100h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x85();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            af0 af0Var = this.f414096d;
            if (af0Var != null) {
                aVar.i(1, af0Var.computeSize());
                this.f414096d.writeFields(aVar);
            }
            String str = this.f414097e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414098f);
            String str2 = this.f414099g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f414100h);
            return 0;
        }
        if (i16 == 1) {
            af0 af0Var2 = this.f414096d;
            int i17 = af0Var2 != null ? 0 + gl5.a.i(1, af0Var2.computeSize()) : 0;
            String str3 = this.f414097e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f414098f);
            String str4 = this.f414099g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            return iE + gl5.a.e(5, this.f414100h);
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                af0 af0Var3 = new af0();
                if (bArr != null && bArr.length > 0) {
                    af0Var3.parseFrom(bArr);
                }
                this.f414096d = af0Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            this.f414097e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f414098f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f414099g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f414100h = aVar3.g(iIntValue);
        return 0;
    }
}
