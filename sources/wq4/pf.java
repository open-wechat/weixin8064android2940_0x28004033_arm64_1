package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class pf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407326d;

    /* renamed from: e, reason: collision with root package name */
    public String f407327e;

    /* renamed from: f, reason: collision with root package name */
    public uc4 f407328f;

    /* renamed from: g, reason: collision with root package name */
    public String f407329g;

    /* renamed from: h, reason: collision with root package name */
    public String f407330h;

    /* renamed from: i, reason: collision with root package name */
    public tl3 f407331i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pf)) {
            return false;
        }
        pf pfVar = (pf) fVar;
        return oy0.f.a(Integer.valueOf(this.f407326d), Integer.valueOf(pfVar.f407326d)) && oy0.f.a(this.f407327e, pfVar.f407327e) && oy0.f.a(this.f407328f, pfVar.f407328f) && oy0.f.a(this.f407329g, pfVar.f407329g) && oy0.f.a(this.f407330h, pfVar.f407330h) && oy0.f.a(this.f407331i, pfVar.f407331i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407326d);
            String str = this.f407327e;
            if (str != null) {
                aVar.j(2, str);
            }
            uc4 uc4Var = this.f407328f;
            if (uc4Var != null) {
                aVar.i(3, uc4Var.computeSize());
                this.f407328f.writeFields(aVar);
            }
            String str2 = this.f407329g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f407330h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            tl3 tl3Var = this.f407331i;
            if (tl3Var != null) {
                aVar.i(6, tl3Var.computeSize());
                this.f407331i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407326d) + 0;
            String str4 = this.f407327e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            uc4 uc4Var2 = this.f407328f;
            if (uc4Var2 != null) {
                iE += gl5.a.i(3, uc4Var2.computeSize());
            }
            String str5 = this.f407329g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f407330h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            tl3 tl3Var2 = this.f407331i;
            return tl3Var2 != null ? iE + gl5.a.i(6, tl3Var2.computeSize()) : iE;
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
        pf pfVar = (pf) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pfVar.f407326d = aVar3.g(iIntValue);
                return 0;
            case 2:
                pfVar.f407327e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    uc4 uc4Var3 = new uc4();
                    if (bArr != null && bArr.length > 0) {
                        uc4Var3.parseFrom(bArr);
                    }
                    pfVar.f407328f = uc4Var3;
                }
                return 0;
            case 4:
                pfVar.f407329g = aVar3.k(iIntValue);
                return 0;
            case 5:
                pfVar.f407330h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    tl3 tl3Var3 = new tl3();
                    if (bArr2 != null && bArr2.length > 0) {
                        tl3Var3.parseFrom(bArr2);
                    }
                    pfVar.f407331i = tl3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
