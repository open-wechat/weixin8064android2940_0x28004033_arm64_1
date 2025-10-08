package wq4;

/* loaded from: classes2.dex */
public class lx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404487d;

    /* renamed from: e, reason: collision with root package name */
    public String f404488e;

    /* renamed from: f, reason: collision with root package name */
    public String f404489f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f404490g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lx)) {
            return false;
        }
        lx lxVar = (lx) fVar;
        return oy0.f.a(this.f404487d, lxVar.f404487d) && oy0.f.a(this.f404488e, lxVar.f404488e) && oy0.f.a(this.f404489f, lxVar.f404489f) && oy0.f.a(Boolean.valueOf(this.f404490g), Boolean.valueOf(lxVar.f404490g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404487d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404488e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404489f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f404490g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f404487d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f404488e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f404489f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.a(4, this.f404490g);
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
        lx lxVar = (lx) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lxVar.f404487d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lxVar.f404488e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            lxVar.f404489f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        lxVar.f404490g = aVar3.c(iIntValue);
        return 0;
    }
}
