package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class er extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public hq f239709d;

    /* renamed from: e */
    public dr f239710e;

    /* renamed from: f */
    public br f239711f;

    /* renamed from: g */
    public final boolean[] f239712g = new boolean[4];

    static {
        new er();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public er parseFrom(byte[] bArr) {
        return (er) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof er)) {
            return false;
        }
        er erVar = (er) fVar;
        return oy0.f.a(this.f239709d, erVar.f239709d) && oy0.f.a(this.f239710e, erVar.f239710e) && oy0.f.a(this.f239711f, erVar.f239711f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new er();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239712g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            hq hqVar = this.f239709d;
            if (hqVar != null && zArr[1]) {
                aVar.e(1, hqVar.f240779d);
            }
            dr drVar = this.f239710e;
            if (drVar != null && zArr[2]) {
                aVar.i(2, drVar.computeSize());
                this.f239710e.writeFields(aVar);
            }
            br brVar = this.f239711f;
            if (brVar != null && zArr[3]) {
                aVar.i(3, brVar.computeSize());
                this.f239711f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            hq hqVar2 = this.f239709d;
            if (hqVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.e(1, hqVar2.f240779d);
            }
            dr drVar2 = this.f239710e;
            if (drVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, drVar2.computeSize());
            }
            br brVar2 = this.f239711f;
            return (brVar2 == null || !zArr[3]) ? i17 : i17 + gl5.a.i(3, brVar2.computeSize());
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
            this.f239709d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? null : hq.FinderTabTipsDSLRenderNodeStyle_Avatar : hq.FinderTabTipsDSLRenderNodeStyle_Icon : hq.FinderTabTipsDSLRenderNodeStyle_Text : hq.FinderTabTipsDSLRenderNodeStyle_Unknown;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                dr drVar3 = new dr();
                if (bArr != null && bArr.length > 0) {
                    drVar3.parseFrom(bArr);
                }
                this.f239710e = drVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            br brVar3 = new br();
            if (bArr2 != null && bArr2.length > 0) {
                brVar3.parseFrom(bArr2);
            }
            this.f239711f = brVar3;
        }
        zArr[3] = true;
        return 0;
    }
}
