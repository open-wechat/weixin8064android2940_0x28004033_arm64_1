package vv2;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class i3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386500d;

    /* renamed from: e, reason: collision with root package name */
    public int f386501e;

    /* renamed from: f, reason: collision with root package name */
    public String f386502f;

    /* renamed from: g, reason: collision with root package name */
    public String f386503g;

    /* renamed from: h, reason: collision with root package name */
    public p3 f386504h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) fVar;
        return oy0.f.a(Integer.valueOf(this.f386500d), Integer.valueOf(i3Var.f386500d)) && oy0.f.a(Integer.valueOf(this.f386501e), Integer.valueOf(i3Var.f386501e)) && oy0.f.a(this.f386502f, i3Var.f386502f) && oy0.f.a(this.f386503g, i3Var.f386503g) && oy0.f.a(this.f386504h, i3Var.f386504h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386500d);
            aVar.e(2, this.f386501e);
            String str = this.f386502f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f386503g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            p3 p3Var = this.f386504h;
            if (p3Var != null) {
                aVar.i(5, p3Var.computeSize());
                this.f386504h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386500d) + 0 + gl5.a.e(2, this.f386501e);
            String str3 = this.f386502f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f386503g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            p3 p3Var2 = this.f386504h;
            return p3Var2 != null ? iE + gl5.a.i(5, p3Var2.computeSize()) : iE;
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
        i3 i3Var = (i3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i3Var.f386500d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i3Var.f386501e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            i3Var.f386502f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            i3Var.f386503g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            p3 p3Var3 = new p3();
            if (bArr != null && bArr.length > 0) {
                p3Var3.parseFrom(bArr);
            }
            i3Var.f386504h = p3Var3;
        }
        return 0;
    }
}
