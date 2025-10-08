package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400628d;

    /* renamed from: e, reason: collision with root package name */
    public String f400629e;

    /* renamed from: f, reason: collision with root package name */
    public int f400630f;

    /* renamed from: g, reason: collision with root package name */
    public int f400631g;

    /* renamed from: i, reason: collision with root package name */
    public zr f400633i;

    /* renamed from: m, reason: collision with root package name */
    public int f400634m;

    /* renamed from: n, reason: collision with root package name */
    public int f400635n;

    /* renamed from: o, reason: collision with root package name */
    public qr f400636o;

    /* renamed from: p, reason: collision with root package name */
    public String f400637p;

    /* renamed from: q, reason: collision with root package name */
    public qr f400638q;

    /* renamed from: r, reason: collision with root package name */
    public String f400639r;

    /* renamed from: s, reason: collision with root package name */
    public String f400640s;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f400632h = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public LinkedList f400641t = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h93)) {
            return false;
        }
        h93 h93Var = (h93) fVar;
        return oy0.f.a(this.BaseResponse, h93Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400628d), Integer.valueOf(h93Var.f400628d)) && oy0.f.a(this.f400629e, h93Var.f400629e) && oy0.f.a(Integer.valueOf(this.f400630f), Integer.valueOf(h93Var.f400630f)) && oy0.f.a(Integer.valueOf(this.f400631g), Integer.valueOf(h93Var.f400631g)) && oy0.f.a(this.f400632h, h93Var.f400632h) && oy0.f.a(this.f400633i, h93Var.f400633i) && oy0.f.a(Integer.valueOf(this.f400634m), Integer.valueOf(h93Var.f400634m)) && oy0.f.a(Integer.valueOf(this.f400635n), Integer.valueOf(h93Var.f400635n)) && oy0.f.a(this.f400636o, h93Var.f400636o) && oy0.f.a(this.f400637p, h93Var.f400637p) && oy0.f.a(this.f400638q, h93Var.f400638q) && oy0.f.a(this.f400639r, h93Var.f400639r) && oy0.f.a(this.f400640s, h93Var.f400640s) && oy0.f.a(this.f400641t, h93Var.f400641t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400632h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f400628d);
            String str = this.f400629e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f400630f);
            aVar.e(5, this.f400631g);
            aVar.g(6, 8, linkedList);
            zr zrVar = this.f400633i;
            if (zrVar != null) {
                aVar.i(7, zrVar.computeSize());
                this.f400633i.writeFields(aVar);
            }
            aVar.e(8, this.f400634m);
            aVar.e(9, this.f400635n);
            qr qrVar = this.f400636o;
            if (qrVar != null) {
                aVar.i(10, qrVar.computeSize());
                this.f400636o.writeFields(aVar);
            }
            String str2 = this.f400637p;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            qr qrVar2 = this.f400638q;
            if (qrVar2 != null) {
                aVar.i(12, qrVar2.computeSize());
                this.f400638q.writeFields(aVar);
            }
            String str3 = this.f400639r;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            String str4 = this.f400640s;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            aVar.g(15, 8, this.f400641t);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f400628d);
            String str5 = this.f400629e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f400630f) + gl5.a.e(5, this.f400631g) + gl5.a.g(6, 8, linkedList);
            zr zrVar2 = this.f400633i;
            if (zrVar2 != null) {
                iE += gl5.a.i(7, zrVar2.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f400634m) + gl5.a.e(9, this.f400635n);
            qr qrVar3 = this.f400636o;
            if (qrVar3 != null) {
                iE2 += gl5.a.i(10, qrVar3.computeSize());
            }
            String str6 = this.f400637p;
            if (str6 != null) {
                iE2 += gl5.a.j(11, str6);
            }
            qr qrVar4 = this.f400638q;
            if (qrVar4 != null) {
                iE2 += gl5.a.i(12, qrVar4.computeSize());
            }
            String str7 = this.f400639r;
            if (str7 != null) {
                iE2 += gl5.a.j(13, str7);
            }
            String str8 = this.f400640s;
            if (str8 != null) {
                iE2 += gl5.a.j(14, str8);
            }
            return iE2 + gl5.a.g(15, 8, this.f400641t);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f400641t.clear();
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
        h93 h93Var = (h93) objArr[1];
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
                    h93Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                h93Var.f400628d = aVar3.g(iIntValue);
                return 0;
            case 3:
                h93Var.f400629e = aVar3.k(iIntValue);
                return 0;
            case 4:
                h93Var.f400630f = aVar3.g(iIntValue);
                return 0;
            case 5:
                h93Var.f400631g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    br brVar = new br();
                    if (bArr3 != null && bArr3.length > 0) {
                        brVar.parseFrom(bArr3);
                    }
                    h93Var.f400632h.add(brVar);
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    zr zrVar3 = new zr();
                    if (bArr4 != null && bArr4.length > 0) {
                        zrVar3.parseFrom(bArr4);
                    }
                    h93Var.f400633i = zrVar3;
                }
                return 0;
            case 8:
                h93Var.f400634m = aVar3.g(iIntValue);
                return 0;
            case 9:
                h93Var.f400635n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    qr qrVar5 = new qr();
                    if (bArr5 != null && bArr5.length > 0) {
                        qrVar5.parseFrom(bArr5);
                    }
                    h93Var.f400636o = qrVar5;
                }
                return 0;
            case 11:
                h93Var.f400637p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    qr qrVar6 = new qr();
                    if (bArr6 != null && bArr6.length > 0) {
                        qrVar6.parseFrom(bArr6);
                    }
                    h93Var.f400638q = qrVar6;
                }
                return 0;
            case 13:
                h93Var.f400639r = aVar3.k(iIntValue);
                return 0;
            case 14:
                h93Var.f400640s = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    fr frVar = new fr();
                    if (bArr7 != null && bArr7.length > 0) {
                        frVar.parseFrom(bArr7);
                    }
                    h93Var.f400641t.add(frVar);
                }
                return 0;
            default:
                return -1;
        }
    }
}
