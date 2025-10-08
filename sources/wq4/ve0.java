package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class ve0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public float f412432d;

    /* renamed from: e */
    public float f412433e;

    /* renamed from: f */
    public int f412434f;

    /* renamed from: g */
    public String f412435g;

    /* renamed from: h */
    public String f412436h;

    /* renamed from: i */
    public float f412437i;

    /* renamed from: m */
    public int f412438m;

    /* renamed from: n */
    public String f412439n;

    /* renamed from: o */
    public int f412440o;

    /* renamed from: p */
    public int f412441p;

    /* renamed from: q */
    public h16 f412442q;

    /* renamed from: r */
    public pe0 f412443r;

    /* renamed from: s */
    public on f412444s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ve0)) {
            return false;
        }
        ve0 ve0Var = (ve0) fVar;
        return oy0.f.a(Float.valueOf(this.f412432d), Float.valueOf(ve0Var.f412432d)) && oy0.f.a(Float.valueOf(this.f412433e), Float.valueOf(ve0Var.f412433e)) && oy0.f.a(Integer.valueOf(this.f412434f), Integer.valueOf(ve0Var.f412434f)) && oy0.f.a(this.f412435g, ve0Var.f412435g) && oy0.f.a(this.f412436h, ve0Var.f412436h) && oy0.f.a(Float.valueOf(this.f412437i), Float.valueOf(ve0Var.f412437i)) && oy0.f.a(Integer.valueOf(this.f412438m), Integer.valueOf(ve0Var.f412438m)) && oy0.f.a(this.f412439n, ve0Var.f412439n) && oy0.f.a(Integer.valueOf(this.f412440o), Integer.valueOf(ve0Var.f412440o)) && oy0.f.a(Integer.valueOf(this.f412441p), Integer.valueOf(ve0Var.f412441p)) && oy0.f.a(this.f412442q, ve0Var.f412442q) && oy0.f.a(this.f412443r, ve0Var.f412443r) && oy0.f.a(this.f412444s, ve0Var.f412444s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f412432d);
            aVar.d(2, this.f412433e);
            aVar.e(3, this.f412434f);
            String str = this.f412435g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f412436h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.d(6, this.f412437i);
            aVar.e(7, this.f412438m);
            String str3 = this.f412439n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f412440o);
            aVar.e(10, this.f412441p);
            h16 h16Var = this.f412442q;
            if (h16Var != null) {
                aVar.i(11, h16Var.computeSize());
                this.f412442q.writeFields(aVar);
            }
            pe0 pe0Var = this.f412443r;
            if (pe0Var != null) {
                aVar.i(12, pe0Var.computeSize());
                this.f412443r.writeFields(aVar);
            }
            on onVar = this.f412444s;
            if (onVar == null) {
                return 0;
            }
            aVar.i(13, onVar.computeSize());
            this.f412444s.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f412432d) + 0 + gl5.a.d(2, this.f412433e) + gl5.a.e(3, this.f412434f);
            String str4 = this.f412435g;
            if (str4 != null) {
                iD += gl5.a.j(4, str4);
            }
            String str5 = this.f412436h;
            if (str5 != null) {
                iD += gl5.a.j(5, str5);
            }
            int iD2 = iD + gl5.a.d(6, this.f412437i) + gl5.a.e(7, this.f412438m);
            String str6 = this.f412439n;
            if (str6 != null) {
                iD2 += gl5.a.j(8, str6);
            }
            int iE = iD2 + gl5.a.e(9, this.f412440o) + gl5.a.e(10, this.f412441p);
            h16 h16Var2 = this.f412442q;
            if (h16Var2 != null) {
                iE += gl5.a.i(11, h16Var2.computeSize());
            }
            pe0 pe0Var2 = this.f412443r;
            if (pe0Var2 != null) {
                iE += gl5.a.i(12, pe0Var2.computeSize());
            }
            on onVar2 = this.f412444s;
            return onVar2 != null ? iE + gl5.a.i(13, onVar2.computeSize()) : iE;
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
        ve0 ve0Var = (ve0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ve0Var.f412432d = aVar3.f(iIntValue);
                return 0;
            case 2:
                ve0Var.f412433e = aVar3.f(iIntValue);
                return 0;
            case 3:
                ve0Var.f412434f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ve0Var.f412435g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ve0Var.f412436h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ve0Var.f412437i = aVar3.f(iIntValue);
                return 0;
            case 7:
                ve0Var.f412438m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ve0Var.f412439n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ve0Var.f412440o = aVar3.g(iIntValue);
                return 0;
            case 10:
                ve0Var.f412441p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    h16 h16Var3 = new h16();
                    if (bArr != null && bArr.length > 0) {
                        h16Var3.parseFrom(bArr);
                    }
                    ve0Var.f412442q = h16Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    pe0 pe0Var3 = new pe0();
                    if (bArr2 != null && bArr2.length > 0) {
                        pe0Var3.parseFrom(bArr2);
                    }
                    ve0Var.f412443r = pe0Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    on onVar3 = new on();
                    if (bArr3 != null && bArr3.length > 0) {
                        onVar3.parseFrom(bArr3);
                    }
                    ve0Var.f412444s = onVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
