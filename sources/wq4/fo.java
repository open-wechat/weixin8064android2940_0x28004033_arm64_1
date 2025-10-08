package wq4;

/* loaded from: classes10.dex */
public class fo extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f399230d;

    /* renamed from: e */
    public String f399231e;

    /* renamed from: f */
    public String f399232f;

    /* renamed from: g */
    public String f399233g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fo)) {
            return false;
        }
        fo foVar = (fo) fVar;
        return oy0.f.a(Integer.valueOf(this.f399230d), Integer.valueOf(foVar.f399230d)) && oy0.f.a(this.f399231e, foVar.f399231e) && oy0.f.a(this.f399232f, foVar.f399232f) && oy0.f.a(this.f399233g, foVar.f399233g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399230d);
            String str = this.f399231e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399232f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399233g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399230d) + 0;
            String str4 = this.f399231e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f399232f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f399233g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        fo foVar = (fo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            foVar.f399230d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            foVar.f399231e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            foVar.f399232f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        foVar.f399233g = aVar3.k(iIntValue);
        return 0;
    }
}
