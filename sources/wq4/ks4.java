package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class ks4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f403407d;

    /* renamed from: g */
    public String f403410g;

    /* renamed from: n */
    public fs4 f403414n;

    /* renamed from: e */
    public long f403408e = 0;

    /* renamed from: f */
    public int f403409f = 0;

    /* renamed from: h */
    public int f403411h = -1;

    /* renamed from: i */
    public long f403412i = 0;

    /* renamed from: m */
    public long f403413m = 0;

    /* renamed from: o */
    public String f403415o = "";

    /* renamed from: p */
    public boolean f403416p = false;

    /* renamed from: q */
    public String f403417q = "";

    /* renamed from: r */
    public String f403418r = "";

    /* renamed from: s */
    public int f403419s = -1;

    /* renamed from: t */
    public boolean f403420t = false;

    /* renamed from: u */
    public int f403421u = 0;

    /* renamed from: v */
    public String f403422v = "";

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ks4)) {
            return false;
        }
        ks4 ks4Var = (ks4) fVar;
        return oy0.f.a(this.f403407d, ks4Var.f403407d) && oy0.f.a(Long.valueOf(this.f403408e), Long.valueOf(ks4Var.f403408e)) && oy0.f.a(Integer.valueOf(this.f403409f), Integer.valueOf(ks4Var.f403409f)) && oy0.f.a(this.f403410g, ks4Var.f403410g) && oy0.f.a(Integer.valueOf(this.f403411h), Integer.valueOf(ks4Var.f403411h)) && oy0.f.a(Long.valueOf(this.f403412i), Long.valueOf(ks4Var.f403412i)) && oy0.f.a(Long.valueOf(this.f403413m), Long.valueOf(ks4Var.f403413m)) && oy0.f.a(this.f403414n, ks4Var.f403414n) && oy0.f.a(this.f403415o, ks4Var.f403415o) && oy0.f.a(Boolean.valueOf(this.f403416p), Boolean.valueOf(ks4Var.f403416p)) && oy0.f.a(this.f403417q, ks4Var.f403417q) && oy0.f.a(this.f403418r, ks4Var.f403418r) && oy0.f.a(Integer.valueOf(this.f403419s), Integer.valueOf(ks4Var.f403419s)) && oy0.f.a(Boolean.valueOf(this.f403420t), Boolean.valueOf(ks4Var.f403420t)) && oy0.f.a(Integer.valueOf(this.f403421u), Integer.valueOf(ks4Var.f403421u)) && oy0.f.a(this.f403422v, ks4Var.f403422v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403407d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f403408e);
            aVar.e(3, this.f403409f);
            String str2 = this.f403410g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f403411h);
            aVar.h(6, this.f403412i);
            aVar.h(7, this.f403413m);
            fs4 fs4Var = this.f403414n;
            if (fs4Var != null) {
                aVar.i(8, fs4Var.computeSize());
                this.f403414n.writeFields(aVar);
            }
            String str3 = this.f403415o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.a(10, this.f403416p);
            String str4 = this.f403417q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f403418r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            aVar.e(13, this.f403419s);
            aVar.a(14, this.f403420t);
            aVar.e(15, this.f403421u);
            String str6 = this.f403422v;
            if (str6 != null) {
                aVar.j(16, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f403407d;
            int iJ = (str7 != null ? gl5.a.j(1, str7) + 0 : 0) + gl5.a.h(2, this.f403408e) + gl5.a.e(3, this.f403409f);
            String str8 = this.f403410g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            int iE = iJ + gl5.a.e(5, this.f403411h) + gl5.a.h(6, this.f403412i) + gl5.a.h(7, this.f403413m);
            fs4 fs4Var2 = this.f403414n;
            if (fs4Var2 != null) {
                iE += gl5.a.i(8, fs4Var2.computeSize());
            }
            String str9 = this.f403415o;
            if (str9 != null) {
                iE += gl5.a.j(9, str9);
            }
            int iA = iE + gl5.a.a(10, this.f403416p);
            String str10 = this.f403417q;
            if (str10 != null) {
                iA += gl5.a.j(11, str10);
            }
            String str11 = this.f403418r;
            if (str11 != null) {
                iA += gl5.a.j(12, str11);
            }
            int iE2 = iA + gl5.a.e(13, this.f403419s) + gl5.a.a(14, this.f403420t) + gl5.a.e(15, this.f403421u);
            String str12 = this.f403422v;
            return str12 != null ? iE2 + gl5.a.j(16, str12) : iE2;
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
        ks4 ks4Var = (ks4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ks4Var.f403407d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ks4Var.f403408e = aVar3.i(iIntValue);
                return 0;
            case 3:
                ks4Var.f403409f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ks4Var.f403410g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ks4Var.f403411h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ks4Var.f403412i = aVar3.i(iIntValue);
                return 0;
            case 7:
                ks4Var.f403413m = aVar3.i(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fs4 fs4Var3 = new fs4();
                    if (bArr != null && bArr.length > 0) {
                        fs4Var3.parseFrom(bArr);
                    }
                    ks4Var.f403414n = fs4Var3;
                }
                return 0;
            case 9:
                ks4Var.f403415o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ks4Var.f403416p = aVar3.c(iIntValue);
                return 0;
            case 11:
                ks4Var.f403417q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ks4Var.f403418r = aVar3.k(iIntValue);
                return 0;
            case 13:
                ks4Var.f403419s = aVar3.g(iIntValue);
                return 0;
            case 14:
                ks4Var.f403420t = aVar3.c(iIntValue);
                return 0;
            case 15:
                ks4Var.f403421u = aVar3.g(iIntValue);
                return 0;
            case 16:
                ks4Var.f403422v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
