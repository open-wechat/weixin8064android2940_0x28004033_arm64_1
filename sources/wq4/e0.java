package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397796d;

    /* renamed from: e, reason: collision with root package name */
    public int f397797e;

    /* renamed from: f, reason: collision with root package name */
    public int f397798f;

    /* renamed from: g, reason: collision with root package name */
    public String f397799g;

    /* renamed from: h, reason: collision with root package name */
    public int f397800h;

    /* renamed from: i, reason: collision with root package name */
    public int f397801i;

    /* renamed from: m, reason: collision with root package name */
    public String f397802m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) fVar;
        return oy0.f.a(this.BaseRequest, e0Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f397796d), Integer.valueOf(e0Var.f397796d)) && oy0.f.a(Integer.valueOf(this.f397797e), Integer.valueOf(e0Var.f397797e)) && oy0.f.a(Integer.valueOf(this.f397798f), Integer.valueOf(e0Var.f397798f)) && oy0.f.a(this.f397799g, e0Var.f397799g) && oy0.f.a(Integer.valueOf(this.f397800h), Integer.valueOf(e0Var.f397800h)) && oy0.f.a(Integer.valueOf(this.f397801i), Integer.valueOf(e0Var.f397801i)) && oy0.f.a(this.f397802m, e0Var.f397802m);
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
            aVar.e(2, this.f397796d);
            aVar.e(3, this.f397797e);
            aVar.e(4, this.f397798f);
            String str = this.f397799g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f397800h);
            aVar.e(7, this.f397801i);
            String str2 = this.f397802m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397796d) + gl5.a.e(3, this.f397797e) + gl5.a.e(4, this.f397798f);
            String str3 = this.f397799g;
            if (str3 != null) {
                i17 += gl5.a.j(5, str3);
            }
            int iE = i17 + gl5.a.e(6, this.f397800h) + gl5.a.e(7, this.f397801i);
            String str4 = this.f397802m;
            return str4 != null ? iE + gl5.a.j(8, str4) : iE;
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
        e0 e0Var = (e0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    e0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                e0Var.f397796d = aVar3.g(iIntValue);
                return 0;
            case 3:
                e0Var.f397797e = aVar3.g(iIntValue);
                return 0;
            case 4:
                e0Var.f397798f = aVar3.g(iIntValue);
                return 0;
            case 5:
                e0Var.f397799g = aVar3.k(iIntValue);
                return 0;
            case 6:
                e0Var.f397800h = aVar3.g(iIntValue);
                return 0;
            case 7:
                e0Var.f397801i = aVar3.g(iIntValue);
                return 0;
            case 8:
                e0Var.f397802m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
