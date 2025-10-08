package im;

import com.tencent.mm.protobuf.f;

/* loaded from: classes7.dex */
public class a extends f {

    /* renamed from: d, reason: collision with root package name */
    public String f270827d;

    /* renamed from: e, reason: collision with root package name */
    public String f270828e;

    /* renamed from: f, reason: collision with root package name */
    public String f270829f;

    /* renamed from: g, reason: collision with root package name */
    public long f270830g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f270827d, aVar.f270827d) && oy0.f.a(this.f270828e, aVar.f270828e) && oy0.f.a(this.f270829f, aVar.f270829f) && oy0.f.a(Long.valueOf(this.f270830g), Long.valueOf(aVar.f270830g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f270827d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f270828e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f270829f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f270830g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f270827d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f270828e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f270829f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.h(4, this.f270830g);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aVar4.f270827d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            aVar4.f270828e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            aVar4.f270829f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        aVar4.f270830g = aVar3.i(iIntValue);
        return 0;
    }
}
