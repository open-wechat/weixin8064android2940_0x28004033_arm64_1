package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class xs1 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f414608e;

    /* renamed from: f, reason: collision with root package name */
    public long f414609f;

    /* renamed from: g, reason: collision with root package name */
    public long f414610g;

    /* renamed from: h, reason: collision with root package name */
    public String f414611h;

    /* renamed from: i, reason: collision with root package name */
    public String f414612i;

    /* renamed from: m, reason: collision with root package name */
    public String f414613m;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f414607d = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f414614n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xs1)) {
            return false;
        }
        xs1 xs1Var = (xs1) fVar;
        return oy0.f.a(this.f414607d, xs1Var.f414607d) && oy0.f.a(this.f414608e, xs1Var.f414608e) && oy0.f.a(Long.valueOf(this.f414609f), Long.valueOf(xs1Var.f414609f)) && oy0.f.a(Long.valueOf(this.f414610g), Long.valueOf(xs1Var.f414610g)) && oy0.f.a(this.f414611h, xs1Var.f414611h) && oy0.f.a(this.f414612i, xs1Var.f414612i) && oy0.f.a(this.f414613m, xs1Var.f414613m) && oy0.f.a(this.f414614n, xs1Var.f414614n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414614n;
        LinkedList linkedList2 = this.f414607d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            String str = this.f414608e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f414609f);
            aVar.h(4, this.f414610g);
            String str2 = this.f414611h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f414612i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f414613m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.g(8, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0;
            String str5 = this.f414608e;
            if (str5 != null) {
                iG += gl5.a.j(2, str5);
            }
            int iH = iG + gl5.a.h(3, this.f414609f) + gl5.a.h(4, this.f414610g);
            String str6 = this.f414611h;
            if (str6 != null) {
                iH += gl5.a.j(5, str6);
            }
            String str7 = this.f414612i;
            if (str7 != null) {
                iH += gl5.a.j(6, str7);
            }
            String str8 = this.f414613m;
            if (str8 != null) {
                iH += gl5.a.j(7, str8);
            }
            return iH + gl5.a.g(8, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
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
        xs1 xs1Var = (xs1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    hb4 hb4Var = new hb4();
                    if (bArr2 != null && bArr2.length > 0) {
                        hb4Var.parseFrom(bArr2);
                    }
                    xs1Var.f414607d.add(hb4Var);
                }
                return 0;
            case 2:
                xs1Var.f414608e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xs1Var.f414609f = aVar3.i(iIntValue);
                return 0;
            case 4:
                xs1Var.f414610g = aVar3.i(iIntValue);
                return 0;
            case 5:
                xs1Var.f414611h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xs1Var.f414612i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xs1Var.f414613m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ua4 ua4Var = new ua4();
                    if (bArr3 != null && bArr3.length > 0) {
                        ua4Var.parseFrom(bArr3);
                    }
                    xs1Var.f414614n.add(ua4Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
