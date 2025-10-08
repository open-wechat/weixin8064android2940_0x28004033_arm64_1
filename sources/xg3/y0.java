package xg3;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class y0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f423541d;

    /* renamed from: e, reason: collision with root package name */
    public String f423542e;

    /* renamed from: f, reason: collision with root package name */
    public String f423543f;

    /* renamed from: g, reason: collision with root package name */
    public x0 f423544g;

    /* renamed from: n, reason: collision with root package name */
    public String f423548n;

    /* renamed from: o, reason: collision with root package name */
    public String f423549o;

    /* renamed from: p, reason: collision with root package name */
    public String f423550p;

    /* renamed from: q, reason: collision with root package name */
    public String f423551q;

    /* renamed from: t, reason: collision with root package name */
    public h1 f423554t;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f423545h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f423546i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f423547m = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f423552r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f423553s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) fVar;
        return oy0.f.a(Integer.valueOf(this.f423541d), Integer.valueOf(y0Var.f423541d)) && oy0.f.a(this.f423542e, y0Var.f423542e) && oy0.f.a(this.f423543f, y0Var.f423543f) && oy0.f.a(this.f423544g, y0Var.f423544g) && oy0.f.a(this.f423545h, y0Var.f423545h) && oy0.f.a(this.f423546i, y0Var.f423546i) && oy0.f.a(this.f423547m, y0Var.f423547m) && oy0.f.a(this.f423548n, y0Var.f423548n) && oy0.f.a(this.f423549o, y0Var.f423549o) && oy0.f.a(this.f423550p, y0Var.f423550p) && oy0.f.a(this.f423551q, y0Var.f423551q) && oy0.f.a(this.f423552r, y0Var.f423552r) && oy0.f.a(this.f423553s, y0Var.f423553s) && oy0.f.a(this.f423554t, y0Var.f423554t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f423553s;
        LinkedList linkedList2 = this.f423552r;
        LinkedList linkedList3 = this.f423547m;
        LinkedList linkedList4 = this.f423546i;
        LinkedList linkedList5 = this.f423545h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f423541d);
            String str = this.f423542e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f423543f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            x0 x0Var = this.f423544g;
            if (x0Var != null) {
                aVar.i(4, x0Var.computeSize());
                this.f423544g.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList5);
            aVar.g(6, 8, linkedList4);
            aVar.g(7, 8, linkedList3);
            String str3 = this.f423548n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f423549o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f423550p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f423551q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.g(12, 8, linkedList2);
            aVar.g(13, 8, linkedList);
            h1 h1Var = this.f423554t;
            if (h1Var != null) {
                aVar.i(14, h1Var.computeSize());
                this.f423554t.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f423541d) + 0;
            String str7 = this.f423542e;
            if (str7 != null) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f423543f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            x0 x0Var2 = this.f423544g;
            if (x0Var2 != null) {
                iE += gl5.a.i(4, x0Var2.computeSize());
            }
            int iG = iE + gl5.a.g(5, 8, linkedList5) + gl5.a.g(6, 8, linkedList4) + gl5.a.g(7, 8, linkedList3);
            String str9 = this.f423548n;
            if (str9 != null) {
                iG += gl5.a.j(8, str9);
            }
            String str10 = this.f423549o;
            if (str10 != null) {
                iG += gl5.a.j(9, str10);
            }
            String str11 = this.f423550p;
            if (str11 != null) {
                iG += gl5.a.j(10, str11);
            }
            String str12 = this.f423551q;
            if (str12 != null) {
                iG += gl5.a.j(11, str12);
            }
            int iG2 = iG + gl5.a.g(12, 8, linkedList2) + gl5.a.g(13, 8, linkedList);
            h1 h1Var2 = this.f423554t;
            return h1Var2 != null ? iG2 + gl5.a.i(14, h1Var2.computeSize()) : iG2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        y0 y0Var = (y0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y0Var.f423541d = aVar3.g(iIntValue);
                return 0;
            case 2:
                y0Var.f423542e = aVar3.k(iIntValue);
                return 0;
            case 3:
                y0Var.f423543f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    x0 x0Var3 = new x0();
                    if (bArr2 != null && bArr2.length > 0) {
                        x0Var3.parseFrom(bArr2);
                    }
                    y0Var.f423544g = x0Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    x0 x0Var4 = new x0();
                    if (bArr3 != null && bArr3.length > 0) {
                        x0Var4.parseFrom(bArr3);
                    }
                    y0Var.f423545h.add(x0Var4);
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    x0 x0Var5 = new x0();
                    if (bArr4 != null && bArr4.length > 0) {
                        x0Var5.parseFrom(bArr4);
                    }
                    y0Var.f423546i.add(x0Var5);
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    x0 x0Var6 = new x0();
                    if (bArr5 != null && bArr5.length > 0) {
                        x0Var6.parseFrom(bArr5);
                    }
                    y0Var.f423547m.add(x0Var6);
                }
                return 0;
            case 8:
                y0Var.f423548n = aVar3.k(iIntValue);
                return 0;
            case 9:
                y0Var.f423549o = aVar3.k(iIntValue);
                return 0;
            case 10:
                y0Var.f423550p = aVar3.k(iIntValue);
                return 0;
            case 11:
                y0Var.f423551q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    w0 w0Var = new w0();
                    if (bArr6 != null && bArr6.length > 0) {
                        w0Var.parseFrom(bArr6);
                    }
                    y0Var.f423552r.add(w0Var);
                }
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    w0 w0Var2 = new w0();
                    if (bArr7 != null && bArr7.length > 0) {
                        w0Var2.parseFrom(bArr7);
                    }
                    y0Var.f423553s.add(w0Var2);
                }
                return 0;
            case 14:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    h1 h1Var3 = new h1();
                    if (bArr8 != null && bArr8.length > 0) {
                        h1Var3.parseFrom(bArr8);
                    }
                    y0Var.f423554t = h1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
