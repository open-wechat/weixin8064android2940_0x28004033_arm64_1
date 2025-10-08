package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class wi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413424d;

    /* renamed from: e, reason: collision with root package name */
    public int f413425e;

    /* renamed from: f, reason: collision with root package name */
    public String f413426f;

    /* renamed from: g, reason: collision with root package name */
    public String f413427g;

    /* renamed from: h, reason: collision with root package name */
    public String f413428h;

    /* renamed from: i, reason: collision with root package name */
    public String f413429i;

    /* renamed from: m, reason: collision with root package name */
    public int f413430m;

    /* renamed from: n, reason: collision with root package name */
    public int f413431n;

    /* renamed from: o, reason: collision with root package name */
    public int f413432o;

    /* renamed from: p, reason: collision with root package name */
    public int f413433p;

    /* renamed from: q, reason: collision with root package name */
    public m30 f413434q;

    /* renamed from: r, reason: collision with root package name */
    public int f413435r;

    /* renamed from: s, reason: collision with root package name */
    public int f413436s;

    /* renamed from: t, reason: collision with root package name */
    public int f413437t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f413438u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wi)) {
            return false;
        }
        wi wiVar = (wi) fVar;
        return oy0.f.a(Integer.valueOf(this.f413424d), Integer.valueOf(wiVar.f413424d)) && oy0.f.a(Integer.valueOf(this.f413425e), Integer.valueOf(wiVar.f413425e)) && oy0.f.a(this.f413426f, wiVar.f413426f) && oy0.f.a(this.f413427g, wiVar.f413427g) && oy0.f.a(this.f413428h, wiVar.f413428h) && oy0.f.a(this.f413429i, wiVar.f413429i) && oy0.f.a(Integer.valueOf(this.f413430m), Integer.valueOf(wiVar.f413430m)) && oy0.f.a(Integer.valueOf(this.f413431n), Integer.valueOf(wiVar.f413431n)) && oy0.f.a(Integer.valueOf(this.f413432o), Integer.valueOf(wiVar.f413432o)) && oy0.f.a(Integer.valueOf(this.f413433p), Integer.valueOf(wiVar.f413433p)) && oy0.f.a(this.f413434q, wiVar.f413434q) && oy0.f.a(Integer.valueOf(this.f413435r), Integer.valueOf(wiVar.f413435r)) && oy0.f.a(Integer.valueOf(this.f413436s), Integer.valueOf(wiVar.f413436s)) && oy0.f.a(Integer.valueOf(this.f413437t), Integer.valueOf(wiVar.f413437t)) && oy0.f.a(Integer.valueOf(this.f413438u), Integer.valueOf(wiVar.f413438u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413424d);
            aVar.e(2, this.f413425e);
            String str = this.f413426f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f413427g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f413428h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f413429i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f413430m);
            aVar.e(8, this.f413431n);
            aVar.e(9, this.f413432o);
            aVar.e(10, this.f413433p);
            m30 m30Var = this.f413434q;
            if (m30Var != null) {
                aVar.i(11, m30Var.computeSize());
                this.f413434q.writeFields(aVar);
            }
            aVar.e(12, this.f413435r);
            aVar.e(13, this.f413436s);
            aVar.e(14, this.f413437t);
            aVar.e(15, this.f413438u);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413424d) + 0 + gl5.a.e(2, this.f413425e);
            String str5 = this.f413426f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f413427g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f413428h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f413429i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            int iE2 = iE + gl5.a.e(7, this.f413430m) + gl5.a.e(8, this.f413431n) + gl5.a.e(9, this.f413432o) + gl5.a.e(10, this.f413433p);
            m30 m30Var2 = this.f413434q;
            if (m30Var2 != null) {
                iE2 += gl5.a.i(11, m30Var2.computeSize());
            }
            return iE2 + gl5.a.e(12, this.f413435r) + gl5.a.e(13, this.f413436s) + gl5.a.e(14, this.f413437t) + gl5.a.e(15, this.f413438u);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        wi wiVar = (wi) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wiVar.f413424d = aVar3.g(iIntValue);
                return 0;
            case 2:
                wiVar.f413425e = aVar3.g(iIntValue);
                return 0;
            case 3:
                wiVar.f413426f = aVar3.k(iIntValue);
                return 0;
            case 4:
                wiVar.f413427g = aVar3.k(iIntValue);
                return 0;
            case 5:
                wiVar.f413428h = aVar3.k(iIntValue);
                return 0;
            case 6:
                wiVar.f413429i = aVar3.k(iIntValue);
                return 0;
            case 7:
                wiVar.f413430m = aVar3.g(iIntValue);
                return 0;
            case 8:
                wiVar.f413431n = aVar3.g(iIntValue);
                return 0;
            case 9:
                wiVar.f413432o = aVar3.g(iIntValue);
                return 0;
            case 10:
                wiVar.f413433p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    m30 m30Var3 = new m30();
                    if (bArr != null && bArr.length > 0) {
                        m30Var3.parseFrom(bArr);
                    }
                    wiVar.f413434q = m30Var3;
                }
                return 0;
            case 12:
                wiVar.f413435r = aVar3.g(iIntValue);
                return 0;
            case 13:
                wiVar.f413436s = aVar3.g(iIntValue);
                return 0;
            case 14:
                wiVar.f413437t = aVar3.g(iIntValue);
                return 0;
            case 15:
                wiVar.f413438u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
