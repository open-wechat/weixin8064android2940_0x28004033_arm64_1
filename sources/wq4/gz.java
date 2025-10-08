package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class gz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400402d;

    /* renamed from: e, reason: collision with root package name */
    public String f400403e;

    /* renamed from: f, reason: collision with root package name */
    public kt3 f400404f;

    /* renamed from: g, reason: collision with root package name */
    public kt3 f400405g;

    /* renamed from: h, reason: collision with root package name */
    public String f400406h;

    /* renamed from: i, reason: collision with root package name */
    public String f400407i;

    /* renamed from: m, reason: collision with root package name */
    public int f400408m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gz)) {
            return false;
        }
        gz gzVar = (gz) fVar;
        return oy0.f.a(this.f400402d, gzVar.f400402d) && oy0.f.a(this.f400403e, gzVar.f400403e) && oy0.f.a(this.f400404f, gzVar.f400404f) && oy0.f.a(this.f400405g, gzVar.f400405g) && oy0.f.a(this.f400406h, gzVar.f400406h) && oy0.f.a(this.f400407i, gzVar.f400407i) && oy0.f.a(Integer.valueOf(this.f400408m), Integer.valueOf(gzVar.f400408m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400402d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400403e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            kt3 kt3Var = this.f400404f;
            if (kt3Var != null) {
                aVar.i(3, kt3Var.computeSize());
                this.f400404f.writeFields(aVar);
            }
            kt3 kt3Var2 = this.f400405g;
            if (kt3Var2 != null) {
                aVar.i(4, kt3Var2.computeSize());
                this.f400405g.writeFields(aVar);
            }
            String str3 = this.f400406h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f400407i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f400408m);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f400402d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f400403e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            kt3 kt3Var3 = this.f400404f;
            if (kt3Var3 != null) {
                iJ += gl5.a.i(3, kt3Var3.computeSize());
            }
            kt3 kt3Var4 = this.f400405g;
            if (kt3Var4 != null) {
                iJ += gl5.a.i(4, kt3Var4.computeSize());
            }
            String str7 = this.f400406h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            String str8 = this.f400407i;
            if (str8 != null) {
                iJ += gl5.a.j(6, str8);
            }
            return iJ + gl5.a.e(7, this.f400408m);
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
        gz gzVar = (gz) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gzVar.f400402d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gzVar.f400403e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kt3 kt3Var5 = new kt3();
                    if (bArr != null && bArr.length > 0) {
                        kt3Var5.parseFrom(bArr);
                    }
                    gzVar.f400404f = kt3Var5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    kt3 kt3Var6 = new kt3();
                    if (bArr2 != null && bArr2.length > 0) {
                        kt3Var6.parseFrom(bArr2);
                    }
                    gzVar.f400405g = kt3Var6;
                }
                return 0;
            case 5:
                gzVar.f400406h = aVar3.k(iIntValue);
                return 0;
            case 6:
                gzVar.f400407i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gzVar.f400408m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
