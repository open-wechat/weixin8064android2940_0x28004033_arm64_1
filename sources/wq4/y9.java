package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class y9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415003d;

    /* renamed from: e, reason: collision with root package name */
    public String f415004e;

    /* renamed from: f, reason: collision with root package name */
    public String f415005f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f415006g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public long f415007h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y9)) {
            return false;
        }
        y9 y9Var = (y9) fVar;
        return oy0.f.a(this.f415003d, y9Var.f415003d) && oy0.f.a(this.f415004e, y9Var.f415004e) && oy0.f.a(this.f415005f, y9Var.f415005f) && oy0.f.a(this.f415006g, y9Var.f415006g) && oy0.f.a(Long.valueOf(this.f415007h), Long.valueOf(y9Var.f415007h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415003d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415004e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f415005f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 1, this.f415006g);
            aVar.h(5, this.f415007h);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f415003d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f415004e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f415005f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.g(4, 1, this.f415006g) + gl5.a.h(5, this.f415007h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f415006g.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        y9 y9Var = (y9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y9Var.f415003d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            y9Var.f415004e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y9Var.f415005f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            y9Var.f415006g.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        y9Var.f415007h = aVar3.i(iIntValue);
        return 0;
    }
}
