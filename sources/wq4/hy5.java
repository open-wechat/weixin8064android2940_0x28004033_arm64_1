package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hy5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401153d;

    /* renamed from: e, reason: collision with root package name */
    public int f401154e;

    /* renamed from: g, reason: collision with root package name */
    public int f401156g;

    /* renamed from: h, reason: collision with root package name */
    public fy5 f401157h;

    /* renamed from: i, reason: collision with root package name */
    public int f401158i;

    /* renamed from: m, reason: collision with root package name */
    public int f401159m;

    /* renamed from: n, reason: collision with root package name */
    public kx5 f401160n;

    /* renamed from: o, reason: collision with root package name */
    public long f401161o;

    /* renamed from: p, reason: collision with root package name */
    public long f401162p;

    /* renamed from: q, reason: collision with root package name */
    public String f401163q;

    /* renamed from: r, reason: collision with root package name */
    public int f401164r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f401166t;

    /* renamed from: u, reason: collision with root package name */
    public String f401167u;

    /* renamed from: v, reason: collision with root package name */
    public int f401168v;

    /* renamed from: w, reason: collision with root package name */
    public int f401169w;

    /* renamed from: y, reason: collision with root package name */
    public long f401171y;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f401155f = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f401165s = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public final LinkedList f401170x = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hy5)) {
            return false;
        }
        hy5 hy5Var = (hy5) fVar;
        return oy0.f.a(this.BaseResponse, hy5Var.BaseResponse) && oy0.f.a(this.f401153d, hy5Var.f401153d) && oy0.f.a(Integer.valueOf(this.f401154e), Integer.valueOf(hy5Var.f401154e)) && oy0.f.a(this.f401155f, hy5Var.f401155f) && oy0.f.a(Integer.valueOf(this.f401156g), Integer.valueOf(hy5Var.f401156g)) && oy0.f.a(this.f401157h, hy5Var.f401157h) && oy0.f.a(Integer.valueOf(this.f401158i), Integer.valueOf(hy5Var.f401158i)) && oy0.f.a(Integer.valueOf(this.f401159m), Integer.valueOf(hy5Var.f401159m)) && oy0.f.a(this.f401160n, hy5Var.f401160n) && oy0.f.a(Long.valueOf(this.f401161o), Long.valueOf(hy5Var.f401161o)) && oy0.f.a(Long.valueOf(this.f401162p), Long.valueOf(hy5Var.f401162p)) && oy0.f.a(this.f401163q, hy5Var.f401163q) && oy0.f.a(Integer.valueOf(this.f401164r), Integer.valueOf(hy5Var.f401164r)) && oy0.f.a(this.f401165s, hy5Var.f401165s) && oy0.f.a(Boolean.valueOf(this.f401166t), Boolean.valueOf(hy5Var.f401166t)) && oy0.f.a(this.f401167u, hy5Var.f401167u) && oy0.f.a(Integer.valueOf(this.f401168v), Integer.valueOf(hy5Var.f401168v)) && oy0.f.a(Integer.valueOf(this.f401169w), Integer.valueOf(hy5Var.f401169w)) && oy0.f.a(this.f401170x, hy5Var.f401170x) && oy0.f.a(Long.valueOf(this.f401171y), Long.valueOf(hy5Var.f401171y));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401170x;
        LinkedList linkedList2 = this.f401165s;
        LinkedList linkedList3 = this.f401155f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f401153d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f401154e);
            aVar.g(4, 8, linkedList3);
            aVar.e(5, this.f401156g);
            fy5 fy5Var = this.f401157h;
            if (fy5Var != null) {
                aVar.i(6, fy5Var.computeSize());
                this.f401157h.writeFields(aVar);
            }
            aVar.e(7, this.f401158i);
            aVar.e(8, this.f401159m);
            kx5 kx5Var = this.f401160n;
            if (kx5Var != null) {
                aVar.i(9, kx5Var.computeSize());
                this.f401160n.writeFields(aVar);
            }
            aVar.h(10, this.f401161o);
            aVar.h(11, this.f401162p);
            String str2 = this.f401163q;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            aVar.e(13, this.f401164r);
            aVar.g(14, 8, linkedList2);
            aVar.a(15, this.f401166t);
            String str3 = this.f401167u;
            if (str3 != null) {
                aVar.j(16, str3);
            }
            aVar.e(17, this.f401168v);
            aVar.e(18, this.f401169w);
            aVar.g(19, 8, linkedList);
            aVar.h(20, this.f401171y);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str4 = this.f401153d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f401154e) + gl5.a.g(4, 8, linkedList3) + gl5.a.e(5, this.f401156g);
            fy5 fy5Var2 = this.f401157h;
            if (fy5Var2 != null) {
                iE += gl5.a.i(6, fy5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(7, this.f401158i) + gl5.a.e(8, this.f401159m);
            kx5 kx5Var2 = this.f401160n;
            if (kx5Var2 != null) {
                iE2 += gl5.a.i(9, kx5Var2.computeSize());
            }
            int iH = iE2 + gl5.a.h(10, this.f401161o) + gl5.a.h(11, this.f401162p);
            String str5 = this.f401163q;
            if (str5 != null) {
                iH += gl5.a.j(12, str5);
            }
            int iE3 = iH + gl5.a.e(13, this.f401164r) + gl5.a.g(14, 8, linkedList2) + gl5.a.a(15, this.f401166t);
            String str6 = this.f401167u;
            if (str6 != null) {
                iE3 += gl5.a.j(16, str6);
            }
            return iE3 + gl5.a.e(17, this.f401168v) + gl5.a.e(18, this.f401169w) + gl5.a.g(19, 8, linkedList) + gl5.a.h(20, this.f401171y);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        hy5 hy5Var = (hy5) objArr[1];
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
                    hy5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                hy5Var.f401153d = aVar3.k(iIntValue);
                return 0;
            case 3:
                hy5Var.f401154e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    SnsObject snsObject = new SnsObject();
                    if (bArr3 != null && bArr3.length > 0) {
                        snsObject.parseFrom(bArr3);
                    }
                    hy5Var.f401155f.add(snsObject);
                }
                return 0;
            case 5:
                hy5Var.f401156g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    fy5 fy5Var3 = new fy5();
                    if (bArr4 != null && bArr4.length > 0) {
                        fy5Var3.parseFrom(bArr4);
                    }
                    hy5Var.f401157h = fy5Var3;
                }
                return 0;
            case 7:
                hy5Var.f401158i = aVar3.g(iIntValue);
                return 0;
            case 8:
                hy5Var.f401159m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    kx5 kx5Var3 = new kx5();
                    if (bArr5 != null && bArr5.length > 0) {
                        kx5Var3.parseFrom(bArr5);
                    }
                    hy5Var.f401160n = kx5Var3;
                }
                return 0;
            case 10:
                hy5Var.f401161o = aVar3.i(iIntValue);
                return 0;
            case 11:
                hy5Var.f401162p = aVar3.i(iIntValue);
                return 0;
            case 12:
                hy5Var.f401163q = aVar3.k(iIntValue);
                return 0;
            case 13:
                hy5Var.f401164r = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    az5 az5Var = new az5();
                    if (bArr6 != null && bArr6.length > 0) {
                        az5Var.parseFrom(bArr6);
                    }
                    hy5Var.f401165s.add(az5Var);
                }
                return 0;
            case 15:
                hy5Var.f401166t = aVar3.c(iIntValue);
                return 0;
            case 16:
                hy5Var.f401167u = aVar3.k(iIntValue);
                return 0;
            case 17:
                hy5Var.f401168v = aVar3.g(iIntValue);
                return 0;
            case 18:
                hy5Var.f401169w = aVar3.g(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    SnsObject snsObject2 = new SnsObject();
                    if (bArr7 != null && bArr7.length > 0) {
                        snsObject2.parseFrom(bArr7);
                    }
                    hy5Var.f401170x.add(snsObject2);
                }
                return 0;
            case 20:
                hy5Var.f401171y = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
