package com.tencent.wechat.aff.iam_scan;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class d0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f202788d = "";

    /* renamed from: e */
    public String f202789e = "";

    /* renamed from: f */
    public boolean f202790f = false;

    /* renamed from: g */
    public String f202791g = "";

    /* renamed from: h */
    public boolean f202792h = false;

    /* renamed from: i */
    public String f202793i = "";

    /* renamed from: m */
    public boolean f202794m = false;

    /* renamed from: n */
    public String f202795n = "";

    /* renamed from: o */
    public String f202796o = "";

    /* renamed from: p */
    public String f202797p = "";

    /* renamed from: q */
    public String f202798q = "";

    /* renamed from: r */
    public String f202799r = "";

    /* renamed from: s */
    public final LinkedList f202800s = new LinkedList();

    /* renamed from: t */
    public int f202801t = 0;

    /* renamed from: u */
    public final LinkedList f202802u = new LinkedList();

    /* renamed from: v */
    public final LinkedList f202803v = new LinkedList();

    /* renamed from: w */
    public p f202804w = p.Unknown;

    /* renamed from: x */
    public m f202805x = m.SCAN_VIDEO;

    static {
        new d0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) fVar;
        return oy0.f.a(this.f202788d, d0Var.f202788d) && oy0.f.a(this.f202789e, d0Var.f202789e) && oy0.f.a(Boolean.valueOf(this.f202790f), Boolean.valueOf(d0Var.f202790f)) && oy0.f.a(this.f202791g, d0Var.f202791g) && oy0.f.a(Boolean.valueOf(this.f202792h), Boolean.valueOf(d0Var.f202792h)) && oy0.f.a(this.f202793i, d0Var.f202793i) && oy0.f.a(Boolean.valueOf(this.f202794m), Boolean.valueOf(d0Var.f202794m)) && oy0.f.a(this.f202795n, d0Var.f202795n) && oy0.f.a(this.f202796o, d0Var.f202796o) && oy0.f.a(this.f202797p, d0Var.f202797p) && oy0.f.a(this.f202798q, d0Var.f202798q) && oy0.f.a(this.f202799r, d0Var.f202799r) && oy0.f.a(this.f202800s, d0Var.f202800s) && oy0.f.a(Integer.valueOf(this.f202801t), Integer.valueOf(d0Var.f202801t)) && oy0.f.a(this.f202802u, d0Var.f202802u) && oy0.f.a(this.f202803v, d0Var.f202803v) && oy0.f.a(this.f202804w, d0Var.f202804w) && oy0.f.a(this.f202805x, d0Var.f202805x);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202803v;
        LinkedList linkedList2 = this.f202802u;
        LinkedList linkedList3 = this.f202800s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202788d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f202789e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.a(3, this.f202790f);
            String str3 = this.f202791g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.a(5, this.f202792h);
            String str4 = this.f202793i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.a(7, this.f202794m);
            String str5 = this.f202795n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f202796o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f202797p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f202798q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f202799r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            aVar.g(13, 2, linkedList3);
            aVar.e(14, this.f202801t);
            aVar.g(15, 1, linkedList2);
            aVar.g(16, 1, linkedList);
            p pVar = this.f202804w;
            if (pVar != null) {
                aVar.e(17, pVar.f202905d);
            }
            m mVar = this.f202805x;
            if (mVar != null) {
                aVar.e(18, mVar.f202882d);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f202788d;
            int iJ = str10 != null ? gl5.a.j(1, str10) + 0 : 0;
            String str11 = this.f202789e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            int iA = iJ + gl5.a.a(3, this.f202790f);
            String str12 = this.f202791g;
            if (str12 != null) {
                iA += gl5.a.j(4, str12);
            }
            int iA2 = iA + gl5.a.a(5, this.f202792h);
            String str13 = this.f202793i;
            if (str13 != null) {
                iA2 += gl5.a.j(6, str13);
            }
            int iA3 = iA2 + gl5.a.a(7, this.f202794m);
            String str14 = this.f202795n;
            if (str14 != null) {
                iA3 += gl5.a.j(8, str14);
            }
            String str15 = this.f202796o;
            if (str15 != null) {
                iA3 += gl5.a.j(9, str15);
            }
            String str16 = this.f202797p;
            if (str16 != null) {
                iA3 += gl5.a.j(10, str16);
            }
            String str17 = this.f202798q;
            if (str17 != null) {
                iA3 += gl5.a.j(11, str17);
            }
            String str18 = this.f202799r;
            if (str18 != null) {
                iA3 += gl5.a.j(12, str18);
            }
            int iG = iA3 + gl5.a.g(13, 2, linkedList3) + gl5.a.e(14, this.f202801t) + gl5.a.g(15, 1, linkedList2) + gl5.a.g(16, 1, linkedList);
            p pVar2 = this.f202804w;
            if (pVar2 != null) {
                iG += gl5.a.e(17, pVar2.f202905d);
            }
            m mVar2 = this.f202805x;
            return mVar2 != null ? iG + gl5.a.e(18, mVar2.f202882d) : iG;
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        p pVar3 = null;
        m mVar3 = null;
        switch (iIntValue) {
            case 1:
                this.f202788d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f202789e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f202790f = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f202791g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f202792h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f202793i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f202794m = aVar3.c(iIntValue);
                return 0;
            case 8:
                this.f202795n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f202796o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f202797p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f202798q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f202799r = aVar3.k(iIntValue);
                return 0;
            case 13:
                linkedList3.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 14:
                this.f202801t = aVar3.g(iIntValue);
                return 0;
            case 15:
                linkedList2.add(aVar3.k(iIntValue));
                return 0;
            case 16:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 17:
                int iG2 = aVar3.g(iIntValue);
                if (iG2 == -1) {
                    pVar3 = p.Unknown;
                } else if (iG2 == 1) {
                    pVar3 = p.Android_Native;
                } else if (iG2 == 2) {
                    pVar3 = p.Android_CrossPlatform;
                } else if (iG2 == 3) {
                    pVar3 = p.Ohos_CrossPlatform;
                } else if (iG2 == 4) {
                    pVar3 = p.iOS_Native;
                } else if (iG2 == 5) {
                    pVar3 = p.iOS_CrossPlatform;
                }
                this.f202804w = pVar3;
                return 0;
            case 18:
                int iG3 = aVar3.g(iIntValue);
                if (iG3 == 1) {
                    mVar3 = m.SCAN_VIDEO;
                } else if (iG3 == 2) {
                    mVar3 = m.SCAN_FILE;
                }
                this.f202805x = mVar3;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (d0) super.parseFrom(bArr);
    }
}
