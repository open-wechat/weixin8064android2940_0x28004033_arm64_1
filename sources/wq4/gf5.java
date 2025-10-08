package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gf5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399860d;

    /* renamed from: e, reason: collision with root package name */
    public int f399861e;

    /* renamed from: f, reason: collision with root package name */
    public int f399862f;

    /* renamed from: g, reason: collision with root package name */
    public long f399863g;

    /* renamed from: h, reason: collision with root package name */
    public int f399864h;

    /* renamed from: i, reason: collision with root package name */
    public String f399865i;

    /* renamed from: m, reason: collision with root package name */
    public int f399866m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gf5)) {
            return false;
        }
        gf5 gf5Var = (gf5) fVar;
        return oy0.f.a(this.BaseRequest, gf5Var.BaseRequest) && oy0.f.a(this.f399860d, gf5Var.f399860d) && oy0.f.a(Integer.valueOf(this.f399861e), Integer.valueOf(gf5Var.f399861e)) && oy0.f.a(Integer.valueOf(this.f399862f), Integer.valueOf(gf5Var.f399862f)) && oy0.f.a(Long.valueOf(this.f399863g), Long.valueOf(gf5Var.f399863g)) && oy0.f.a(Integer.valueOf(this.f399864h), Integer.valueOf(gf5Var.f399864h)) && oy0.f.a(this.f399865i, gf5Var.f399865i) && oy0.f.a(Integer.valueOf(this.f399866m), Integer.valueOf(gf5Var.f399866m));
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
            String str = this.f399860d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f399861e);
            aVar.e(4, this.f399862f);
            aVar.h(5, this.f399863g);
            aVar.e(6, this.f399864h);
            String str2 = this.f399865i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f399866m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f399860d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f399861e) + gl5.a.e(4, this.f399862f) + gl5.a.h(5, this.f399863g) + gl5.a.e(6, this.f399864h);
            String str4 = this.f399865i;
            if (str4 != null) {
                iE += gl5.a.j(7, str4);
            }
            return iE + gl5.a.e(8, this.f399866m);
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
        gf5 gf5Var = (gf5) objArr[1];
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
                    gf5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gf5Var.f399860d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gf5Var.f399861e = aVar3.g(iIntValue);
                return 0;
            case 4:
                gf5Var.f399862f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gf5Var.f399863g = aVar3.i(iIntValue);
                return 0;
            case 6:
                gf5Var.f399864h = aVar3.g(iIntValue);
                return 0;
            case 7:
                gf5Var.f399865i = aVar3.k(iIntValue);
                return 0;
            case 8:
                gf5Var.f399866m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
