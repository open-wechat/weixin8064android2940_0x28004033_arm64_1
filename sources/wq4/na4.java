package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class na4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f405535d;

    /* renamed from: e, reason: collision with root package name */
    public long f405536e;

    /* renamed from: f, reason: collision with root package name */
    public String f405537f;

    /* renamed from: g, reason: collision with root package name */
    public l35 f405538g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f405539h;

    /* renamed from: i, reason: collision with root package name */
    public long f405540i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof na4)) {
            return false;
        }
        na4 na4Var = (na4) fVar;
        return oy0.f.a(Long.valueOf(this.f405535d), Long.valueOf(na4Var.f405535d)) && oy0.f.a(Long.valueOf(this.f405536e), Long.valueOf(na4Var.f405536e)) && oy0.f.a(this.f405537f, na4Var.f405537f) && oy0.f.a(this.f405538g, na4Var.f405538g) && oy0.f.a(Boolean.valueOf(this.f405539h), Boolean.valueOf(na4Var.f405539h)) && oy0.f.a(Long.valueOf(this.f405540i), Long.valueOf(na4Var.f405540i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405535d);
            aVar.h(2, this.f405536e);
            String str = this.f405537f;
            if (str != null) {
                aVar.j(3, str);
            }
            l35 l35Var = this.f405538g;
            if (l35Var != null) {
                aVar.i(4, l35Var.computeSize());
                this.f405538g.writeFields(aVar);
            }
            aVar.a(5, this.f405539h);
            aVar.h(6, this.f405540i);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f405535d) + 0 + gl5.a.h(2, this.f405536e);
            String str2 = this.f405537f;
            if (str2 != null) {
                iH += gl5.a.j(3, str2);
            }
            l35 l35Var2 = this.f405538g;
            if (l35Var2 != null) {
                iH += gl5.a.i(4, l35Var2.computeSize());
            }
            return iH + gl5.a.a(5, this.f405539h) + gl5.a.h(6, this.f405540i);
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
        na4 na4Var = (na4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                na4Var.f405535d = aVar3.i(iIntValue);
                return 0;
            case 2:
                na4Var.f405536e = aVar3.i(iIntValue);
                return 0;
            case 3:
                na4Var.f405537f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l35 l35Var3 = new l35();
                    if (bArr != null && bArr.length > 0) {
                        l35Var3.parseFrom(bArr);
                    }
                    na4Var.f405538g = l35Var3;
                }
                return 0;
            case 5:
                na4Var.f405539h = aVar3.c(iIntValue);
                return 0;
            case 6:
                na4Var.f405540i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
