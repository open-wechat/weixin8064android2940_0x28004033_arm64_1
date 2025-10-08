package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zy5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f416467d;

    /* renamed from: e, reason: collision with root package name */
    public int f416468e;

    /* renamed from: g, reason: collision with root package name */
    public int f416470g;

    /* renamed from: h, reason: collision with root package name */
    public fy5 f416471h;

    /* renamed from: i, reason: collision with root package name */
    public int f416472i;

    /* renamed from: m, reason: collision with root package name */
    public int f416473m;

    /* renamed from: n, reason: collision with root package name */
    public kx5 f416474n;

    /* renamed from: o, reason: collision with root package name */
    public long f416475o;

    /* renamed from: p, reason: collision with root package name */
    public long f416476p;

    /* renamed from: q, reason: collision with root package name */
    public String f416477q;

    /* renamed from: r, reason: collision with root package name */
    public int f416478r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f416480t;

    /* renamed from: u, reason: collision with root package name */
    public xy5 f416481u;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f416469f = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f416479s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zy5)) {
            return false;
        }
        zy5 zy5Var = (zy5) fVar;
        return oy0.f.a(this.BaseResponse, zy5Var.BaseResponse) && oy0.f.a(this.f416467d, zy5Var.f416467d) && oy0.f.a(Integer.valueOf(this.f416468e), Integer.valueOf(zy5Var.f416468e)) && oy0.f.a(this.f416469f, zy5Var.f416469f) && oy0.f.a(Integer.valueOf(this.f416470g), Integer.valueOf(zy5Var.f416470g)) && oy0.f.a(this.f416471h, zy5Var.f416471h) && oy0.f.a(Integer.valueOf(this.f416472i), Integer.valueOf(zy5Var.f416472i)) && oy0.f.a(Integer.valueOf(this.f416473m), Integer.valueOf(zy5Var.f416473m)) && oy0.f.a(this.f416474n, zy5Var.f416474n) && oy0.f.a(Long.valueOf(this.f416475o), Long.valueOf(zy5Var.f416475o)) && oy0.f.a(Long.valueOf(this.f416476p), Long.valueOf(zy5Var.f416476p)) && oy0.f.a(this.f416477q, zy5Var.f416477q) && oy0.f.a(Integer.valueOf(this.f416478r), Integer.valueOf(zy5Var.f416478r)) && oy0.f.a(this.f416479s, zy5Var.f416479s) && oy0.f.a(Boolean.valueOf(this.f416480t), Boolean.valueOf(zy5Var.f416480t)) && oy0.f.a(this.f416481u, zy5Var.f416481u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416479s;
        LinkedList linkedList2 = this.f416469f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f416467d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f416468e);
            aVar.g(4, 8, linkedList2);
            aVar.e(5, this.f416470g);
            fy5 fy5Var = this.f416471h;
            if (fy5Var != null) {
                aVar.i(6, fy5Var.computeSize());
                this.f416471h.writeFields(aVar);
            }
            aVar.e(7, this.f416472i);
            aVar.e(8, this.f416473m);
            kx5 kx5Var = this.f416474n;
            if (kx5Var != null) {
                aVar.i(9, kx5Var.computeSize());
                this.f416474n.writeFields(aVar);
            }
            aVar.h(10, this.f416475o);
            aVar.h(11, this.f416476p);
            String str2 = this.f416477q;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            aVar.e(13, this.f416478r);
            aVar.g(14, 8, linkedList);
            aVar.a(15, this.f416480t);
            xy5 xy5Var = this.f416481u;
            if (xy5Var != null) {
                aVar.i(16, xy5Var.computeSize());
                this.f416481u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str3 = this.f416467d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f416468e) + gl5.a.g(4, 8, linkedList2) + gl5.a.e(5, this.f416470g);
            fy5 fy5Var2 = this.f416471h;
            if (fy5Var2 != null) {
                iE += gl5.a.i(6, fy5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(7, this.f416472i) + gl5.a.e(8, this.f416473m);
            kx5 kx5Var2 = this.f416474n;
            if (kx5Var2 != null) {
                iE2 += gl5.a.i(9, kx5Var2.computeSize());
            }
            int iH = iE2 + gl5.a.h(10, this.f416475o) + gl5.a.h(11, this.f416476p);
            String str4 = this.f416477q;
            if (str4 != null) {
                iH += gl5.a.j(12, str4);
            }
            int iE3 = iH + gl5.a.e(13, this.f416478r) + gl5.a.g(14, 8, linkedList) + gl5.a.a(15, this.f416480t);
            xy5 xy5Var2 = this.f416481u;
            return xy5Var2 != null ? iE3 + gl5.a.i(16, xy5Var2.computeSize()) : iE3;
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
        zy5 zy5Var = (zy5) objArr[1];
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
                    zy5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                zy5Var.f416467d = aVar3.k(iIntValue);
                return 0;
            case 3:
                zy5Var.f416468e = aVar3.g(iIntValue);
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
                    zy5Var.f416469f.add(snsObject);
                }
                return 0;
            case 5:
                zy5Var.f416470g = aVar3.g(iIntValue);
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
                    zy5Var.f416471h = fy5Var3;
                }
                return 0;
            case 7:
                zy5Var.f416472i = aVar3.g(iIntValue);
                return 0;
            case 8:
                zy5Var.f416473m = aVar3.g(iIntValue);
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
                    zy5Var.f416474n = kx5Var3;
                }
                return 0;
            case 10:
                zy5Var.f416475o = aVar3.i(iIntValue);
                return 0;
            case 11:
                zy5Var.f416476p = aVar3.i(iIntValue);
                return 0;
            case 12:
                zy5Var.f416477q = aVar3.k(iIntValue);
                return 0;
            case 13:
                zy5Var.f416478r = aVar3.g(iIntValue);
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
                    zy5Var.f416479s.add(az5Var);
                }
                return 0;
            case 15:
                zy5Var.f416480t = aVar3.c(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    xy5 xy5Var3 = new xy5();
                    if (bArr7 != null && bArr7.length > 0) {
                        xy5Var3.parseFrom(bArr7);
                    }
                    zy5Var.f416481u = xy5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
