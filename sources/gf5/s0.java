package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class s0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244121d;

    /* renamed from: e, reason: collision with root package name */
    public String f244122e;

    /* renamed from: g, reason: collision with root package name */
    public xd f244124g;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f244123f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244125h = new boolean[5];

    static {
        new s0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s0 parseFrom(byte[] bArr) {
        return (s0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) fVar;
        return oy0.f.a(Integer.valueOf(this.f244121d), Integer.valueOf(s0Var.f244121d)) && oy0.f.a(this.f244122e, s0Var.f244122e) && oy0.f.a(this.f244123f, s0Var.f244123f) && oy0.f.a(this.f244124g, s0Var.f244124g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244123f;
        boolean[] zArr = this.f244125h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244121d);
            }
            String str = this.f244122e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            xd xdVar = this.f244124g;
            if (xdVar != null && zArr[4]) {
                aVar.i(4, xdVar.computeSize());
                this.f244124g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244121d) : 0;
            String str2 = this.f244122e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            int iG = iE + gl5.a.g(3, 8, linkedList);
            xd xdVar2 = this.f244124g;
            return (xdVar2 == null || !zArr[4]) ? iG : iG + gl5.a.i(4, xdVar2.computeSize());
        }
        if (i16 == 2) {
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
        if (iIntValue == 1) {
            this.f244121d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244122e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                r0 r0Var = new r0();
                if (bArr != null && bArr.length > 0) {
                    r0Var.parseFrom(bArr);
                }
                linkedList.add(r0Var);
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
            xd xdVar3 = new xd();
            if (bArr2 != null && bArr2.length > 0) {
                xdVar3.parseFrom(bArr2);
            }
            this.f244124g = xdVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
