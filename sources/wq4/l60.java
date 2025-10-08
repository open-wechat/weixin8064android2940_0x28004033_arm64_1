package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l60 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f403786d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f403787e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f403788f;

    /* renamed from: g, reason: collision with root package name */
    public int f403789g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f403790h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public oh5 f403791i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f403792m;

    /* renamed from: n, reason: collision with root package name */
    public String f403793n;

    /* renamed from: o, reason: collision with root package name */
    public String f403794o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l60)) {
            return false;
        }
        l60 l60Var = (l60) fVar;
        return oy0.f.a(this.BaseResponse, l60Var.BaseResponse) && oy0.f.a(this.f403786d, l60Var.f403786d) && oy0.f.a(this.f403787e, l60Var.f403787e) && oy0.f.a(this.f403788f, l60Var.f403788f) && oy0.f.a(Integer.valueOf(this.f403789g), Integer.valueOf(l60Var.f403789g)) && oy0.f.a(this.f403790h, l60Var.f403790h) && oy0.f.a(this.f403791i, l60Var.f403791i) && oy0.f.a(this.f403792m, l60Var.f403792m) && oy0.f.a(this.f403793n, l60Var.f403793n) && oy0.f.a(this.f403794o, l60Var.f403794o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403790h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            oh5 oh5Var = this.f403786d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f403786d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f403787e;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f403787e.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f403788f;
            if (oh5Var3 != null) {
                aVar.i(4, oh5Var3.computeSize());
                this.f403788f.writeFields(aVar);
            }
            aVar.e(5, this.f403789g);
            aVar.g(6, 8, linkedList);
            oh5 oh5Var4 = this.f403791i;
            if (oh5Var4 != null) {
                aVar.i(7, oh5Var4.computeSize());
                this.f403791i.writeFields(aVar);
            }
            nh5 nh5Var = this.f403792m;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f403792m.writeFields(aVar);
            }
            String str = this.f403793n;
            if (str != null) {
                aVar.j(9, str);
            }
            String str2 = this.f403794o;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            oh5 oh5Var5 = this.f403786d;
            if (oh5Var5 != null) {
                i17 += gl5.a.i(2, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f403787e;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(3, oh5Var6.computeSize());
            }
            oh5 oh5Var7 = this.f403788f;
            if (oh5Var7 != null) {
                i17 += gl5.a.i(4, oh5Var7.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f403789g) + gl5.a.g(6, 8, linkedList);
            oh5 oh5Var8 = this.f403791i;
            if (oh5Var8 != null) {
                iE += gl5.a.i(7, oh5Var8.computeSize());
            }
            nh5 nh5Var2 = this.f403792m;
            if (nh5Var2 != null) {
                iE += gl5.a.i(8, nh5Var2.computeSize());
            }
            String str3 = this.f403793n;
            if (str3 != null) {
                iE += gl5.a.j(9, str3);
            }
            String str4 = this.f403794o;
            return str4 != null ? iE + gl5.a.j(10, str4) : iE;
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
        l60 l60Var = (l60) objArr[1];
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
                    l60Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var9 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var9.b(bArr3);
                    }
                    l60Var.f403786d = oh5Var9;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var10 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var10.b(bArr4);
                    }
                    l60Var.f403787e = oh5Var10;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var11 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var11.b(bArr5);
                    }
                    l60Var.f403788f = oh5Var11;
                }
                return 0;
            case 5:
                l60Var.f403789g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    s94 s94Var = new s94();
                    if (bArr6 != null && bArr6.length > 0) {
                        s94Var.parseFrom(bArr6);
                    }
                    l60Var.f403790h.add(s94Var);
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    oh5 oh5Var12 = new oh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        oh5Var12.b(bArr7);
                    }
                    l60Var.f403791i = oh5Var12;
                }
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var3 = new nh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        nh5Var3.b(bArr8);
                    }
                    l60Var.f403792m = nh5Var3;
                }
                return 0;
            case 9:
                l60Var.f403793n = aVar3.k(iIntValue);
                return 0;
            case 10:
                l60Var.f403794o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
