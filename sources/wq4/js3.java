package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class js3 extends yf5 {

    /* renamed from: d */
    public fr3 f402659d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f402660e;

    /* renamed from: f */
    public vi5 f402661f;

    /* renamed from: g */
    public String f402662g;

    /* renamed from: h */
    public String f402663h;

    /* renamed from: i */
    public r70 f402664i;

    /* renamed from: m */
    public boolean f402665m;

    /* renamed from: n */
    public String f402666n;

    /* renamed from: o */
    public String f402667o;

    /* renamed from: p */
    public String f402668p;

    /* renamed from: q */
    public ri6 f402669q;

    /* renamed from: r */
    public o6 f402670r;

    /* renamed from: s */
    public oj6 f402671s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof js3)) {
            return false;
        }
        js3 js3Var = (js3) fVar;
        return oy0.f.a(this.BaseResponse, js3Var.BaseResponse) && oy0.f.a(this.f402659d, js3Var.f402659d) && oy0.f.a(this.f402660e, js3Var.f402660e) && oy0.f.a(this.f402661f, js3Var.f402661f) && oy0.f.a(this.f402662g, js3Var.f402662g) && oy0.f.a(this.f402663h, js3Var.f402663h) && oy0.f.a(this.f402664i, js3Var.f402664i) && oy0.f.a(Boolean.valueOf(this.f402665m), Boolean.valueOf(js3Var.f402665m)) && oy0.f.a(this.f402666n, js3Var.f402666n) && oy0.f.a(this.f402667o, js3Var.f402667o) && oy0.f.a(this.f402668p, js3Var.f402668p) && oy0.f.a(this.f402669q, js3Var.f402669q) && oy0.f.a(this.f402670r, js3Var.f402670r) && oy0.f.a(this.f402671s, js3Var.f402671s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            fr3 fr3Var = this.f402659d;
            if (fr3Var != null) {
                aVar.i(2, fr3Var.computeSize());
                this.f402659d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f402660e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            vi5 vi5Var = this.f402661f;
            if (vi5Var != null) {
                aVar.i(4, vi5Var.computeSize());
                this.f402661f.writeFields(aVar);
            }
            String str = this.f402662g;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f402663h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            r70 r70Var = this.f402664i;
            if (r70Var != null) {
                aVar.i(7, r70Var.computeSize());
                this.f402664i.writeFields(aVar);
            }
            aVar.a(8, this.f402665m);
            String str3 = this.f402666n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f402667o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            String str5 = this.f402668p;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            ri6 ri6Var = this.f402669q;
            if (ri6Var != null) {
                aVar.i(12, ri6Var.computeSize());
                this.f402669q.writeFields(aVar);
            }
            o6 o6Var = this.f402670r;
            if (o6Var != null) {
                aVar.i(13, o6Var.computeSize());
                this.f402670r.writeFields(aVar);
            }
            oj6 oj6Var = this.f402671s;
            if (oj6Var != null) {
                aVar.i(15, oj6Var.computeSize());
                this.f402671s.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            fr3 fr3Var2 = this.f402659d;
            if (fr3Var2 != null) {
                i17 += gl5.a.i(2, fr3Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f402660e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            vi5 vi5Var2 = this.f402661f;
            if (vi5Var2 != null) {
                i17 += gl5.a.i(4, vi5Var2.computeSize());
            }
            String str6 = this.f402662g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            String str7 = this.f402663h;
            if (str7 != null) {
                i17 += gl5.a.j(6, str7);
            }
            r70 r70Var2 = this.f402664i;
            if (r70Var2 != null) {
                i17 += gl5.a.i(7, r70Var2.computeSize());
            }
            int iA = i17 + gl5.a.a(8, this.f402665m);
            String str8 = this.f402666n;
            if (str8 != null) {
                iA += gl5.a.j(9, str8);
            }
            String str9 = this.f402667o;
            if (str9 != null) {
                iA += gl5.a.j(10, str9);
            }
            String str10 = this.f402668p;
            if (str10 != null) {
                iA += gl5.a.j(11, str10);
            }
            ri6 ri6Var2 = this.f402669q;
            if (ri6Var2 != null) {
                iA += gl5.a.i(12, ri6Var2.computeSize());
            }
            o6 o6Var2 = this.f402670r;
            if (o6Var2 != null) {
                iA += gl5.a.i(13, o6Var2.computeSize());
            }
            oj6 oj6Var2 = this.f402671s;
            return oj6Var2 != null ? iA + gl5.a.i(15, oj6Var2.computeSize()) : iA;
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
        js3 js3Var = (js3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    js3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fr3 fr3Var3 = new fr3();
                    if (bArr2 != null && bArr2.length > 0) {
                        fr3Var3.parseFrom(bArr2);
                    }
                    js3Var.f402659d = fr3Var3;
                }
                return 0;
            case 3:
                js3Var.f402660e = aVar3.d(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    vi5 vi5Var3 = new vi5();
                    if (bArr3 != null && bArr3.length > 0) {
                        vi5Var3.parseFrom(bArr3);
                    }
                    js3Var.f402661f = vi5Var3;
                }
                return 0;
            case 5:
                js3Var.f402662g = aVar3.k(iIntValue);
                return 0;
            case 6:
                js3Var.f402663h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    r70 r70Var3 = new r70();
                    if (bArr4 != null && bArr4.length > 0) {
                        r70Var3.parseFrom(bArr4);
                    }
                    js3Var.f402664i = r70Var3;
                }
                return 0;
            case 8:
                js3Var.f402665m = aVar3.c(iIntValue);
                return 0;
            case 9:
                js3Var.f402666n = aVar3.k(iIntValue);
                return 0;
            case 10:
                js3Var.f402667o = aVar3.k(iIntValue);
                return 0;
            case 11:
                js3Var.f402668p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ri6 ri6Var3 = new ri6();
                    if (bArr5 != null && bArr5.length > 0) {
                        ri6Var3.parseFrom(bArr5);
                    }
                    js3Var.f402669q = ri6Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    o6 o6Var3 = new o6();
                    if (bArr6 != null && bArr6.length > 0) {
                        o6Var3.parseFrom(bArr6);
                    }
                    js3Var.f402670r = o6Var3;
                }
                return 0;
            case 14:
            default:
                return -1;
            case 15:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    oj6 oj6Var3 = new oj6();
                    if (bArr7 != null && bArr7.length > 0) {
                        oj6Var3.parseFrom(bArr7);
                    }
                    js3Var.f402671s = oj6Var3;
                }
                return 0;
        }
    }
}
