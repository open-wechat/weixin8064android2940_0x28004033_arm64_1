package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class cc6 extends yf5 {

    /* renamed from: d */
    public int f396315d;

    /* renamed from: e */
    public String f396316e;

    /* renamed from: f */
    public String f396317f;

    /* renamed from: g */
    public String f396318g;

    /* renamed from: h */
    public int f396319h;

    /* renamed from: i */
    public final LinkedList f396320i = new LinkedList();

    /* renamed from: m */
    public kt3 f396321m;

    /* renamed from: n */
    public String f396322n;

    /* renamed from: o */
    public fl4 f396323o;

    /* renamed from: p */
    public boolean f396324p;

    /* renamed from: q */
    public y30 f396325q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cc6)) {
            return false;
        }
        cc6 cc6Var = (cc6) fVar;
        return oy0.f.a(this.BaseResponse, cc6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f396315d), Integer.valueOf(cc6Var.f396315d)) && oy0.f.a(this.f396316e, cc6Var.f396316e) && oy0.f.a(this.f396317f, cc6Var.f396317f) && oy0.f.a(this.f396318g, cc6Var.f396318g) && oy0.f.a(Integer.valueOf(this.f396319h), Integer.valueOf(cc6Var.f396319h)) && oy0.f.a(this.f396320i, cc6Var.f396320i) && oy0.f.a(this.f396321m, cc6Var.f396321m) && oy0.f.a(this.f396322n, cc6Var.f396322n) && oy0.f.a(this.f396323o, cc6Var.f396323o) && oy0.f.a(Boolean.valueOf(this.f396324p), Boolean.valueOf(cc6Var.f396324p)) && oy0.f.a(this.f396325q, cc6Var.f396325q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396320i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f396315d);
            String str = this.f396316e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f396317f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396318g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f396319h);
            aVar.g(7, 8, linkedList);
            kt3 kt3Var = this.f396321m;
            if (kt3Var != null) {
                aVar.i(8, kt3Var.computeSize());
                this.f396321m.writeFields(aVar);
            }
            String str4 = this.f396322n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            fl4 fl4Var = this.f396323o;
            if (fl4Var != null) {
                aVar.i(10, fl4Var.computeSize());
                this.f396323o.writeFields(aVar);
            }
            aVar.a(11, this.f396324p);
            y30 y30Var = this.f396325q;
            if (y30Var == null) {
                return 0;
            }
            aVar.i(12, y30Var.computeSize());
            this.f396325q.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f396315d);
            String str5 = this.f396316e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f396317f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f396318g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            int iE = i17 + gl5.a.e(6, this.f396319h) + gl5.a.g(7, 8, linkedList);
            kt3 kt3Var2 = this.f396321m;
            if (kt3Var2 != null) {
                iE += gl5.a.i(8, kt3Var2.computeSize());
            }
            String str8 = this.f396322n;
            if (str8 != null) {
                iE += gl5.a.j(9, str8);
            }
            fl4 fl4Var2 = this.f396323o;
            if (fl4Var2 != null) {
                iE += gl5.a.i(10, fl4Var2.computeSize());
            }
            int iA = iE + gl5.a.a(11, this.f396324p);
            y30 y30Var2 = this.f396325q;
            return y30Var2 != null ? iA + gl5.a.i(12, y30Var2.computeSize()) : iA;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        cc6 cc6Var = (cc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    cc6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                cc6Var.f396315d = aVar3.g(iIntValue);
                return 0;
            case 3:
                cc6Var.f396316e = aVar3.k(iIntValue);
                return 0;
            case 4:
                cc6Var.f396317f = aVar3.k(iIntValue);
                return 0;
            case 5:
                cc6Var.f396318g = aVar3.k(iIntValue);
                return 0;
            case 6:
                cc6Var.f396319h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    kt3 kt3Var3 = new kt3();
                    if (bArr3 != null && bArr3.length > 0) {
                        kt3Var3.parseFrom(bArr3);
                    }
                    cc6Var.f396320i.add(kt3Var3);
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    kt3 kt3Var4 = new kt3();
                    if (bArr4 != null && bArr4.length > 0) {
                        kt3Var4.parseFrom(bArr4);
                    }
                    cc6Var.f396321m = kt3Var4;
                }
                return 0;
            case 9:
                cc6Var.f396322n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    fl4 fl4Var3 = new fl4();
                    if (bArr5 != null && bArr5.length > 0) {
                        fl4Var3.parseFrom(bArr5);
                    }
                    cc6Var.f396323o = fl4Var3;
                }
                return 0;
            case 11:
                cc6Var.f396324p = aVar3.c(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    y30 y30Var3 = new y30();
                    if (bArr6 != null && bArr6.length > 0) {
                        y30Var3.parseFrom(bArr6);
                    }
                    cc6Var.f396325q = y30Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
