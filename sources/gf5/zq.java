package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class zq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246732d;

    /* renamed from: e, reason: collision with root package name */
    public rq f246733e;

    /* renamed from: f, reason: collision with root package name */
    public int f246734f;

    /* renamed from: g, reason: collision with root package name */
    public gr f246735g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246736h = new boolean[5];

    static {
        new zq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zq parseFrom(byte[] bArr) {
        return (zq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zq)) {
            return false;
        }
        zq zqVar = (zq) fVar;
        return oy0.f.a(Integer.valueOf(this.f246732d), Integer.valueOf(zqVar.f246732d)) && oy0.f.a(this.f246733e, zqVar.f246733e) && oy0.f.a(Integer.valueOf(this.f246734f), Integer.valueOf(zqVar.f246734f)) && oy0.f.a(this.f246735g, zqVar.f246735g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246736h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246732d);
            }
            rq rqVar = this.f246733e;
            if (rqVar != null && zArr[2]) {
                aVar.i(2, rqVar.computeSize());
                this.f246733e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246734f);
            }
            gr grVar = this.f246735g;
            if (grVar != null && zArr[4]) {
                aVar.e(4, grVar.f240433d);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246732d) : 0;
            rq rqVar2 = this.f246733e;
            if (rqVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, rqVar2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246734f);
            }
            gr grVar2 = this.f246735g;
            return (grVar2 == null || !zArr[4]) ? iE : iE + gl5.a.e(4, grVar2.f240433d);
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
        if (iIntValue == 1) {
            this.f246732d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f246734f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            int iG = aVar3.g(iIntValue);
            this.f246735g = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? null : gr.FinderTabTipsDSLRenderVerticalAlign_AbsoluteCenter : gr.FinderTabTipsDSLRenderVerticalAlign_Bottom : gr.FinderTabTipsDSLRenderVerticalAlign_Center : gr.FinderTabTipsDSLRenderVerticalAlign_Defaut;
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            rq rqVar3 = new rq();
            if (bArr != null && bArr.length > 0) {
                rqVar3.parseFrom(bArr);
            }
            this.f246733e = rqVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
