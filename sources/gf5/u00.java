package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class u00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244821d;

    /* renamed from: e, reason: collision with root package name */
    public long f244822e;

    /* renamed from: f, reason: collision with root package name */
    public long f244823f;

    /* renamed from: g, reason: collision with root package name */
    public e30 f244824g;

    /* renamed from: h, reason: collision with root package name */
    public String f244825h;

    /* renamed from: i, reason: collision with root package name */
    public String f244826i;

    /* renamed from: m, reason: collision with root package name */
    public String f244827m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f244828n = new boolean[8];

    static {
        new u00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u00 parseFrom(byte[] bArr) {
        return (u00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u00)) {
            return false;
        }
        u00 u00Var = (u00) fVar;
        return oy0.f.a(this.f244821d, u00Var.f244821d) && oy0.f.a(Long.valueOf(this.f244822e), Long.valueOf(u00Var.f244822e)) && oy0.f.a(Long.valueOf(this.f244823f), Long.valueOf(u00Var.f244823f)) && oy0.f.a(this.f244824g, u00Var.f244824g) && oy0.f.a(this.f244825h, u00Var.f244825h) && oy0.f.a(this.f244826i, u00Var.f244826i) && oy0.f.a(this.f244827m, u00Var.f244827m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244828n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244821d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244822e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f244823f);
            }
            e30 e30Var = this.f244824g;
            if (e30Var != null && zArr[4]) {
                aVar.i(4, e30Var.computeSize());
                this.f244824g.writeFields(aVar);
            }
            String str2 = this.f244825h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f244826i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f244827m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f244821d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            if (zArr[2]) {
                iJ += gl5.a.h(2, this.f244822e);
            }
            if (zArr[3]) {
                iJ += gl5.a.h(3, this.f244823f);
            }
            e30 e30Var2 = this.f244824g;
            if (e30Var2 != null && zArr[4]) {
                iJ += gl5.a.i(4, e30Var2.computeSize());
            }
            String str6 = this.f244825h;
            if (str6 != null && zArr[5]) {
                iJ += gl5.a.j(5, str6);
            }
            String str7 = this.f244826i;
            if (str7 != null && zArr[6]) {
                iJ += gl5.a.j(6, str7);
            }
            String str8 = this.f244827m;
            return (str8 == null || !zArr[7]) ? iJ : iJ + gl5.a.j(7, str8);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f244821d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244822e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244823f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e30 e30Var3 = new e30();
                    if (bArr != null && bArr.length > 0) {
                        e30Var3.parseFrom(bArr);
                    }
                    this.f244824g = e30Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f244825h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244826i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244827m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
