package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xg4 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414309e;

    /* renamed from: f, reason: collision with root package name */
    public int f414310f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414311g;

    /* renamed from: h, reason: collision with root package name */
    public ni2 f414312h;

    /* renamed from: i, reason: collision with root package name */
    public String f414313i;

    /* renamed from: o, reason: collision with root package name */
    public sw1 f414316o;

    /* renamed from: p, reason: collision with root package name */
    public lo2 f414317p;

    /* renamed from: r, reason: collision with root package name */
    public String f414319r;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f414308d = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f414314m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f414315n = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f414318q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xg4)) {
            return false;
        }
        xg4 xg4Var = (xg4) fVar;
        return oy0.f.a(this.BaseResponse, xg4Var.BaseResponse) && oy0.f.a(this.f414308d, xg4Var.f414308d) && oy0.f.a(this.f414309e, xg4Var.f414309e) && oy0.f.a(Integer.valueOf(this.f414310f), Integer.valueOf(xg4Var.f414310f)) && oy0.f.a(this.f414311g, xg4Var.f414311g) && oy0.f.a(this.f414312h, xg4Var.f414312h) && oy0.f.a(this.f414313i, xg4Var.f414313i) && oy0.f.a(this.f414314m, xg4Var.f414314m) && oy0.f.a(this.f414315n, xg4Var.f414315n) && oy0.f.a(this.f414316o, xg4Var.f414316o) && oy0.f.a(this.f414317p, xg4Var.f414317p) && oy0.f.a(this.f414318q, xg4Var.f414318q) && oy0.f.a(this.f414319r, xg4Var.f414319r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414318q;
        LinkedList linkedList2 = this.f414315n;
        LinkedList linkedList3 = this.f414314m;
        LinkedList linkedList4 = this.f414308d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList4);
            com.tencent.mm.protobuf.g gVar = this.f414309e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f414310f);
            com.tencent.mm.protobuf.g gVar2 = this.f414311g;
            if (gVar2 != null) {
                aVar.b(5, gVar2);
            }
            ni2 ni2Var = this.f414312h;
            if (ni2Var != null) {
                aVar.i(6, ni2Var.computeSize());
                this.f414312h.writeFields(aVar);
            }
            String str = this.f414313i;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.g(8, 8, linkedList3);
            aVar.g(9, 8, linkedList2);
            sw1 sw1Var = this.f414316o;
            if (sw1Var != null) {
                aVar.i(10, sw1Var.computeSize());
                this.f414316o.writeFields(aVar);
            }
            lo2 lo2Var = this.f414317p;
            if (lo2Var != null) {
                aVar.i(11, lo2Var.computeSize());
                this.f414317p.writeFields(aVar);
            }
            aVar.g(12, 7, linkedList);
            String str2 = this.f414319r;
            if (str2 != null) {
                aVar.j(100, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.g(2, 8, linkedList4);
            com.tencent.mm.protobuf.g gVar3 = this.f414309e;
            if (gVar3 != null) {
                i17 += gl5.a.b(3, gVar3);
            }
            int iE = i17 + gl5.a.e(4, this.f414310f);
            com.tencent.mm.protobuf.g gVar4 = this.f414311g;
            if (gVar4 != null) {
                iE += gl5.a.b(5, gVar4);
            }
            ni2 ni2Var2 = this.f414312h;
            if (ni2Var2 != null) {
                iE += gl5.a.i(6, ni2Var2.computeSize());
            }
            String str3 = this.f414313i;
            if (str3 != null) {
                iE += gl5.a.j(7, str3);
            }
            int iG = iE + gl5.a.g(8, 8, linkedList3) + gl5.a.g(9, 8, linkedList2);
            sw1 sw1Var2 = this.f414316o;
            if (sw1Var2 != null) {
                iG += gl5.a.i(10, sw1Var2.computeSize());
            }
            lo2 lo2Var2 = this.f414317p;
            if (lo2Var2 != null) {
                iG += gl5.a.i(11, lo2Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(12, 7, linkedList);
            String str4 = this.f414319r;
            return str4 != null ? iG2 + gl5.a.j(100, str4) : iG2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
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
        xg4 xg4Var = (xg4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            xg4Var.f414319r = aVar3.k(iIntValue);
            return 0;
        }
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
                    xg4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    FinderObject finderObject = new FinderObject();
                    if (bArr3 != null && bArr3.length > 0) {
                        finderObject.parseFrom(bArr3);
                    }
                    xg4Var.f414308d.add(finderObject);
                }
                return 0;
            case 3:
                xg4Var.f414309e = aVar3.d(iIntValue);
                return 0;
            case 4:
                xg4Var.f414310f = aVar3.g(iIntValue);
                return 0;
            case 5:
                xg4Var.f414311g = aVar3.d(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ni2 ni2Var3 = new ni2();
                    if (bArr4 != null && bArr4.length > 0) {
                        ni2Var3.parseFrom(bArr4);
                    }
                    xg4Var.f414312h = ni2Var3;
                }
                return 0;
            case 7:
                xg4Var.f414313i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    go2 go2Var = new go2();
                    if (bArr5 != null && bArr5.length > 0) {
                        go2Var.parseFrom(bArr5);
                    }
                    xg4Var.f414314m.add(go2Var);
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    ap2 ap2Var = new ap2();
                    if (bArr6 != null && bArr6.length > 0) {
                        ap2Var.parseFrom(bArr6);
                    }
                    xg4Var.f414315n.add(ap2Var);
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    sw1 sw1Var3 = new sw1();
                    if (bArr7 != null && bArr7.length > 0) {
                        sw1Var3.parseFrom(bArr7);
                    }
                    xg4Var.f414316o = sw1Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    lo2 lo2Var3 = new lo2();
                    if (bArr8 != null && bArr8.length > 0) {
                        lo2Var3.parseFrom(bArr8);
                    }
                    xg4Var.f414317p = lo2Var3;
                }
                return 0;
            case 12:
                xg4Var.f414318q.add(Boolean.valueOf(aVar3.c(iIntValue)));
                return 0;
            default:
                return -1;
        }
    }
}
