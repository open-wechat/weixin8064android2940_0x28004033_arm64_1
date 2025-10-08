package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e46 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f397917d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f397918e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f397919f;

    /* renamed from: g, reason: collision with root package name */
    public String f397920g;

    /* renamed from: h, reason: collision with root package name */
    public String f397921h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e46)) {
            return false;
        }
        e46 e46Var = (e46) fVar;
        return oy0.f.a(this.BaseRequest, e46Var.BaseRequest) && oy0.f.a(this.f397917d, e46Var.f397917d) && oy0.f.a(this.f397918e, e46Var.f397918e) && oy0.f.a(this.f397919f, e46Var.f397919f) && oy0.f.a(this.f397920g, e46Var.f397920g) && oy0.f.a(this.f397921h, e46Var.f397921h);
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
            String str = this.f397917d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 2, this.f397918e);
            String str2 = this.f397919f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f397920g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f397921h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f397917d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iG = i17 + gl5.a.g(3, 2, this.f397918e);
            String str6 = this.f397919f;
            if (str6 != null) {
                iG += gl5.a.j(4, str6);
            }
            String str7 = this.f397920g;
            if (str7 != null) {
                iG += gl5.a.j(5, str7);
            }
            String str8 = this.f397921h;
            return str8 != null ? iG + gl5.a.j(6, str8) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f397918e.clear();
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
        e46 e46Var = (e46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    e46Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                e46Var.f397917d = aVar3.k(iIntValue);
                return 0;
            case 3:
                e46Var.f397918e.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 4:
                e46Var.f397919f = aVar3.k(iIntValue);
                return 0;
            case 5:
                e46Var.f397920g = aVar3.k(iIntValue);
                return 0;
            case 6:
                e46Var.f397921h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
