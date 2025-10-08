package of3;

/* loaded from: classes8.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f319332d;

    /* renamed from: e */
    public String f319333e;

    /* renamed from: f */
    public int f319334f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(Integer.valueOf(this.f319332d), Integer.valueOf(eVar.f319332d)) && oy0.f.a(this.f319333e, eVar.f319333e) && oy0.f.a(Integer.valueOf(this.f319334f), Integer.valueOf(eVar.f319334f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f319332d);
            String str = this.f319333e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f319334f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f319332d) + 0;
            String str2 = this.f319333e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f319334f);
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eVar.f319332d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eVar.f319333e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        eVar.f319334f = aVar3.g(iIntValue);
        return 0;
    }
}
