package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ja extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402190d;

    /* renamed from: e, reason: collision with root package name */
    public bg0 f402191e;

    /* renamed from: f, reason: collision with root package name */
    public String f402192f;

    /* renamed from: g, reason: collision with root package name */
    public int f402193g;

    /* renamed from: h, reason: collision with root package name */
    public int f402194h;

    static {
        new ja();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ja)) {
            return false;
        }
        ja jaVar = (ja) fVar;
        return oy0.f.a(this.f402190d, jaVar.f402190d) && oy0.f.a(this.f402191e, jaVar.f402191e) && oy0.f.a(this.f402192f, jaVar.f402192f) && oy0.f.a(Integer.valueOf(this.f402193g), Integer.valueOf(jaVar.f402193g)) && oy0.f.a(Integer.valueOf(this.f402194h), Integer.valueOf(jaVar.f402194h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ja();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402190d;
            if (str != null) {
                aVar.j(1, str);
            }
            bg0 bg0Var = this.f402191e;
            if (bg0Var != null) {
                aVar.i(2, bg0Var.computeSize());
                this.f402191e.writeFields(aVar);
            }
            String str2 = this.f402192f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f402193g);
            aVar.e(5, this.f402194h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f402190d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            bg0 bg0Var2 = this.f402191e;
            if (bg0Var2 != null) {
                iJ += gl5.a.i(2, bg0Var2.computeSize());
            }
            String str4 = this.f402192f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f402193g) + gl5.a.e(5, this.f402194h);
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
            this.f402190d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f402192f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                this.f402193g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f402194h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            bg0 bg0Var3 = new bg0();
            if (bArr != null && bArr.length > 0) {
                bg0Var3.parseFrom(bArr);
            }
            this.f402191e = bg0Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ja) super.parseFrom(bArr);
    }
}
