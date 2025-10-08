package u;

import com.tencent.mm.protobuf.f;

/* loaded from: classes15.dex */
public class b extends f {

    /* renamed from: q2, reason: collision with root package name */
    public String f368531q2;

    /* renamed from: r2, reason: collision with root package name */
    public String f368532r2;

    /* renamed from: s2, reason: collision with root package name */
    public long f368533s2;

    /* renamed from: t2, reason: collision with root package name */
    public final boolean[] f368534t2 = new boolean[4];

    static {
        new b();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f368531q2, bVar.f368531q2) && oy0.f.a(this.f368532r2, bVar.f368532r2) && oy0.f.a(Long.valueOf(this.f368533s2), Long.valueOf(bVar.f368533s2));
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new b();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f368534t2;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f368531q2;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f368532r2;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.h(3, this.f368533s2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f368531q2;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f368532r2;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            return zArr[3] ? iJ + gl5.a.h(3, this.f368533s2) : iJ;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f368531q2 = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f368532r2 = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f368533s2 = aVar3.i(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public f parseFrom(byte[] bArr) {
        return (b) super.parseFrom(bArr);
    }
}
