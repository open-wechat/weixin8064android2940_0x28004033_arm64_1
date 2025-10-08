package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qr5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408468d;

    /* renamed from: e, reason: collision with root package name */
    public int f408469e;

    /* renamed from: f, reason: collision with root package name */
    public long f408470f;

    /* renamed from: g, reason: collision with root package name */
    public String f408471g;

    /* renamed from: h, reason: collision with root package name */
    public String f408472h;

    /* renamed from: i, reason: collision with root package name */
    public long f408473i;

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f408474m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qr5)) {
            return false;
        }
        qr5 qr5Var = (qr5) fVar;
        return oy0.f.a(this.f408468d, qr5Var.f408468d) && oy0.f.a(Integer.valueOf(this.f408469e), Integer.valueOf(qr5Var.f408469e)) && oy0.f.a(Long.valueOf(this.f408470f), Long.valueOf(qr5Var.f408470f)) && oy0.f.a(this.f408471g, qr5Var.f408471g) && oy0.f.a(this.f408472h, qr5Var.f408472h) && oy0.f.a(Long.valueOf(this.f408473i), Long.valueOf(qr5Var.f408473i)) && oy0.f.a(this.f408474m, qr5Var.f408474m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408468d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f408469e);
            aVar.h(3, this.f408470f);
            String str2 = this.f408471g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f408472h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.h(6, this.f408473i);
            aVar.g(7, 1, this.f408474m);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f408468d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f408469e) + gl5.a.h(3, this.f408470f);
            String str5 = this.f408471g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f408472h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            return iJ + gl5.a.h(6, this.f408473i) + gl5.a.g(7, 1, this.f408474m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408474m.clear();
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
        qr5 qr5Var = (qr5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qr5Var.f408468d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qr5Var.f408469e = aVar3.g(iIntValue);
                return 0;
            case 3:
                qr5Var.f408470f = aVar3.i(iIntValue);
                return 0;
            case 4:
                qr5Var.f408471g = aVar3.k(iIntValue);
                return 0;
            case 5:
                qr5Var.f408472h = aVar3.k(iIntValue);
                return 0;
            case 6:
                qr5Var.f408473i = aVar3.i(iIntValue);
                return 0;
            case 7:
                qr5Var.f408474m.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
