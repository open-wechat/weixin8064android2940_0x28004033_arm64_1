package ug1;

/* loaded from: classes2.dex */
public class v extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f372822d;

    /* renamed from: e, reason: collision with root package name */
    public String f372823e;

    /* renamed from: f, reason: collision with root package name */
    public String f372824f;

    /* renamed from: g, reason: collision with root package name */
    public String f372825g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v)) {
            return false;
        }
        v vVar = (v) fVar;
        return oy0.f.a(Integer.valueOf(this.f372822d), Integer.valueOf(vVar.f372822d)) && oy0.f.a(this.f372823e, vVar.f372823e) && oy0.f.a(this.f372824f, vVar.f372824f) && oy0.f.a(this.f372825g, vVar.f372825g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f372822d);
            String str = this.f372823e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f372824f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f372825g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f372822d) + 0;
            String str4 = this.f372823e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f372824f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f372825g;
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
        v vVar = (v) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vVar.f372822d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vVar.f372823e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vVar.f372824f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        vVar.f372825g = aVar3.k(iIntValue);
        return 0;
    }
}
