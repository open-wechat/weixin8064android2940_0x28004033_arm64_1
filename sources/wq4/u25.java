package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class u25 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411243d;

    /* renamed from: e, reason: collision with root package name */
    public int f411244e;

    /* renamed from: f, reason: collision with root package name */
    public long f411245f;

    /* renamed from: g, reason: collision with root package name */
    public long f411246g;

    /* renamed from: h, reason: collision with root package name */
    public long f411247h;

    /* renamed from: i, reason: collision with root package name */
    public int f411248i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u25)) {
            return false;
        }
        u25 u25Var = (u25) fVar;
        return oy0.f.a(this.BaseRequest, u25Var.BaseRequest) && oy0.f.a(this.f411243d, u25Var.f411243d) && oy0.f.a(Integer.valueOf(this.f411244e), Integer.valueOf(u25Var.f411244e)) && oy0.f.a(Long.valueOf(this.f411245f), Long.valueOf(u25Var.f411245f)) && oy0.f.a(Long.valueOf(this.f411246g), Long.valueOf(u25Var.f411246g)) && oy0.f.a(Long.valueOf(this.f411247h), Long.valueOf(u25Var.f411247h)) && oy0.f.a(Integer.valueOf(this.f411248i), Integer.valueOf(u25Var.f411248i));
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
            String str = this.f411243d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f411244e);
            aVar.h(4, this.f411245f);
            aVar.h(5, this.f411246g);
            aVar.h(6, this.f411247h);
            aVar.e(7, this.f411248i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f411243d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f411244e) + gl5.a.h(4, this.f411245f) + gl5.a.h(5, this.f411246g) + gl5.a.h(6, this.f411247h) + gl5.a.e(7, this.f411248i);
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
        u25 u25Var = (u25) objArr[1];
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
                    u25Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                u25Var.f411243d = aVar3.k(iIntValue);
                return 0;
            case 3:
                u25Var.f411244e = aVar3.g(iIntValue);
                return 0;
            case 4:
                u25Var.f411245f = aVar3.i(iIntValue);
                return 0;
            case 5:
                u25Var.f411246g = aVar3.i(iIntValue);
                return 0;
            case 6:
                u25Var.f411247h = aVar3.i(iIntValue);
                return 0;
            case 7:
                u25Var.f411248i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
