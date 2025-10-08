package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239019d;

    /* renamed from: e, reason: collision with root package name */
    public int f239020e;

    /* renamed from: f, reason: collision with root package name */
    public int f239021f;

    /* renamed from: g, reason: collision with root package name */
    public int f239022g;

    /* renamed from: h, reason: collision with root package name */
    public int f239023h;

    /* renamed from: i, reason: collision with root package name */
    public jn f239024i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f239025m = new boolean[51];

    static {
        new cm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cm parseFrom(byte[] bArr) {
        return (cm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cm)) {
            return false;
        }
        cm cmVar = (cm) fVar;
        return oy0.f.a(Integer.valueOf(this.f239019d), Integer.valueOf(cmVar.f239019d)) && oy0.f.a(Integer.valueOf(this.f239020e), Integer.valueOf(cmVar.f239020e)) && oy0.f.a(Integer.valueOf(this.f239021f), Integer.valueOf(cmVar.f239021f)) && oy0.f.a(Integer.valueOf(this.f239022g), Integer.valueOf(cmVar.f239022g)) && oy0.f.a(Integer.valueOf(this.f239023h), Integer.valueOf(cmVar.f239023h)) && oy0.f.a(this.f239024i, cmVar.f239024i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239025m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239019d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239020e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239021f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239022g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239023h);
            }
            jn jnVar = this.f239024i;
            if (jnVar != null && zArr[50]) {
                aVar.i(50, jnVar.computeSize());
                this.f239024i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239019d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239020e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239021f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239022g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f239023h);
            }
            jn jnVar2 = this.f239024i;
            return (jnVar2 == null || !zArr[50]) ? iE : iE + gl5.a.i(50, jnVar2.computeSize());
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
            this.f239019d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239020e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239021f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239022g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue == 5) {
            this.f239023h = aVar3.g(iIntValue);
            zArr[5] = true;
            return 0;
        }
        if (iIntValue != 50) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jn jnVar3 = new jn();
            if (bArr != null && bArr.length > 0) {
                jnVar3.parseFrom(bArr);
            }
            this.f239024i = jnVar3;
        }
        zArr[50] = true;
        return 0;
    }
}
