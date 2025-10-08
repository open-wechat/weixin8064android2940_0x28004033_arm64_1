package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239043d;

    /* renamed from: e, reason: collision with root package name */
    public tq f239044e;

    /* renamed from: f, reason: collision with root package name */
    public wq f239045f;

    /* renamed from: g, reason: collision with root package name */
    public sq f239046g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239047h = new boolean[5];

    static {
        new cr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cr parseFrom(byte[] bArr) {
        return (cr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cr)) {
            return false;
        }
        cr crVar = (cr) fVar;
        return oy0.f.a(this.f239043d, crVar.f239043d) && oy0.f.a(this.f239044e, crVar.f239044e) && oy0.f.a(this.f239045f, crVar.f239045f) && oy0.f.a(this.f239046g, crVar.f239046g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239047h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239043d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            tq tqVar = this.f239044e;
            if (tqVar != null && zArr[2]) {
                aVar.i(2, tqVar.computeSize());
                this.f239044e.writeFields(aVar);
            }
            wq wqVar = this.f239045f;
            if (wqVar != null && zArr[3]) {
                aVar.i(3, wqVar.computeSize());
                this.f239045f.writeFields(aVar);
            }
            sq sqVar = this.f239046g;
            if (sqVar != null && zArr[4]) {
                aVar.i(4, sqVar.computeSize());
                this.f239046g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f239043d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            tq tqVar2 = this.f239044e;
            if (tqVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, tqVar2.computeSize());
            }
            wq wqVar2 = this.f239045f;
            if (wqVar2 != null && zArr[3]) {
                i17 += gl5.a.i(3, wqVar2.computeSize());
            }
            sq sqVar2 = this.f239046g;
            return (sqVar2 == null || !zArr[4]) ? i17 : i17 + gl5.a.i(4, sqVar2.computeSize());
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
            this.f239043d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                tq tqVar3 = new tq();
                if (bArr != null && bArr.length > 0) {
                    tqVar3.parseFrom(bArr);
                }
                this.f239044e = tqVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                wq wqVar3 = new wq();
                if (bArr2 != null && bArr2.length > 0) {
                    wqVar3.parseFrom(bArr2);
                }
                this.f239045f = wqVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            sq sqVar3 = new sq();
            if (bArr3 != null && bArr3.length > 0) {
                sqVar3.parseFrom(bArr3);
            }
            this.f239046g = sqVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
