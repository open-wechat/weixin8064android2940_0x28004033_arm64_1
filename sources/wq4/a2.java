package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public q96 f394362d;

    /* renamed from: e */
    public int f394363e = -1;

    /* renamed from: f */
    public int f394364f = -1;

    /* renamed from: g */
    public String f394365g = "";

    /* renamed from: h */
    public String f394366h = "";

    /* renamed from: i */
    public String f394367i = "";

    /* renamed from: m */
    public long f394368m = 0;

    /* renamed from: n */
    public int f394369n = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) fVar;
        return oy0.f.a(this.f394362d, a2Var.f394362d) && oy0.f.a(Integer.valueOf(this.f394363e), Integer.valueOf(a2Var.f394363e)) && oy0.f.a(Integer.valueOf(this.f394364f), Integer.valueOf(a2Var.f394364f)) && oy0.f.a(this.f394365g, a2Var.f394365g) && oy0.f.a(this.f394366h, a2Var.f394366h) && oy0.f.a(this.f394367i, a2Var.f394367i) && oy0.f.a(Long.valueOf(this.f394368m), Long.valueOf(a2Var.f394368m)) && oy0.f.a(Integer.valueOf(this.f394369n), Integer.valueOf(a2Var.f394369n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q96 q96Var = this.f394362d;
            if (q96Var != null) {
                aVar.i(1, q96Var.computeSize());
                this.f394362d.writeFields(aVar);
            }
            aVar.e(2, this.f394363e);
            aVar.e(3, this.f394364f);
            String str = this.f394365g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f394366h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f394367i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.h(7, this.f394368m);
            aVar.e(8, this.f394369n);
            return 0;
        }
        if (i16 == 1) {
            q96 q96Var2 = this.f394362d;
            int i17 = (q96Var2 != null ? 0 + gl5.a.i(1, q96Var2.computeSize()) : 0) + gl5.a.e(2, this.f394363e) + gl5.a.e(3, this.f394364f);
            String str4 = this.f394365g;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f394366h;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            String str6 = this.f394367i;
            if (str6 != null) {
                i17 += gl5.a.j(6, str6);
            }
            return i17 + gl5.a.h(7, this.f394368m) + gl5.a.e(8, this.f394369n);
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
        a2 a2Var = (a2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    q96 q96Var3 = new q96();
                    if (bArr != null && bArr.length > 0) {
                        q96Var3.parseFrom(bArr);
                    }
                    a2Var.f394362d = q96Var3;
                }
                return 0;
            case 2:
                a2Var.f394363e = aVar3.g(iIntValue);
                return 0;
            case 3:
                a2Var.f394364f = aVar3.g(iIntValue);
                return 0;
            case 4:
                a2Var.f394365g = aVar3.k(iIntValue);
                return 0;
            case 5:
                a2Var.f394366h = aVar3.k(iIntValue);
                return 0;
            case 6:
                a2Var.f394367i = aVar3.k(iIntValue);
                return 0;
            case 7:
                a2Var.f394368m = aVar3.i(iIntValue);
                return 0;
            case 8:
                a2Var.f394369n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
