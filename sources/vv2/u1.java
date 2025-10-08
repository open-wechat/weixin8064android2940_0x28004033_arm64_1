package vv2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes7.dex */
public class u1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f386798d;

    /* renamed from: e, reason: collision with root package name */
    public String f386799e;

    /* renamed from: f, reason: collision with root package name */
    public int f386800f;

    /* renamed from: g, reason: collision with root package name */
    public g f386801g;

    /* renamed from: h, reason: collision with root package name */
    public int f386802h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) fVar;
        return oy0.f.a(this.BaseRequest, u1Var.BaseRequest) && oy0.f.a(this.f386798d, u1Var.f386798d) && oy0.f.a(this.f386799e, u1Var.f386799e) && oy0.f.a(Integer.valueOf(this.f386800f), Integer.valueOf(u1Var.f386800f)) && oy0.f.a(this.f386801g, u1Var.f386801g) && oy0.f.a(Integer.valueOf(this.f386802h), Integer.valueOf(u1Var.f386802h));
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
            String str = this.f386798d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386799e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f386800f);
            g gVar = this.f386801g;
            if (gVar != null) {
                aVar.i(5, gVar.computeSize());
                this.f386801g.writeFields(aVar);
            }
            aVar.e(7, this.f386802h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f386798d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f386799e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f386800f);
            g gVar2 = this.f386801g;
            if (gVar2 != null) {
                iE += gl5.a.i(5, gVar2.computeSize());
            }
            return iE + gl5.a.e(7, this.f386802h);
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
        u1 u1Var = (u1) objArr[1];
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
                u1Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            u1Var.f386798d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            u1Var.f386799e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            u1Var.f386800f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                return -1;
            }
            u1Var.f386802h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            g gVar3 = new g();
            if (bArr2 != null && bArr2.length > 0) {
                gVar3.parseFrom(bArr2);
            }
            u1Var.f386801g = gVar3;
        }
        return 0;
    }
}
