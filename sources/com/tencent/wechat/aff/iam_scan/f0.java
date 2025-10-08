package com.tencent.wechat.aff.iam_scan;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class f0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f202820d = 0;

    /* renamed from: e */
    public String f202821e = "";

    /* renamed from: f */
    public String f202822f = "";

    /* renamed from: g */
    public long f202823g = 0;

    /* renamed from: h */
    public a0 f202824h = new a0();

    /* renamed from: i */
    public e0 f202825i = e0.UNKNOWN;

    /* renamed from: m */
    public h f202826m = h.NONE;

    /* renamed from: n */
    public boolean f202827n = false;

    /* renamed from: o */
    public h0 f202828o = h0.DEFAULT;

    static {
        new f0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) fVar;
        return oy0.f.a(Long.valueOf(this.f202820d), Long.valueOf(f0Var.f202820d)) && oy0.f.a(this.f202821e, f0Var.f202821e) && oy0.f.a(this.f202822f, f0Var.f202822f) && oy0.f.a(Long.valueOf(this.f202823g), Long.valueOf(f0Var.f202823g)) && oy0.f.a(this.f202824h, f0Var.f202824h) && oy0.f.a(this.f202825i, f0Var.f202825i) && oy0.f.a(this.f202826m, f0Var.f202826m) && oy0.f.a(Boolean.valueOf(this.f202827n), Boolean.valueOf(f0Var.f202827n)) && oy0.f.a(this.f202828o, f0Var.f202828o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202820d);
            String str = this.f202821e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f202822f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f202823g);
            a0 a0Var = this.f202824h;
            if (a0Var != null) {
                aVar.i(5, a0Var.computeSize());
                this.f202824h.writeFields(aVar);
            }
            e0 e0Var = this.f202825i;
            if (e0Var != null) {
                aVar.e(6, e0Var.f202818d);
            }
            h hVar = this.f202826m;
            if (hVar != null) {
                aVar.e(7, hVar.f202840d);
            }
            aVar.a(8, this.f202827n);
            h0 h0Var = this.f202828o;
            if (h0Var != null) {
                aVar.e(9, h0Var.f202846d);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f202820d) + 0;
            String str3 = this.f202821e;
            if (str3 != null) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f202822f;
            if (str4 != null) {
                iH += gl5.a.j(3, str4);
            }
            int iH2 = iH + gl5.a.h(4, this.f202823g);
            a0 a0Var2 = this.f202824h;
            if (a0Var2 != null) {
                iH2 += gl5.a.i(5, a0Var2.computeSize());
            }
            e0 e0Var2 = this.f202825i;
            if (e0Var2 != null) {
                iH2 += gl5.a.e(6, e0Var2.f202818d);
            }
            h hVar2 = this.f202826m;
            if (hVar2 != null) {
                iH2 += gl5.a.e(7, hVar2.f202840d);
            }
            int iA = iH2 + gl5.a.a(8, this.f202827n);
            h0 h0Var2 = this.f202828o;
            return h0Var2 != null ? iA + gl5.a.e(9, h0Var2.f202846d) : iA;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        e0 e0Var3 = null;
        h0 h0Var3 = null;
        h hVar3 = null;
        switch (iIntValue) {
            case 1:
                this.f202820d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f202821e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f202822f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f202823g = aVar3.i(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    a0 a0Var3 = new a0();
                    if (bArr != null && bArr.length > 0) {
                        a0Var3.parseFrom(bArr);
                    }
                    this.f202824h = a0Var3;
                }
                return 0;
            case 6:
                int iG = aVar3.g(iIntValue);
                if (iG == 0) {
                    e0Var3 = e0.UNKNOWN;
                } else if (iG == 1) {
                    e0Var3 = e0.SCAN;
                } else if (iG == 2) {
                    e0Var3 = e0.SCAN_MERGE;
                } else if (iG == 3) {
                    e0Var3 = e0.SCAN_GALLERY;
                } else if (iG == 4) {
                    e0Var3 = e0.LONG_PRESS_IMAGE;
                }
                this.f202825i = e0Var3;
                return 0;
            case 7:
                int iG2 = aVar3.g(iIntValue);
                if (iG2 == -1) {
                    hVar3 = h.NONE;
                } else if (iG2 == 1) {
                    hVar3 = h.SUCCESS;
                } else if (iG2 == 2) {
                    hVar3 = h.NOT_SUPPORT;
                }
                this.f202826m = hVar3;
                return 0;
            case 8:
                this.f202827n = aVar3.c(iIntValue);
                return 0;
            case 9:
                int iG3 = aVar3.g(iIntValue);
                if (iG3 == 1) {
                    h0Var3 = h0.DEFAULT;
                } else if (iG3 == 2) {
                    h0Var3 = h0.DECODE_SUCCESS;
                } else if (iG3 == 3) {
                    h0Var3 = h0.SWITCH_TRANSLATE_TAB;
                } else if (iG3 == 4) {
                    h0Var3 = h0.SWITCH_GOODS_TAB;
                }
                this.f202828o = h0Var3;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (f0) super.parseFrom(bArr);
    }
}
