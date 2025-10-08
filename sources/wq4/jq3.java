package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jq3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402623d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f402624e;

    /* renamed from: f, reason: collision with root package name */
    public String f402625f;

    /* renamed from: g, reason: collision with root package name */
    public String f402626g;

    /* renamed from: h, reason: collision with root package name */
    public String f402627h;

    /* renamed from: i, reason: collision with root package name */
    public int f402628i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jq3)) {
            return false;
        }
        jq3 jq3Var = (jq3) fVar;
        return oy0.f.a(Integer.valueOf(this.f402623d), Integer.valueOf(jq3Var.f402623d)) && oy0.f.a(this.f402624e, jq3Var.f402624e) && oy0.f.a(this.f402625f, jq3Var.f402625f) && oy0.f.a(this.f402626g, jq3Var.f402626g) && oy0.f.a(this.f402627h, jq3Var.f402627h) && oy0.f.a(Integer.valueOf(this.f402628i), Integer.valueOf(jq3Var.f402628i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402623d);
            oh5 oh5Var = this.f402624e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f402624e.writeFields(aVar);
            }
            String str = this.f402625f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402626g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f402627h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f402628i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402623d) + 0;
            oh5 oh5Var2 = this.f402624e;
            if (oh5Var2 != null) {
                iE += gl5.a.i(2, oh5Var2.computeSize());
            }
            String str4 = this.f402625f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            String str5 = this.f402626g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f402627h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f402628i);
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
        jq3 jq3Var = (jq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jq3Var.f402623d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var3 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var3.b(bArr);
                    }
                    jq3Var.f402624e = oh5Var3;
                }
                return 0;
            case 3:
                jq3Var.f402625f = aVar3.k(iIntValue);
                return 0;
            case 4:
                jq3Var.f402626g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jq3Var.f402627h = aVar3.k(iIntValue);
                return 0;
            case 6:
                jq3Var.f402628i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
