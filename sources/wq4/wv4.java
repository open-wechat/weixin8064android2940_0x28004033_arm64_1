package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wv4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bp3 f413769d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f413770e;

    /* renamed from: f, reason: collision with root package name */
    public g86 f413771f;

    /* renamed from: h, reason: collision with root package name */
    public ni4 f413773h;

    /* renamed from: m, reason: collision with root package name */
    public tv4 f413775m;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f413772g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f413774i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wv4)) {
            return false;
        }
        wv4 wv4Var = (wv4) fVar;
        return oy0.f.a(this.f413769d, wv4Var.f413769d) && oy0.f.a(this.f413770e, wv4Var.f413770e) && oy0.f.a(this.f413771f, wv4Var.f413771f) && oy0.f.a(this.f413772g, wv4Var.f413772g) && oy0.f.a(this.f413773h, wv4Var.f413773h) && oy0.f.a(this.f413774i, wv4Var.f413774i) && oy0.f.a(this.f413775m, wv4Var.f413775m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413774i;
        LinkedList linkedList2 = this.f413772g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bp3 bp3Var = this.f413769d;
            if (bp3Var != null) {
                aVar.i(1, bp3Var.computeSize());
                this.f413769d.writeFields(aVar);
            }
            g86 g86Var = this.f413770e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f413770e.writeFields(aVar);
            }
            g86 g86Var2 = this.f413771f;
            if (g86Var2 != null) {
                aVar.i(3, g86Var2.computeSize());
                this.f413771f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList2);
            ni4 ni4Var = this.f413773h;
            if (ni4Var != null) {
                aVar.i(5, ni4Var.computeSize());
                this.f413773h.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            tv4 tv4Var = this.f413775m;
            if (tv4Var != null) {
                aVar.i(7, tv4Var.computeSize());
                this.f413775m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bp3 bp3Var2 = this.f413769d;
            int i17 = bp3Var2 != null ? 0 + gl5.a.i(1, bp3Var2.computeSize()) : 0;
            g86 g86Var3 = this.f413770e;
            if (g86Var3 != null) {
                i17 += gl5.a.i(2, g86Var3.computeSize());
            }
            g86 g86Var4 = this.f413771f;
            if (g86Var4 != null) {
                i17 += gl5.a.i(3, g86Var4.computeSize());
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList2);
            ni4 ni4Var2 = this.f413773h;
            if (ni4Var2 != null) {
                iG += gl5.a.i(5, ni4Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(6, 8, linkedList);
            tv4 tv4Var2 = this.f413775m;
            return tv4Var2 != null ? iG2 + gl5.a.i(7, tv4Var2.computeSize()) : iG2;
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
        wv4 wv4Var = (wv4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    bp3 bp3Var3 = new bp3();
                    if (bArr2 != null && bArr2.length > 0) {
                        bp3Var3.parseFrom(bArr2);
                    }
                    wv4Var.f413769d = bp3Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    g86 g86Var5 = new g86();
                    if (bArr3 != null && bArr3.length > 0) {
                        g86Var5.parseFrom(bArr3);
                    }
                    wv4Var.f413770e = g86Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    g86 g86Var6 = new g86();
                    if (bArr4 != null && bArr4.length > 0) {
                        g86Var6.parseFrom(bArr4);
                    }
                    wv4Var.f413771f = g86Var6;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    tr trVar = new tr();
                    if (bArr5 != null && bArr5.length > 0) {
                        trVar.parseFrom(bArr5);
                    }
                    wv4Var.f413772g.add(trVar);
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    ni4 ni4Var3 = new ni4();
                    if (bArr6 != null && bArr6.length > 0) {
                        ni4Var3.parseFrom(bArr6);
                    }
                    wv4Var.f413773h = ni4Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    ni4 ni4Var4 = new ni4();
                    if (bArr7 != null && bArr7.length > 0) {
                        ni4Var4.parseFrom(bArr7);
                    }
                    wv4Var.f413774i.add(ni4Var4);
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    tv4 tv4Var3 = new tv4();
                    if (bArr8 != null && bArr8.length > 0) {
                        tv4Var3.parseFrom(bArr8);
                    }
                    wv4Var.f413775m = tv4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
