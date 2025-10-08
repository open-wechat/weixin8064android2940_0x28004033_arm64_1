package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class z81 extends com.tencent.mm.protobuf.f {
    public br2 A;
    public int B;
    public FinderJumpInfo C;
    public int D;

    /* renamed from: d, reason: collision with root package name */
    public String f415822d;

    /* renamed from: e, reason: collision with root package name */
    public int f415823e;

    /* renamed from: f, reason: collision with root package name */
    public int f415824f;

    /* renamed from: h, reason: collision with root package name */
    public String f415826h;

    /* renamed from: i, reason: collision with root package name */
    public String f415827i;

    /* renamed from: m, reason: collision with root package name */
    public String f415828m;

    /* renamed from: o, reason: collision with root package name */
    public String f415830o;

    /* renamed from: r, reason: collision with root package name */
    public ar2 f415833r;

    /* renamed from: s, reason: collision with root package name */
    public String f415834s;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415836u;

    /* renamed from: x, reason: collision with root package name */
    public d91 f415839x;

    /* renamed from: y, reason: collision with root package name */
    public int f415840y;

    /* renamed from: z, reason: collision with root package name */
    public e91 f415841z;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f415825g = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f415829n = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f415831p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f415832q = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f415835t = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f415837v = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f415838w = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z81)) {
            return false;
        }
        z81 z81Var = (z81) fVar;
        return oy0.f.a(this.f415822d, z81Var.f415822d) && oy0.f.a(Integer.valueOf(this.f415823e), Integer.valueOf(z81Var.f415823e)) && oy0.f.a(Integer.valueOf(this.f415824f), Integer.valueOf(z81Var.f415824f)) && oy0.f.a(this.f415825g, z81Var.f415825g) && oy0.f.a(this.f415826h, z81Var.f415826h) && oy0.f.a(this.f415827i, z81Var.f415827i) && oy0.f.a(this.f415828m, z81Var.f415828m) && oy0.f.a(this.f415829n, z81Var.f415829n) && oy0.f.a(this.f415830o, z81Var.f415830o) && oy0.f.a(this.f415831p, z81Var.f415831p) && oy0.f.a(this.f415832q, z81Var.f415832q) && oy0.f.a(this.f415833r, z81Var.f415833r) && oy0.f.a(this.f415834s, z81Var.f415834s) && oy0.f.a(this.f415835t, z81Var.f415835t) && oy0.f.a(this.f415836u, z81Var.f415836u) && oy0.f.a(this.f415837v, z81Var.f415837v) && oy0.f.a(this.f415838w, z81Var.f415838w) && oy0.f.a(this.f415839x, z81Var.f415839x) && oy0.f.a(Integer.valueOf(this.f415840y), Integer.valueOf(z81Var.f415840y)) && oy0.f.a(this.f415841z, z81Var.f415841z) && oy0.f.a(this.A, z81Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(z81Var.B)) && oy0.f.a(this.C, z81Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(z81Var.D));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415838w;
        LinkedList linkedList2 = this.f415837v;
        LinkedList linkedList3 = this.f415835t;
        LinkedList linkedList4 = this.f415832q;
        LinkedList linkedList5 = this.f415831p;
        LinkedList linkedList6 = this.f415829n;
        LinkedList linkedList7 = this.f415825g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415822d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415823e);
            aVar.e(3, this.f415824f);
            aVar.g(4, 1, linkedList7);
            String str2 = this.f415826h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f415827i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f415828m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.g(8, 1, linkedList6);
            String str5 = this.f415830o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.g(10, 8, linkedList5);
            aVar.g(11, 1, linkedList4);
            ar2 ar2Var = this.f415833r;
            if (ar2Var != null) {
                aVar.i(12, ar2Var.computeSize());
                this.f415833r.writeFields(aVar);
            }
            String str6 = this.f415834s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            aVar.g(14, 1, linkedList3);
            com.tencent.mm.protobuf.g gVar = this.f415836u;
            if (gVar != null) {
                aVar.b(15, gVar);
            }
            aVar.g(16, 8, linkedList2);
            aVar.g(17, 8, linkedList);
            d91 d91Var = this.f415839x;
            if (d91Var != null) {
                aVar.i(18, d91Var.computeSize());
                this.f415839x.writeFields(aVar);
            }
            aVar.e(19, this.f415840y);
            e91 e91Var = this.f415841z;
            if (e91Var != null) {
                aVar.i(20, e91Var.computeSize());
                this.f415841z.writeFields(aVar);
            }
            br2 br2Var = this.A;
            if (br2Var != null) {
                aVar.i(21, br2Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.e(22, this.B);
            FinderJumpInfo finderJumpInfo = this.C;
            if (finderJumpInfo != null) {
                aVar.i(23, finderJumpInfo.computeSize());
                this.C.writeFields(aVar);
            }
            aVar.e(24, this.D);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f415822d;
            int iJ = (str7 != null ? gl5.a.j(1, str7) + 0 : 0) + gl5.a.e(2, this.f415823e) + gl5.a.e(3, this.f415824f) + gl5.a.g(4, 1, linkedList7);
            String str8 = this.f415826h;
            if (str8 != null) {
                iJ += gl5.a.j(5, str8);
            }
            String str9 = this.f415827i;
            if (str9 != null) {
                iJ += gl5.a.j(6, str9);
            }
            String str10 = this.f415828m;
            if (str10 != null) {
                iJ += gl5.a.j(7, str10);
            }
            int iG = iJ + gl5.a.g(8, 1, linkedList6);
            String str11 = this.f415830o;
            if (str11 != null) {
                iG += gl5.a.j(9, str11);
            }
            int iG2 = iG + gl5.a.g(10, 8, linkedList5) + gl5.a.g(11, 1, linkedList4);
            ar2 ar2Var2 = this.f415833r;
            if (ar2Var2 != null) {
                iG2 += gl5.a.i(12, ar2Var2.computeSize());
            }
            String str12 = this.f415834s;
            if (str12 != null) {
                iG2 += gl5.a.j(13, str12);
            }
            int iG3 = iG2 + gl5.a.g(14, 1, linkedList3);
            com.tencent.mm.protobuf.g gVar2 = this.f415836u;
            if (gVar2 != null) {
                iG3 += gl5.a.b(15, gVar2);
            }
            int iG4 = iG3 + gl5.a.g(16, 8, linkedList2) + gl5.a.g(17, 8, linkedList);
            d91 d91Var2 = this.f415839x;
            if (d91Var2 != null) {
                iG4 += gl5.a.i(18, d91Var2.computeSize());
            }
            int iE = iG4 + gl5.a.e(19, this.f415840y);
            e91 e91Var2 = this.f415841z;
            if (e91Var2 != null) {
                iE += gl5.a.i(20, e91Var2.computeSize());
            }
            br2 br2Var2 = this.A;
            if (br2Var2 != null) {
                iE += gl5.a.i(21, br2Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(22, this.B);
            FinderJumpInfo finderJumpInfo2 = this.C;
            if (finderJumpInfo2 != null) {
                iE2 += gl5.a.i(23, finderJumpInfo2.computeSize());
            }
            return iE2 + gl5.a.e(24, this.D);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList7.clear();
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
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
        z81 z81Var = (z81) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z81Var.f415822d = aVar3.k(iIntValue);
                return 0;
            case 2:
                z81Var.f415823e = aVar3.g(iIntValue);
                return 0;
            case 3:
                z81Var.f415824f = aVar3.g(iIntValue);
                return 0;
            case 4:
                z81Var.f415825g.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                z81Var.f415826h = aVar3.k(iIntValue);
                return 0;
            case 6:
                z81Var.f415827i = aVar3.k(iIntValue);
                return 0;
            case 7:
                z81Var.f415828m = aVar3.k(iIntValue);
                return 0;
            case 8:
                z81Var.f415829n.add(aVar3.k(iIntValue));
                return 0;
            case 9:
                z81Var.f415830o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    g91 g91Var = new g91();
                    if (bArr2 != null && bArr2.length > 0) {
                        g91Var.parseFrom(bArr2);
                    }
                    z81Var.f415831p.add(g91Var);
                }
                return 0;
            case 11:
                z81Var.f415832q.add(aVar3.k(iIntValue));
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ar2 ar2Var3 = new ar2();
                    if (bArr3 != null && bArr3.length > 0) {
                        ar2Var3.parseFrom(bArr3);
                    }
                    z81Var.f415833r = ar2Var3;
                }
                return 0;
            case 13:
                z81Var.f415834s = aVar3.k(iIntValue);
                return 0;
            case 14:
                z81Var.f415835t.add(aVar3.k(iIntValue));
                return 0;
            case 15:
                z81Var.f415836u = aVar3.d(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    b91 b91Var = new b91();
                    if (bArr4 != null && bArr4.length > 0) {
                        b91Var.parseFrom(bArr4);
                    }
                    z81Var.f415837v.add(b91Var);
                }
                return 0;
            case 17:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    i91 i91Var = new i91();
                    if (bArr5 != null && bArr5.length > 0) {
                        i91Var.parseFrom(bArr5);
                    }
                    z81Var.f415838w.add(i91Var);
                }
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    d91 d91Var3 = new d91();
                    if (bArr6 != null && bArr6.length > 0) {
                        d91Var3.parseFrom(bArr6);
                    }
                    z81Var.f415839x = d91Var3;
                }
                return 0;
            case 19:
                z81Var.f415840y = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    e91 e91Var3 = new e91();
                    if (bArr7 != null && bArr7.length > 0) {
                        e91Var3.parseFrom(bArr7);
                    }
                    z81Var.f415841z = e91Var3;
                }
                return 0;
            case 21:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    br2 br2Var3 = new br2();
                    if (bArr8 != null && bArr8.length > 0) {
                        br2Var3.parseFrom(bArr8);
                    }
                    z81Var.A = br2Var3;
                }
                return 0;
            case 22:
                z81Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    FinderJumpInfo finderJumpInfo3 = new FinderJumpInfo();
                    if (bArr9 != null && bArr9.length > 0) {
                        finderJumpInfo3.parseFrom(bArr9);
                    }
                    z81Var.C = finderJumpInfo3;
                }
                return 0;
            case 24:
                z81Var.D = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
