package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class m66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public i66 f404702d;

    /* renamed from: e, reason: collision with root package name */
    public long f404703e;

    /* renamed from: f, reason: collision with root package name */
    public int f404704f;

    /* renamed from: g, reason: collision with root package name */
    public int f404705g;

    /* renamed from: h, reason: collision with root package name */
    public long f404706h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f404707i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f404708m;

    /* renamed from: n, reason: collision with root package name */
    public String f404709n;

    /* renamed from: o, reason: collision with root package name */
    public mj0 f404710o;

    /* renamed from: p, reason: collision with root package name */
    public int f404711p;

    /* renamed from: q, reason: collision with root package name */
    public t85 f404712q;

    /* renamed from: r, reason: collision with root package name */
    public String f404713r;

    /* renamed from: s, reason: collision with root package name */
    public String f404714s;

    /* renamed from: t, reason: collision with root package name */
    public int f404715t;

    /* renamed from: u, reason: collision with root package name */
    public ai4 f404716u;

    /* renamed from: v, reason: collision with root package name */
    public int f404717v;

    /* renamed from: w, reason: collision with root package name */
    public kk f404718w;

    /* renamed from: x, reason: collision with root package name */
    public zb4 f404719x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m66)) {
            return false;
        }
        m66 m66Var = (m66) fVar;
        return oy0.f.a(this.f404702d, m66Var.f404702d) && oy0.f.a(Long.valueOf(this.f404703e), Long.valueOf(m66Var.f404703e)) && oy0.f.a(Integer.valueOf(this.f404704f), Integer.valueOf(m66Var.f404704f)) && oy0.f.a(Integer.valueOf(this.f404705g), Integer.valueOf(m66Var.f404705g)) && oy0.f.a(Long.valueOf(this.f404706h), Long.valueOf(m66Var.f404706h)) && oy0.f.a(this.f404707i, m66Var.f404707i) && oy0.f.a(Integer.valueOf(this.f404708m), Integer.valueOf(m66Var.f404708m)) && oy0.f.a(this.f404709n, m66Var.f404709n) && oy0.f.a(this.f404710o, m66Var.f404710o) && oy0.f.a(Integer.valueOf(this.f404711p), Integer.valueOf(m66Var.f404711p)) && oy0.f.a(this.f404712q, m66Var.f404712q) && oy0.f.a(this.f404713r, m66Var.f404713r) && oy0.f.a(this.f404714s, m66Var.f404714s) && oy0.f.a(Integer.valueOf(this.f404715t), Integer.valueOf(m66Var.f404715t)) && oy0.f.a(this.f404716u, m66Var.f404716u) && oy0.f.a(Integer.valueOf(this.f404717v), Integer.valueOf(m66Var.f404717v)) && oy0.f.a(this.f404718w, m66Var.f404718w) && oy0.f.a(this.f404719x, m66Var.f404719x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404707i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            i66 i66Var = this.f404702d;
            if (i66Var != null) {
                aVar.i(1, i66Var.computeSize());
                this.f404702d.writeFields(aVar);
            }
            aVar.h(2, this.f404703e);
            aVar.e(3, this.f404704f);
            aVar.e(4, this.f404705g);
            aVar.h(5, this.f404706h);
            aVar.g(6, 1, linkedList);
            aVar.e(7, this.f404708m);
            String str = this.f404709n;
            if (str != null) {
                aVar.j(8, str);
            }
            mj0 mj0Var = this.f404710o;
            if (mj0Var != null) {
                aVar.i(9, mj0Var.computeSize());
                this.f404710o.writeFields(aVar);
            }
            aVar.e(10, this.f404711p);
            t85 t85Var = this.f404712q;
            if (t85Var != null) {
                aVar.i(11, t85Var.computeSize());
                this.f404712q.writeFields(aVar);
            }
            String str2 = this.f404713r;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            String str3 = this.f404714s;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            aVar.e(14, this.f404715t);
            ai4 ai4Var = this.f404716u;
            if (ai4Var != null) {
                aVar.i(15, ai4Var.computeSize());
                this.f404716u.writeFields(aVar);
            }
            aVar.e(16, this.f404717v);
            kk kkVar = this.f404718w;
            if (kkVar != null) {
                aVar.i(17, kkVar.computeSize());
                this.f404718w.writeFields(aVar);
            }
            zb4 zb4Var = this.f404719x;
            if (zb4Var != null) {
                aVar.i(18, zb4Var.computeSize());
                this.f404719x.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            i66 i66Var2 = this.f404702d;
            int i17 = (i66Var2 != null ? gl5.a.i(1, i66Var2.computeSize()) + 0 : 0) + gl5.a.h(2, this.f404703e) + gl5.a.e(3, this.f404704f) + gl5.a.e(4, this.f404705g) + gl5.a.h(5, this.f404706h) + gl5.a.g(6, 1, linkedList) + gl5.a.e(7, this.f404708m);
            String str4 = this.f404709n;
            if (str4 != null) {
                i17 += gl5.a.j(8, str4);
            }
            mj0 mj0Var2 = this.f404710o;
            if (mj0Var2 != null) {
                i17 += gl5.a.i(9, mj0Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(10, this.f404711p);
            t85 t85Var2 = this.f404712q;
            if (t85Var2 != null) {
                iE += gl5.a.i(11, t85Var2.computeSize());
            }
            String str5 = this.f404713r;
            if (str5 != null) {
                iE += gl5.a.j(12, str5);
            }
            String str6 = this.f404714s;
            if (str6 != null) {
                iE += gl5.a.j(13, str6);
            }
            int iE2 = iE + gl5.a.e(14, this.f404715t);
            ai4 ai4Var2 = this.f404716u;
            if (ai4Var2 != null) {
                iE2 += gl5.a.i(15, ai4Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(16, this.f404717v);
            kk kkVar2 = this.f404718w;
            if (kkVar2 != null) {
                iE3 += gl5.a.i(17, kkVar2.computeSize());
            }
            zb4 zb4Var2 = this.f404719x;
            return zb4Var2 != null ? iE3 + gl5.a.i(18, zb4Var2.computeSize()) : iE3;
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
        m66 m66Var = (m66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    i66 i66Var3 = new i66();
                    if (bArr2 != null && bArr2.length > 0) {
                        i66Var3.parseFrom(bArr2);
                    }
                    m66Var.f404702d = i66Var3;
                }
                return 0;
            case 2:
                m66Var.f404703e = aVar3.i(iIntValue);
                return 0;
            case 3:
                m66Var.f404704f = aVar3.g(iIntValue);
                return 0;
            case 4:
                m66Var.f404705g = aVar3.g(iIntValue);
                return 0;
            case 5:
                m66Var.f404706h = aVar3.i(iIntValue);
                return 0;
            case 6:
                m66Var.f404707i.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                m66Var.f404708m = aVar3.g(iIntValue);
                return 0;
            case 8:
                m66Var.f404709n = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    mj0 mj0Var3 = new mj0();
                    if (bArr3 != null && bArr3.length > 0) {
                        mj0Var3.parseFrom(bArr3);
                    }
                    m66Var.f404710o = mj0Var3;
                }
                return 0;
            case 10:
                m66Var.f404711p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    t85 t85Var3 = new t85();
                    if (bArr4 != null && bArr4.length > 0) {
                        t85Var3.parseFrom(bArr4);
                    }
                    m66Var.f404712q = t85Var3;
                }
                return 0;
            case 12:
                m66Var.f404713r = aVar3.k(iIntValue);
                return 0;
            case 13:
                m66Var.f404714s = aVar3.k(iIntValue);
                return 0;
            case 14:
                m66Var.f404715t = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    ai4 ai4Var3 = new ai4();
                    if (bArr5 != null && bArr5.length > 0) {
                        ai4Var3.parseFrom(bArr5);
                    }
                    m66Var.f404716u = ai4Var3;
                }
                return 0;
            case 16:
                m66Var.f404717v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    kk kkVar3 = new kk();
                    if (bArr6 != null && bArr6.length > 0) {
                        kkVar3.parseFrom(bArr6);
                    }
                    m66Var.f404718w = kkVar3;
                }
                return 0;
            case 18:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    zb4 zb4Var3 = new zb4();
                    if (bArr7 != null && bArr7.length > 0) {
                        zb4Var3.parseFrom(bArr7);
                    }
                    m66Var.f404719x = zb4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
