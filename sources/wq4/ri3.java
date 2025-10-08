package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ri3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409071d;

    /* renamed from: e, reason: collision with root package name */
    public String f409072e;

    /* renamed from: f, reason: collision with root package name */
    public int f409073f;

    /* renamed from: g, reason: collision with root package name */
    public int f409074g;

    /* renamed from: h, reason: collision with root package name */
    public String f409075h;

    /* renamed from: i, reason: collision with root package name */
    public String f409076i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ri3)) {
            return false;
        }
        ri3 ri3Var = (ri3) fVar;
        return oy0.f.a(this.BaseRequest, ri3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409071d), Integer.valueOf(ri3Var.f409071d)) && oy0.f.a(this.f409072e, ri3Var.f409072e) && oy0.f.a(Integer.valueOf(this.f409073f), Integer.valueOf(ri3Var.f409073f)) && oy0.f.a(Integer.valueOf(this.f409074g), Integer.valueOf(ri3Var.f409074g)) && oy0.f.a(this.f409075h, ri3Var.f409075h) && oy0.f.a(this.f409076i, ri3Var.f409076i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f409071d);
            String str = this.f409072e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f409073f);
            aVar.e(5, this.f409074g);
            String str2 = this.f409075h;
            if (str2 != null) {
                aVar.j(101, str2);
            }
            String str3 = this.f409076i;
            if (str3 != null) {
                aVar.j(103, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409071d);
            String str4 = this.f409072e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f409073f) + gl5.a.e(5, this.f409074g);
            String str5 = this.f409075h;
            if (str5 != null) {
                iE += gl5.a.j(101, str5);
            }
            String str6 = this.f409076i;
            return str6 != null ? iE + gl5.a.j(103, str6) : iE;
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
        ri3 ri3Var = (ri3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                ri3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ri3Var.f409071d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ri3Var.f409072e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ri3Var.f409073f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            ri3Var.f409074g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 101) {
            ri3Var.f409075h = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 103) {
            return -1;
        }
        ri3Var.f409076i = aVar3.k(iIntValue);
        return 0;
    }
}
