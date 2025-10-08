package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class wq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public jq f245872d;

    /* renamed from: e, reason: collision with root package name */
    public vq f245873e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f245874f = new boolean[3];

    static {
        new wq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wq parseFrom(byte[] bArr) {
        return (wq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wq)) {
            return false;
        }
        wq wqVar = (wq) fVar;
        return oy0.f.a(this.f245872d, wqVar.f245872d) && oy0.f.a(this.f245873e, wqVar.f245873e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245874f;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jq jqVar = this.f245872d;
            if (jqVar != null && zArr[1]) {
                aVar.e(1, jqVar.f241403d);
            }
            vq vqVar = this.f245873e;
            if (vqVar != null && zArr[2]) {
                aVar.i(2, vqVar.computeSize());
                this.f245873e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jq jqVar2 = this.f245872d;
            if (jqVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, jqVar2.f241403d);
            }
            vq vqVar2 = this.f245873e;
            return (vqVar2 == null || !zArr[2]) ? iE : iE + gl5.a.i(2, vqVar2.computeSize());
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
            int iG = aVar3.g(iIntValue);
            this.f245872d = iG != 0 ? iG != 1 ? iG != 2 ? null : jq.FinderTabTipsDSLRenderReddotPendantStaticIcon_Hollow : jq.FinderTabTipsDSLRenderReddotPendantStaticIcon_Solid : jq.FinderTabTipsDSLRenderReddotPendantStaticIcon_Unknown;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            vq vqVar3 = new vq();
            if (bArr != null && bArr.length > 0) {
                vqVar3.parseFrom(bArr);
            }
            this.f245873e = vqVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
