package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242843d;

    /* renamed from: e, reason: collision with root package name */
    public int f242844e;

    /* renamed from: f, reason: collision with root package name */
    public ww f242845f;

    /* renamed from: g, reason: collision with root package name */
    public my f242846g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f242847h = new boolean[5];

    static {
        new nw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nw parseFrom(byte[] bArr) {
        return (nw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nw)) {
            return false;
        }
        nw nwVar = (nw) fVar;
        return oy0.f.a(Integer.valueOf(this.f242843d), Integer.valueOf(nwVar.f242843d)) && oy0.f.a(Integer.valueOf(this.f242844e), Integer.valueOf(nwVar.f242844e)) && oy0.f.a(this.f242845f, nwVar.f242845f) && oy0.f.a(this.f242846g, nwVar.f242846g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242847h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242843d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242844e);
            }
            ww wwVar = this.f242845f;
            if (wwVar != null && zArr[3]) {
                aVar.i(3, wwVar.computeSize());
                this.f242845f.writeFields(aVar);
            }
            my myVar = this.f242846g;
            if (myVar != null && zArr[4]) {
                aVar.i(4, myVar.computeSize());
                this.f242846g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242843d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242844e);
            }
            ww wwVar2 = this.f242845f;
            if (wwVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, wwVar2.computeSize());
            }
            my myVar2 = this.f242846g;
            return (myVar2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, myVar2.computeSize());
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
            this.f242843d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242844e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ww wwVar3 = new ww();
                if (bArr != null && bArr.length > 0) {
                    wwVar3.parseFrom(bArr);
                }
                this.f242845f = wwVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            my myVar3 = new my();
            if (bArr2 != null && bArr2.length > 0) {
                myVar3.parseFrom(bArr2);
            }
            this.f242846g = myVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
