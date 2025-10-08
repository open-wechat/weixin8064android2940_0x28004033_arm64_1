package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411198d;

    /* renamed from: e, reason: collision with root package name */
    public long f411199e;

    /* renamed from: f, reason: collision with root package name */
    public int f411200f;

    /* renamed from: g, reason: collision with root package name */
    public String f411201g;

    /* renamed from: h, reason: collision with root package name */
    public String f411202h;

    /* renamed from: i, reason: collision with root package name */
    public String f411203i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(this.BaseRequest, uVar.BaseRequest) && oy0.f.a(this.f411198d, uVar.f411198d) && oy0.f.a(Long.valueOf(this.f411199e), Long.valueOf(uVar.f411199e)) && oy0.f.a(Integer.valueOf(this.f411200f), Integer.valueOf(uVar.f411200f)) && oy0.f.a(this.f411201g, uVar.f411201g) && oy0.f.a(this.f411202h, uVar.f411202h) && oy0.f.a(this.f411203i, uVar.f411203i);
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
            String str = this.f411198d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f411199e);
            aVar.e(4, this.f411200f);
            String str2 = this.f411201g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f411202h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f411203i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f411198d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iH = i17 + gl5.a.h(3, this.f411199e) + gl5.a.e(4, this.f411200f);
            String str6 = this.f411201g;
            if (str6 != null) {
                iH += gl5.a.j(5, str6);
            }
            String str7 = this.f411202h;
            if (str7 != null) {
                iH += gl5.a.j(6, str7);
            }
            String str8 = this.f411203i;
            return str8 != null ? iH + gl5.a.j(7, str8) : iH;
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
        u uVar = (u) objArr[1];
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
                    uVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                uVar.f411198d = aVar3.k(iIntValue);
                return 0;
            case 3:
                uVar.f411199e = aVar3.i(iIntValue);
                return 0;
            case 4:
                uVar.f411200f = aVar3.g(iIntValue);
                return 0;
            case 5:
                uVar.f411201g = aVar3.k(iIntValue);
                return 0;
            case 6:
                uVar.f411202h = aVar3.k(iIntValue);
                return 0;
            case 7:
                uVar.f411203i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
