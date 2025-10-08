package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class si extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244286d;

    /* renamed from: e, reason: collision with root package name */
    public String f244287e;

    /* renamed from: f, reason: collision with root package name */
    public cd f244288f;

    /* renamed from: g, reason: collision with root package name */
    public String f244289g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244290h = new boolean[5];

    static {
        new si();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public si parseFrom(byte[] bArr) {
        return (si) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof si)) {
            return false;
        }
        si siVar = (si) fVar;
        return oy0.f.a(Integer.valueOf(this.f244286d), Integer.valueOf(siVar.f244286d)) && oy0.f.a(this.f244287e, siVar.f244287e) && oy0.f.a(this.f244288f, siVar.f244288f) && oy0.f.a(this.f244289g, siVar.f244289g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new si();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244290h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244286d);
            }
            String str = this.f244287e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            cd cdVar = this.f244288f;
            if (cdVar != null && zArr[3]) {
                aVar.i(3, cdVar.computeSize());
                this.f244288f.writeFields(aVar);
            }
            String str2 = this.f244289g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244286d) : 0;
            String str3 = this.f244287e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            cd cdVar2 = this.f244288f;
            if (cdVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, cdVar2.computeSize());
            }
            String str4 = this.f244289g;
            return (str4 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str4);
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
            this.f244286d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244287e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.f244289g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            cd cdVar3 = new cd();
            if (bArr != null && bArr.length > 0) {
                cdVar3.parseFrom(bArr);
            }
            this.f244288f = cdVar3;
        }
        zArr[3] = true;
        return 0;
    }
}
