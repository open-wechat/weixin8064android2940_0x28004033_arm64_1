package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u16 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411227d;

    /* renamed from: e, reason: collision with root package name */
    public String f411228e;

    /* renamed from: f, reason: collision with root package name */
    public int f411229f;

    /* renamed from: g, reason: collision with root package name */
    public long f411230g;

    /* renamed from: h, reason: collision with root package name */
    public long f411231h;

    /* renamed from: i, reason: collision with root package name */
    public int f411232i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u16)) {
            return false;
        }
        u16 u16Var = (u16) fVar;
        return oy0.f.a(this.BaseRequest, u16Var.BaseRequest) && oy0.f.a(this.f411227d, u16Var.f411227d) && oy0.f.a(this.f411228e, u16Var.f411228e) && oy0.f.a(Integer.valueOf(this.f411229f), Integer.valueOf(u16Var.f411229f)) && oy0.f.a(Long.valueOf(this.f411230g), Long.valueOf(u16Var.f411230g)) && oy0.f.a(Long.valueOf(this.f411231h), Long.valueOf(u16Var.f411231h)) && oy0.f.a(Integer.valueOf(this.f411232i), Integer.valueOf(u16Var.f411232i));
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
            String str = this.f411227d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f411228e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f411229f);
            aVar.h(5, this.f411230g);
            aVar.h(6, this.f411231h);
            aVar.e(7, this.f411232i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f411227d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f411228e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.e(4, this.f411229f) + gl5.a.h(5, this.f411230g) + gl5.a.h(6, this.f411231h) + gl5.a.e(7, this.f411232i);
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
        u16 u16Var = (u16) objArr[1];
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
                    u16Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                u16Var.f411227d = aVar3.k(iIntValue);
                return 0;
            case 3:
                u16Var.f411228e = aVar3.k(iIntValue);
                return 0;
            case 4:
                u16Var.f411229f = aVar3.g(iIntValue);
                return 0;
            case 5:
                u16Var.f411230g = aVar3.i(iIntValue);
                return 0;
            case 6:
                u16Var.f411231h = aVar3.i(iIntValue);
                return 0;
            case 7:
                u16Var.f411232i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
