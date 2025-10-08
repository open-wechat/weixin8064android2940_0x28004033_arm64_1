package vv2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes8.dex */
public class o4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f386654d;

    /* renamed from: e, reason: collision with root package name */
    public String f386655e;

    /* renamed from: f, reason: collision with root package name */
    public g f386656f;

    /* renamed from: g, reason: collision with root package name */
    public int f386657g;

    /* renamed from: h, reason: collision with root package name */
    public String f386658h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) fVar;
        return oy0.f.a(this.BaseRequest, o4Var.BaseRequest) && oy0.f.a(this.f386654d, o4Var.f386654d) && oy0.f.a(this.f386655e, o4Var.f386655e) && oy0.f.a(this.f386656f, o4Var.f386656f) && oy0.f.a(Integer.valueOf(this.f386657g), Integer.valueOf(o4Var.f386657g)) && oy0.f.a(this.f386658h, o4Var.f386658h);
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
            String str = this.f386654d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386655e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            g gVar = this.f386656f;
            if (gVar != null) {
                aVar.i(4, gVar.computeSize());
                this.f386656f.writeFields(aVar);
            }
            aVar.e(6, this.f386657g);
            String str3 = this.f386658h;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f386654d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f386655e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            g gVar2 = this.f386656f;
            if (gVar2 != null) {
                i17 += gl5.a.i(4, gVar2.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f386657g);
            String str6 = this.f386658h;
            return str6 != null ? iE + gl5.a.j(7, str6) : iE;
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
        o4 o4Var = (o4) objArr[1];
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
                o4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            o4Var.f386654d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o4Var.f386655e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue == 6) {
                o4Var.f386657g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 7) {
                return -1;
            }
            o4Var.f386658h = aVar3.k(iIntValue);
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
            o4Var.f386656f = gVar3;
        }
        return 0;
    }
}
