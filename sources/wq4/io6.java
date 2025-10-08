package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class io6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401777d;

    /* renamed from: e, reason: collision with root package name */
    public long f401778e;

    /* renamed from: f, reason: collision with root package name */
    public String f401779f;

    /* renamed from: g, reason: collision with root package name */
    public int f401780g;

    /* renamed from: h, reason: collision with root package name */
    public hq6 f401781h;

    /* renamed from: i, reason: collision with root package name */
    public hq6 f401782i;

    /* renamed from: m, reason: collision with root package name */
    public int f401783m;

    /* renamed from: n, reason: collision with root package name */
    public String f401784n;

    /* renamed from: o, reason: collision with root package name */
    public int f401785o;

    /* renamed from: p, reason: collision with root package name */
    public long f401786p;

    /* renamed from: q, reason: collision with root package name */
    public int f401787q;

    /* renamed from: r, reason: collision with root package name */
    public int f401788r;

    /* renamed from: s, reason: collision with root package name */
    public LinkedList f401789s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public int f401790t;

    /* renamed from: u, reason: collision with root package name */
    public kp6 f401791u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof io6)) {
            return false;
        }
        io6 io6Var = (io6) fVar;
        return oy0.f.a(this.BaseRequest, io6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f401777d), Integer.valueOf(io6Var.f401777d)) && oy0.f.a(Long.valueOf(this.f401778e), Long.valueOf(io6Var.f401778e)) && oy0.f.a(this.f401779f, io6Var.f401779f) && oy0.f.a(Integer.valueOf(this.f401780g), Integer.valueOf(io6Var.f401780g)) && oy0.f.a(this.f401781h, io6Var.f401781h) && oy0.f.a(this.f401782i, io6Var.f401782i) && oy0.f.a(Integer.valueOf(this.f401783m), Integer.valueOf(io6Var.f401783m)) && oy0.f.a(this.f401784n, io6Var.f401784n) && oy0.f.a(Integer.valueOf(this.f401785o), Integer.valueOf(io6Var.f401785o)) && oy0.f.a(Long.valueOf(this.f401786p), Long.valueOf(io6Var.f401786p)) && oy0.f.a(Integer.valueOf(this.f401787q), Integer.valueOf(io6Var.f401787q)) && oy0.f.a(Integer.valueOf(this.f401788r), Integer.valueOf(io6Var.f401788r)) && oy0.f.a(this.f401789s, io6Var.f401789s) && oy0.f.a(Integer.valueOf(this.f401790t), Integer.valueOf(io6Var.f401790t)) && oy0.f.a(this.f401791u, io6Var.f401791u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f401777d);
            aVar.h(3, this.f401778e);
            String str = this.f401779f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f401780g);
            hq6 hq6Var = this.f401781h;
            if (hq6Var != null) {
                aVar.i(6, hq6Var.computeSize());
                this.f401781h.writeFields(aVar);
            }
            hq6 hq6Var2 = this.f401782i;
            if (hq6Var2 != null) {
                aVar.i(7, hq6Var2.computeSize());
                this.f401782i.writeFields(aVar);
            }
            aVar.e(8, this.f401783m);
            String str2 = this.f401784n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            aVar.e(10, this.f401785o);
            aVar.h(11, this.f401786p);
            aVar.e(12, this.f401787q);
            aVar.e(13, this.f401788r);
            aVar.g(14, 8, this.f401789s);
            aVar.e(15, this.f401790t);
            kp6 kp6Var = this.f401791u;
            if (kp6Var != null) {
                aVar.i(16, kp6Var.computeSize());
                this.f401791u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f401777d) + gl5.a.h(3, this.f401778e);
            String str3 = this.f401779f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iE = i17 + gl5.a.e(5, this.f401780g);
            hq6 hq6Var3 = this.f401781h;
            if (hq6Var3 != null) {
                iE += gl5.a.i(6, hq6Var3.computeSize());
            }
            hq6 hq6Var4 = this.f401782i;
            if (hq6Var4 != null) {
                iE += gl5.a.i(7, hq6Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f401783m);
            String str4 = this.f401784n;
            if (str4 != null) {
                iE2 += gl5.a.j(9, str4);
            }
            int iE3 = iE2 + gl5.a.e(10, this.f401785o) + gl5.a.h(11, this.f401786p) + gl5.a.e(12, this.f401787q) + gl5.a.e(13, this.f401788r) + gl5.a.g(14, 8, this.f401789s) + gl5.a.e(15, this.f401790t);
            kp6 kp6Var2 = this.f401791u;
            return kp6Var2 != null ? iE3 + gl5.a.i(16, kp6Var2.computeSize()) : iE3;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f401789s.clear();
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
        io6 io6Var = (io6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    io6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                io6Var.f401777d = aVar3.g(iIntValue);
                return 0;
            case 3:
                io6Var.f401778e = aVar3.i(iIntValue);
                return 0;
            case 4:
                io6Var.f401779f = aVar3.k(iIntValue);
                return 0;
            case 5:
                io6Var.f401780g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    hq6 hq6Var5 = new hq6();
                    if (bArr3 != null && bArr3.length > 0) {
                        hq6Var5.parseFrom(bArr3);
                    }
                    io6Var.f401781h = hq6Var5;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    hq6 hq6Var6 = new hq6();
                    if (bArr4 != null && bArr4.length > 0) {
                        hq6Var6.parseFrom(bArr4);
                    }
                    io6Var.f401782i = hq6Var6;
                }
                return 0;
            case 8:
                io6Var.f401783m = aVar3.g(iIntValue);
                return 0;
            case 9:
                io6Var.f401784n = aVar3.k(iIntValue);
                return 0;
            case 10:
                io6Var.f401785o = aVar3.g(iIntValue);
                return 0;
            case 11:
                io6Var.f401786p = aVar3.i(iIntValue);
                return 0;
            case 12:
                io6Var.f401787q = aVar3.g(iIntValue);
                return 0;
            case 13:
                io6Var.f401788r = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    yh4 yh4Var = new yh4();
                    if (bArr5 != null && bArr5.length > 0) {
                        yh4Var.parseFrom(bArr5);
                    }
                    io6Var.f401789s.add(yh4Var);
                }
                return 0;
            case 15:
                io6Var.f401790t = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    kp6 kp6Var3 = new kp6();
                    if (bArr6 != null && bArr6.length > 0) {
                        kp6Var3.parseFrom(bArr6);
                    }
                    io6Var.f401791u = kp6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
