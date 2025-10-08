package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g84 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f399702d;

    /* renamed from: e */
    public long f399703e;

    /* renamed from: f */
    public long f399704f;

    /* renamed from: g */
    public long f399705g;

    /* renamed from: h */
    public long f399706h;

    /* renamed from: i */
    public long f399707i;

    /* renamed from: m */
    public long f399708m;

    /* renamed from: o */
    public long f399710o;

    /* renamed from: p */
    public boolean f399711p;

    /* renamed from: q */
    public double f399712q;

    /* renamed from: t */
    public kb6 f399715t;

    /* renamed from: u */
    public String f399716u;

    /* renamed from: n */
    public final LinkedList f399709n = new LinkedList();

    /* renamed from: r */
    public final LinkedList f399713r = new LinkedList();

    /* renamed from: s */
    public final LinkedList f399714s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g84)) {
            return false;
        }
        g84 g84Var = (g84) fVar;
        return oy0.f.a(Long.valueOf(this.f399702d), Long.valueOf(g84Var.f399702d)) && oy0.f.a(Long.valueOf(this.f399703e), Long.valueOf(g84Var.f399703e)) && oy0.f.a(Long.valueOf(this.f399704f), Long.valueOf(g84Var.f399704f)) && oy0.f.a(Long.valueOf(this.f399705g), Long.valueOf(g84Var.f399705g)) && oy0.f.a(Long.valueOf(this.f399706h), Long.valueOf(g84Var.f399706h)) && oy0.f.a(Long.valueOf(this.f399707i), Long.valueOf(g84Var.f399707i)) && oy0.f.a(Long.valueOf(this.f399708m), Long.valueOf(g84Var.f399708m)) && oy0.f.a(this.f399709n, g84Var.f399709n) && oy0.f.a(Long.valueOf(this.f399710o), Long.valueOf(g84Var.f399710o)) && oy0.f.a(Boolean.valueOf(this.f399711p), Boolean.valueOf(g84Var.f399711p)) && oy0.f.a(Double.valueOf(this.f399712q), Double.valueOf(g84Var.f399712q)) && oy0.f.a(this.f399713r, g84Var.f399713r) && oy0.f.a(this.f399714s, g84Var.f399714s) && oy0.f.a(this.f399715t, g84Var.f399715t) && oy0.f.a(this.f399716u, g84Var.f399716u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399714s;
        LinkedList linkedList2 = this.f399713r;
        LinkedList linkedList3 = this.f399709n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f399702d);
            aVar.h(2, this.f399703e);
            aVar.h(3, this.f399704f);
            aVar.h(4, this.f399705g);
            aVar.h(5, this.f399706h);
            aVar.h(6, this.f399707i);
            aVar.h(7, this.f399708m);
            aVar.g(8, 8, linkedList3);
            aVar.h(9, this.f399710o);
            aVar.a(10, this.f399711p);
            aVar.c(11, this.f399712q);
            aVar.g(12, 8, linkedList2);
            aVar.g(13, 8, linkedList);
            kb6 kb6Var = this.f399715t;
            if (kb6Var != null) {
                aVar.i(14, kb6Var.computeSize());
                this.f399715t.writeFields(aVar);
            }
            String str = this.f399716u;
            if (str != null) {
                aVar.j(15, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f399702d) + 0 + gl5.a.h(2, this.f399703e) + gl5.a.h(3, this.f399704f) + gl5.a.h(4, this.f399705g) + gl5.a.h(5, this.f399706h) + gl5.a.h(6, this.f399707i) + gl5.a.h(7, this.f399708m) + gl5.a.g(8, 8, linkedList3) + gl5.a.h(9, this.f399710o) + gl5.a.a(10, this.f399711p) + gl5.a.c(11, this.f399712q) + gl5.a.g(12, 8, linkedList2) + gl5.a.g(13, 8, linkedList);
            kb6 kb6Var2 = this.f399715t;
            if (kb6Var2 != null) {
                iH += gl5.a.i(14, kb6Var2.computeSize());
            }
            String str2 = this.f399716u;
            return str2 != null ? iH + gl5.a.j(15, str2) : iH;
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
        g84 g84Var = (g84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                g84Var.f399702d = aVar3.i(iIntValue);
                return 0;
            case 2:
                g84Var.f399703e = aVar3.i(iIntValue);
                return 0;
            case 3:
                g84Var.f399704f = aVar3.i(iIntValue);
                return 0;
            case 4:
                g84Var.f399705g = aVar3.i(iIntValue);
                return 0;
            case 5:
                g84Var.f399706h = aVar3.i(iIntValue);
                return 0;
            case 6:
                g84Var.f399707i = aVar3.i(iIntValue);
                return 0;
            case 7:
                g84Var.f399708m = aVar3.i(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    yy6 yy6Var = new yy6();
                    if (bArr2 != null && bArr2.length > 0) {
                        yy6Var.parseFrom(bArr2);
                    }
                    g84Var.f399709n.add(yy6Var);
                }
                return 0;
            case 9:
                g84Var.f399710o = aVar3.i(iIntValue);
                return 0;
            case 10:
                g84Var.f399711p = aVar3.c(iIntValue);
                return 0;
            case 11:
                g84Var.f399712q = aVar3.e(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    yy6 yy6Var2 = new yy6();
                    if (bArr3 != null && bArr3.length > 0) {
                        yy6Var2.parseFrom(bArr3);
                    }
                    g84Var.f399713r.add(yy6Var2);
                }
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    mc6 mc6Var = new mc6();
                    if (bArr4 != null && bArr4.length > 0) {
                        mc6Var.parseFrom(bArr4);
                    }
                    g84Var.f399714s.add(mc6Var);
                }
                return 0;
            case 14:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    kb6 kb6Var3 = new kb6();
                    if (bArr5 != null && bArr5.length > 0) {
                        kb6Var3.parseFrom(bArr5);
                    }
                    g84Var.f399715t = kb6Var3;
                }
                return 0;
            case 15:
                g84Var.f399716u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
