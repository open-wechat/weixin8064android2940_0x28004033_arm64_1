package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416223d;

    /* renamed from: e, reason: collision with root package name */
    public long f416224e;

    /* renamed from: f, reason: collision with root package name */
    public String f416225f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f416226g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public long f416227h;

    /* renamed from: i, reason: collision with root package name */
    public int f416228i;

    /* renamed from: m, reason: collision with root package name */
    public String f416229m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zm6)) {
            return false;
        }
        zm6 zm6Var = (zm6) fVar;
        return oy0.f.a(this.f416223d, zm6Var.f416223d) && oy0.f.a(Long.valueOf(this.f416224e), Long.valueOf(zm6Var.f416224e)) && oy0.f.a(this.f416225f, zm6Var.f416225f) && oy0.f.a(this.f416226g, zm6Var.f416226g) && oy0.f.a(Long.valueOf(this.f416227h), Long.valueOf(zm6Var.f416227h)) && oy0.f.a(Integer.valueOf(this.f416228i), Integer.valueOf(zm6Var.f416228i)) && oy0.f.a(this.f416229m, zm6Var.f416229m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416223d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f416224e);
            String str2 = this.f416225f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, this.f416226g);
            aVar.h(5, this.f416227h);
            aVar.e(6, this.f416228i);
            String str3 = this.f416229m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f416223d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.h(2, this.f416224e);
            String str5 = this.f416225f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            int iG = iJ + gl5.a.g(4, 8, this.f416226g) + gl5.a.h(5, this.f416227h) + gl5.a.e(6, this.f416228i);
            String str6 = this.f416229m;
            return str6 != null ? iG + gl5.a.j(7, str6) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f416226g.clear();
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
        zm6 zm6Var = (zm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zm6Var.f416223d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zm6Var.f416224e = aVar3.i(iIntValue);
                return 0;
            case 3:
                zm6Var.f416225f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    on6 on6Var = new on6();
                    if (bArr2 != null && bArr2.length > 0) {
                        on6Var.parseFrom(bArr2);
                    }
                    zm6Var.f416226g.add(on6Var);
                }
                return 0;
            case 5:
                zm6Var.f416227h = aVar3.i(iIntValue);
                return 0;
            case 6:
                zm6Var.f416228i = aVar3.g(iIntValue);
                return 0;
            case 7:
                zm6Var.f416229m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
