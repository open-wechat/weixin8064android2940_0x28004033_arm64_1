package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q45 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408003d;

    /* renamed from: e, reason: collision with root package name */
    public String f408004e;

    /* renamed from: f, reason: collision with root package name */
    public kn3 f408005f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f408006g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public long f408007h;

    /* renamed from: i, reason: collision with root package name */
    public long f408008i;

    /* renamed from: m, reason: collision with root package name */
    public tg5 f408009m;

    /* renamed from: n, reason: collision with root package name */
    public op f408010n;

    /* renamed from: o, reason: collision with root package name */
    public p96 f408011o;

    /* renamed from: p, reason: collision with root package name */
    public df4 f408012p;

    /* renamed from: q, reason: collision with root package name */
    public fl4 f408013q;

    /* renamed from: r, reason: collision with root package name */
    public String f408014r;

    /* renamed from: s, reason: collision with root package name */
    public String f408015s;

    /* renamed from: t, reason: collision with root package name */
    public String f408016t;

    /* renamed from: u, reason: collision with root package name */
    public je4 f408017u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q45)) {
            return false;
        }
        q45 q45Var = (q45) fVar;
        return oy0.f.a(this.BaseResponse, q45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408003d), Integer.valueOf(q45Var.f408003d)) && oy0.f.a(this.f408004e, q45Var.f408004e) && oy0.f.a(this.f408005f, q45Var.f408005f) && oy0.f.a(this.f408006g, q45Var.f408006g) && oy0.f.a(Long.valueOf(this.f408007h), Long.valueOf(q45Var.f408007h)) && oy0.f.a(Long.valueOf(this.f408008i), Long.valueOf(q45Var.f408008i)) && oy0.f.a(this.f408009m, q45Var.f408009m) && oy0.f.a(this.f408010n, q45Var.f408010n) && oy0.f.a(this.f408011o, q45Var.f408011o) && oy0.f.a(this.f408012p, q45Var.f408012p) && oy0.f.a(this.f408013q, q45Var.f408013q) && oy0.f.a(this.f408014r, q45Var.f408014r) && oy0.f.a(this.f408015s, q45Var.f408015s) && oy0.f.a(this.f408016t, q45Var.f408016t) && oy0.f.a(this.f408017u, q45Var.f408017u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408006g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f408003d);
            String str = this.f408004e;
            if (str != null) {
                aVar.j(3, str);
            }
            kn3 kn3Var = this.f408005f;
            if (kn3Var != null) {
                aVar.i(4, kn3Var.computeSize());
                this.f408005f.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            aVar.h(6, this.f408007h);
            aVar.h(7, this.f408008i);
            tg5 tg5Var = this.f408009m;
            if (tg5Var != null) {
                aVar.i(8, tg5Var.computeSize());
                this.f408009m.writeFields(aVar);
            }
            op opVar = this.f408010n;
            if (opVar != null) {
                aVar.i(9, opVar.computeSize());
                this.f408010n.writeFields(aVar);
            }
            p96 p96Var = this.f408011o;
            if (p96Var != null) {
                aVar.i(10, p96Var.computeSize());
                this.f408011o.writeFields(aVar);
            }
            df4 df4Var = this.f408012p;
            if (df4Var != null) {
                aVar.i(11, df4Var.computeSize());
                this.f408012p.writeFields(aVar);
            }
            fl4 fl4Var = this.f408013q;
            if (fl4Var != null) {
                aVar.i(12, fl4Var.computeSize());
                this.f408013q.writeFields(aVar);
            }
            String str2 = this.f408014r;
            if (str2 != null) {
                aVar.j(13, str2);
            }
            String str3 = this.f408015s;
            if (str3 != null) {
                aVar.j(14, str3);
            }
            String str4 = this.f408016t;
            if (str4 != null) {
                aVar.j(15, str4);
            }
            je4 je4Var = this.f408017u;
            if (je4Var != null) {
                aVar.i(16, je4Var.computeSize());
                this.f408017u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f408003d);
            String str5 = this.f408004e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            kn3 kn3Var2 = this.f408005f;
            if (kn3Var2 != null) {
                i17 += gl5.a.i(4, kn3Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(5, 8, linkedList) + gl5.a.h(6, this.f408007h) + gl5.a.h(7, this.f408008i);
            tg5 tg5Var2 = this.f408009m;
            if (tg5Var2 != null) {
                iG += gl5.a.i(8, tg5Var2.computeSize());
            }
            op opVar2 = this.f408010n;
            if (opVar2 != null) {
                iG += gl5.a.i(9, opVar2.computeSize());
            }
            p96 p96Var2 = this.f408011o;
            if (p96Var2 != null) {
                iG += gl5.a.i(10, p96Var2.computeSize());
            }
            df4 df4Var2 = this.f408012p;
            if (df4Var2 != null) {
                iG += gl5.a.i(11, df4Var2.computeSize());
            }
            fl4 fl4Var2 = this.f408013q;
            if (fl4Var2 != null) {
                iG += gl5.a.i(12, fl4Var2.computeSize());
            }
            String str6 = this.f408014r;
            if (str6 != null) {
                iG += gl5.a.j(13, str6);
            }
            String str7 = this.f408015s;
            if (str7 != null) {
                iG += gl5.a.j(14, str7);
            }
            String str8 = this.f408016t;
            if (str8 != null) {
                iG += gl5.a.j(15, str8);
            }
            je4 je4Var2 = this.f408017u;
            return je4Var2 != null ? iG + gl5.a.i(16, je4Var2.computeSize()) : iG;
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
        q45 q45Var = (q45) objArr[1];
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
                    q45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                q45Var.f408003d = aVar3.g(iIntValue);
                return 0;
            case 3:
                q45Var.f408004e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    kn3 kn3Var3 = new kn3();
                    if (bArr3 != null && bArr3.length > 0) {
                        kn3Var3.parseFrom(bArr3);
                    }
                    q45Var.f408005f = kn3Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    cu4 cu4Var = new cu4();
                    if (bArr4 != null && bArr4.length > 0) {
                        cu4Var.parseFrom(bArr4);
                    }
                    q45Var.f408006g.add(cu4Var);
                }
                return 0;
            case 6:
                q45Var.f408007h = aVar3.i(iIntValue);
                return 0;
            case 7:
                q45Var.f408008i = aVar3.i(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    tg5 tg5Var3 = new tg5();
                    if (bArr5 != null && bArr5.length > 0) {
                        tg5Var3.parseFrom(bArr5);
                    }
                    q45Var.f408009m = tg5Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    op opVar3 = new op();
                    if (bArr6 != null && bArr6.length > 0) {
                        opVar3.parseFrom(bArr6);
                    }
                    q45Var.f408010n = opVar3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    p96 p96Var3 = new p96();
                    if (bArr7 != null && bArr7.length > 0) {
                        p96Var3.parseFrom(bArr7);
                    }
                    q45Var.f408011o = p96Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    df4 df4Var3 = new df4();
                    if (bArr8 != null && bArr8.length > 0) {
                        df4Var3.parseFrom(bArr8);
                    }
                    q45Var.f408012p = df4Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    fl4 fl4Var3 = new fl4();
                    if (bArr9 != null && bArr9.length > 0) {
                        fl4Var3.parseFrom(bArr9);
                    }
                    q45Var.f408013q = fl4Var3;
                }
                return 0;
            case 13:
                q45Var.f408014r = aVar3.k(iIntValue);
                return 0;
            case 14:
                q45Var.f408015s = aVar3.k(iIntValue);
                return 0;
            case 15:
                q45Var.f408016t = aVar3.k(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    je4 je4Var3 = new je4();
                    if (bArr10 != null && bArr10.length > 0) {
                        je4Var3.parseFrom(bArr10);
                    }
                    q45Var.f408017u = je4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
