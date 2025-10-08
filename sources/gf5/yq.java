package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class yq extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public gq f246439d;

    /* renamed from: e */
    public rq f246440e;

    /* renamed from: f */
    public float f246441f;

    /* renamed from: g */
    public xq f246442g;

    /* renamed from: h */
    public ar f246443h;

    /* renamed from: i */
    public kq f246444i;

    /* renamed from: m */
    public uq f246445m;

    /* renamed from: n */
    public boolean f246446n;

    /* renamed from: o */
    public final boolean[] f246447o = new boolean[9];

    static {
        new yq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public yq parseFrom(byte[] bArr) {
        return (yq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yq)) {
            return false;
        }
        yq yqVar = (yq) fVar;
        return oy0.f.a(this.f246439d, yqVar.f246439d) && oy0.f.a(this.f246440e, yqVar.f246440e) && oy0.f.a(Float.valueOf(this.f246441f), Float.valueOf(yqVar.f246441f)) && oy0.f.a(this.f246442g, yqVar.f246442g) && oy0.f.a(this.f246443h, yqVar.f246443h) && oy0.f.a(this.f246444i, yqVar.f246444i) && oy0.f.a(this.f246445m, yqVar.f246445m) && oy0.f.a(Boolean.valueOf(this.f246446n), Boolean.valueOf(yqVar.f246446n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f246447o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            gq gqVar = this.f246439d;
            if (gqVar != null && zArr[1]) {
                aVar.e(1, gqVar.f240427d);
            }
            rq rqVar = this.f246440e;
            if (rqVar != null && zArr[2]) {
                aVar.i(2, rqVar.computeSize());
                this.f246440e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.d(3, this.f246441f);
            }
            xq xqVar = this.f246442g;
            if (xqVar != null && zArr[4]) {
                aVar.i(4, xqVar.computeSize());
                this.f246442g.writeFields(aVar);
            }
            ar arVar = this.f246443h;
            if (arVar != null && zArr[5]) {
                aVar.i(5, arVar.computeSize());
                this.f246443h.writeFields(aVar);
            }
            kq kqVar = this.f246444i;
            if (kqVar != null && zArr[6]) {
                aVar.e(6, kqVar.f241730d);
            }
            uq uqVar = this.f246445m;
            if (uqVar != null && zArr[7]) {
                aVar.i(7, uqVar.computeSize());
                this.f246445m.writeFields(aVar);
            }
            if (zArr[8]) {
                aVar.a(8, this.f246446n);
            }
            return 0;
        }
        if (i16 == 1) {
            gq gqVar2 = this.f246439d;
            if (gqVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.e(1, gqVar2.f240427d);
            }
            rq rqVar2 = this.f246440e;
            if (rqVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, rqVar2.computeSize());
            }
            if (zArr[3]) {
                i17 += gl5.a.d(3, this.f246441f);
            }
            xq xqVar2 = this.f246442g;
            if (xqVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, xqVar2.computeSize());
            }
            ar arVar2 = this.f246443h;
            if (arVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, arVar2.computeSize());
            }
            kq kqVar2 = this.f246444i;
            if (kqVar2 != null && zArr[6]) {
                i17 += gl5.a.e(6, kqVar2.f241730d);
            }
            uq uqVar2 = this.f246445m;
            if (uqVar2 != null && zArr[7]) {
                i17 += gl5.a.i(7, uqVar2.computeSize());
            }
            return zArr[8] ? i17 + gl5.a.a(8, this.f246446n) : i17;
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
        gq gqVar3 = null;
        kq kqVar3 = null;
        switch (iIntValue) {
            case 1:
                int iG = aVar3.g(iIntValue);
                if (iG == 0) {
                    gqVar3 = gq.FinderTabTipsDSLRenderFontWeight_Default;
                } else if (iG == 1) {
                    gqVar3 = gq.FinderTabTipsDSLRenderFontWeight_Bold;
                } else if (iG == 2) {
                    gqVar3 = gq.FinderTabTipsDSLRenderFontWeight_Medium;
                }
                this.f246439d = gqVar3;
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    rq rqVar3 = new rq();
                    if (bArr != null && bArr.length > 0) {
                        rqVar3.parseFrom(bArr);
                    }
                    this.f246440e = rqVar3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f246441f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    xq xqVar3 = new xq();
                    if (bArr2 != null && bArr2.length > 0) {
                        xqVar3.parseFrom(bArr2);
                    }
                    this.f246442g = xqVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ar arVar3 = new ar();
                    if (bArr3 != null && bArr3.length > 0) {
                        arVar3.parseFrom(bArr3);
                    }
                    this.f246443h = arVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                int iG2 = aVar3.g(iIntValue);
                if (iG2 == 0) {
                    kqVar3 = kq.FinderTabTipsDSLRenderTextAlign_Default;
                } else if (iG2 == 1) {
                    kqVar3 = kq.FinderTabTipsDSLRenderTextAlign_Left;
                } else if (iG2 == 2) {
                    kqVar3 = kq.FinderTabTipsDSLRenderTextAlign_Center;
                } else if (iG2 == 3) {
                    kqVar3 = kq.FinderTabTipsDSLRenderTextAlign_Right;
                }
                this.f246444i = kqVar3;
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    uq uqVar3 = new uq();
                    if (bArr4 != null && bArr4.length > 0) {
                        uqVar3.parseFrom(bArr4);
                    }
                    this.f246445m = uqVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f246446n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
