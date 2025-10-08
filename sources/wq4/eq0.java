package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class eq0 extends yf5 {

    /* renamed from: e */
    public FinderContact f398385e;

    /* renamed from: f */
    public int f398386f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f398387g;

    /* renamed from: h */
    public int f398388h;

    /* renamed from: m */
    public e54 f398390m;

    /* renamed from: n */
    public ts0 f398391n;

    /* renamed from: o */
    public long f398392o;

    /* renamed from: p */
    public g81 f398393p;

    /* renamed from: q */
    public g81 f398394q;

    /* renamed from: d */
    public final LinkedList f398384d = new LinkedList();

    /* renamed from: i */
    public final LinkedList f398389i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eq0)) {
            return false;
        }
        eq0 eq0Var = (eq0) fVar;
        return oy0.f.a(this.BaseResponse, eq0Var.BaseResponse) && oy0.f.a(this.f398384d, eq0Var.f398384d) && oy0.f.a(this.f398385e, eq0Var.f398385e) && oy0.f.a(Integer.valueOf(this.f398386f), Integer.valueOf(eq0Var.f398386f)) && oy0.f.a(this.f398387g, eq0Var.f398387g) && oy0.f.a(Integer.valueOf(this.f398388h), Integer.valueOf(eq0Var.f398388h)) && oy0.f.a(this.f398389i, eq0Var.f398389i) && oy0.f.a(this.f398390m, eq0Var.f398390m) && oy0.f.a(this.f398391n, eq0Var.f398391n) && oy0.f.a(Long.valueOf(this.f398392o), Long.valueOf(eq0Var.f398392o)) && oy0.f.a(this.f398393p, eq0Var.f398393p) && oy0.f.a(this.f398394q, eq0Var.f398394q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398389i;
        LinkedList linkedList2 = this.f398384d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            FinderContact finderContact = this.f398385e;
            if (finderContact != null) {
                aVar.i(3, finderContact.computeSize());
                this.f398385e.writeFields(aVar);
            }
            aVar.e(4, this.f398386f);
            com.tencent.mm.protobuf.g gVar = this.f398387g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            aVar.e(6, this.f398388h);
            aVar.g(7, 8, linkedList);
            e54 e54Var = this.f398390m;
            if (e54Var != null) {
                aVar.i(8, e54Var.computeSize());
                this.f398390m.writeFields(aVar);
            }
            ts0 ts0Var = this.f398391n;
            if (ts0Var != null) {
                aVar.i(9, ts0Var.computeSize());
                this.f398391n.writeFields(aVar);
            }
            aVar.h(10, this.f398392o);
            g81 g81Var = this.f398393p;
            if (g81Var != null) {
                aVar.i(11, g81Var.computeSize());
                this.f398393p.writeFields(aVar);
            }
            g81 g81Var2 = this.f398394q;
            if (g81Var2 != null) {
                aVar.i(12, g81Var2.computeSize());
                this.f398394q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.g(2, 8, linkedList2);
            FinderContact finderContact2 = this.f398385e;
            if (finderContact2 != null) {
                i17 += gl5.a.i(3, finderContact2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f398386f);
            com.tencent.mm.protobuf.g gVar2 = this.f398387g;
            if (gVar2 != null) {
                iE += gl5.a.b(5, gVar2);
            }
            int iE2 = iE + gl5.a.e(6, this.f398388h) + gl5.a.g(7, 8, linkedList);
            e54 e54Var2 = this.f398390m;
            if (e54Var2 != null) {
                iE2 += gl5.a.i(8, e54Var2.computeSize());
            }
            ts0 ts0Var2 = this.f398391n;
            if (ts0Var2 != null) {
                iE2 += gl5.a.i(9, ts0Var2.computeSize());
            }
            int iH = iE2 + gl5.a.h(10, this.f398392o);
            g81 g81Var3 = this.f398393p;
            if (g81Var3 != null) {
                iH += gl5.a.i(11, g81Var3.computeSize());
            }
            g81 g81Var4 = this.f398394q;
            return g81Var4 != null ? iH + gl5.a.i(12, g81Var4.computeSize()) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        eq0 eq0Var = (eq0) objArr[1];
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
                    eq0Var.BaseResponse = kdVar3;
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
                    eq0Var.f398384d.add(finderObject);
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    FinderContact finderContact3 = new FinderContact();
                    if (bArr4 != null && bArr4.length > 0) {
                        finderContact3.parseFrom(bArr4);
                    }
                    eq0Var.f398385e = finderContact3;
                }
                return 0;
            case 4:
                eq0Var.f398386f = aVar3.g(iIntValue);
                return 0;
            case 5:
                eq0Var.f398387g = aVar3.d(iIntValue);
                return 0;
            case 6:
                eq0Var.f398388h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    l54 l54Var = new l54();
                    if (bArr5 != null && bArr5.length > 0) {
                        l54Var.parseFrom(bArr5);
                    }
                    eq0Var.f398389i.add(l54Var);
                }
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    e54 e54Var3 = new e54();
                    if (bArr6 != null && bArr6.length > 0) {
                        e54Var3.parseFrom(bArr6);
                    }
                    eq0Var.f398390m = e54Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    ts0 ts0Var3 = new ts0();
                    if (bArr7 != null && bArr7.length > 0) {
                        ts0Var3.parseFrom(bArr7);
                    }
                    eq0Var.f398391n = ts0Var3;
                }
                return 0;
            case 10:
                eq0Var.f398392o = aVar3.i(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    g81 g81Var5 = new g81();
                    if (bArr8 != null && bArr8.length > 0) {
                        g81Var5.parseFrom(bArr8);
                    }
                    eq0Var.f398393p = g81Var5;
                }
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    g81 g81Var6 = new g81();
                    if (bArr9 != null && bArr9.length > 0) {
                        g81Var6.parseFrom(bArr9);
                    }
                    eq0Var.f398394q = g81Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
