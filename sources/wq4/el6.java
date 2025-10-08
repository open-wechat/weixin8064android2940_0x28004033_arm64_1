package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class el6 extends df5 {

    /* renamed from: d */
    public int f398271d;

    /* renamed from: e */
    public int f398272e;

    /* renamed from: g */
    public String f398274g;

    /* renamed from: h */
    public int f398275h;

    /* renamed from: m */
    public int f398277m;

    /* renamed from: o */
    public nh5 f398279o;

    /* renamed from: p */
    public nh5 f398280p;

    /* renamed from: q */
    public int f398281q;

    /* renamed from: r */
    public String f398282r;

    /* renamed from: f */
    public LinkedList f398273f = new LinkedList();

    /* renamed from: i */
    public LinkedList f398276i = new LinkedList();

    /* renamed from: n */
    public final LinkedList f398278n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof el6)) {
            return false;
        }
        el6 el6Var = (el6) fVar;
        return oy0.f.a(this.BaseRequest, el6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f398271d), Integer.valueOf(el6Var.f398271d)) && oy0.f.a(Integer.valueOf(this.f398272e), Integer.valueOf(el6Var.f398272e)) && oy0.f.a(this.f398273f, el6Var.f398273f) && oy0.f.a(this.f398274g, el6Var.f398274g) && oy0.f.a(Integer.valueOf(this.f398275h), Integer.valueOf(el6Var.f398275h)) && oy0.f.a(this.f398276i, el6Var.f398276i) && oy0.f.a(Integer.valueOf(this.f398277m), Integer.valueOf(el6Var.f398277m)) && oy0.f.a(this.f398278n, el6Var.f398278n) && oy0.f.a(this.f398279o, el6Var.f398279o) && oy0.f.a(this.f398280p, el6Var.f398280p) && oy0.f.a(Integer.valueOf(this.f398281q), Integer.valueOf(el6Var.f398281q)) && oy0.f.a(this.f398282r, el6Var.f398282r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398278n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f398271d);
            aVar.e(3, this.f398272e);
            aVar.g(4, 8, this.f398273f);
            String str = this.f398274g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f398275h);
            aVar.k(7, 2, this.f398276i);
            aVar.e(8, this.f398277m);
            aVar.g(9, 8, linkedList);
            nh5 nh5Var = this.f398279o;
            if (nh5Var != null) {
                aVar.i(10, nh5Var.computeSize());
                this.f398279o.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f398280p;
            if (nh5Var2 != null) {
                aVar.i(11, nh5Var2.computeSize());
                this.f398280p.writeFields(aVar);
            }
            aVar.e(12, this.f398281q);
            String str2 = this.f398282r;
            if (str2 == null) {
                return 0;
            }
            aVar.j(13, str2);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398271d) + gl5.a.e(3, this.f398272e) + gl5.a.g(4, 8, this.f398273f);
            String str3 = this.f398274g;
            if (str3 != null) {
                i17 += gl5.a.j(5, str3);
            }
            int iE = i17 + gl5.a.e(6, this.f398275h) + gl5.a.k(7, 2, this.f398276i) + gl5.a.e(8, this.f398277m) + gl5.a.g(9, 8, linkedList);
            nh5 nh5Var3 = this.f398279o;
            if (nh5Var3 != null) {
                iE += gl5.a.i(10, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f398280p;
            if (nh5Var4 != null) {
                iE += gl5.a.i(11, nh5Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(12, this.f398281q);
            String str4 = this.f398282r;
            return str4 != null ? iE2 + gl5.a.j(13, str4) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f398273f.clear();
            this.f398276i.clear();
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
        el6 el6Var = (el6) objArr[1];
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
                    el6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                el6Var.f398271d = aVar3.g(iIntValue);
                return 0;
            case 3:
                el6Var.f398272e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    zk6 zk6Var = new zk6();
                    if (bArr3 != null && bArr3.length > 0) {
                        zk6Var.parseFrom(bArr3);
                    }
                    el6Var.f398273f.add(zk6Var);
                }
                return 0;
            case 5:
                el6Var.f398274g = aVar3.k(iIntValue);
                return 0;
            case 6:
                el6Var.f398275h = aVar3.g(iIntValue);
                return 0;
            case 7:
                byte[] bArr4 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr4, 0, bArr4.length);
                LinkedList linkedList2 = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList2.add(Integer.valueOf(aVar4.f()));
                }
                el6Var.f398276i = linkedList2;
                return 0;
            case 8:
                el6Var.f398277m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ3.get(i26);
                    bl6 bl6Var = new bl6();
                    if (bArr5 != null && bArr5.length > 0) {
                        bl6Var.parseFrom(bArr5);
                    }
                    el6Var.f398278n.add(bl6Var);
                }
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var5 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var5.b(bArr6);
                    }
                    el6Var.f398279o = nh5Var5;
                }
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var6 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var6.b(bArr7);
                    }
                    el6Var.f398280p = nh5Var6;
                }
                return 0;
            case 12:
                el6Var.f398281q = aVar3.g(iIntValue);
                return 0;
            case 13:
                el6Var.f398282r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
