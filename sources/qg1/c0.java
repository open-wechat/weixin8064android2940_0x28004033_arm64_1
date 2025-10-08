package qg1;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class c0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336733d;

    /* renamed from: e, reason: collision with root package name */
    public long f336734e;

    /* renamed from: f, reason: collision with root package name */
    public long f336735f;

    /* renamed from: g, reason: collision with root package name */
    public String f336736g;

    /* renamed from: h, reason: collision with root package name */
    public String f336737h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f336738i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) fVar;
        return oy0.f.a(this.f336733d, c0Var.f336733d) && oy0.f.a(Long.valueOf(this.f336734e), Long.valueOf(c0Var.f336734e)) && oy0.f.a(Long.valueOf(this.f336735f), Long.valueOf(c0Var.f336735f)) && oy0.f.a(this.f336736g, c0Var.f336736g) && oy0.f.a(this.f336737h, c0Var.f336737h) && oy0.f.a(this.f336738i, c0Var.f336738i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f336738i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336733d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f336734e);
            aVar.h(3, this.f336735f);
            String str2 = this.f336736g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f336737h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.g(6, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f336733d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.h(2, this.f336734e) + gl5.a.h(3, this.f336735f);
            String str5 = this.f336736g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f336737h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            return iJ + gl5.a.g(6, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        c0 c0Var = (c0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                c0Var.f336733d = aVar3.k(iIntValue);
                return 0;
            case 2:
                c0Var.f336734e = aVar3.i(iIntValue);
                return 0;
            case 3:
                c0Var.f336735f = aVar3.i(iIntValue);
                return 0;
            case 4:
                c0Var.f336736g = aVar3.k(iIntValue);
                return 0;
            case 5:
                c0Var.f336737h = aVar3.k(iIntValue);
                return 0;
            case 6:
                c0Var.f336738i.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
