package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class q4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243568d;

    /* renamed from: e, reason: collision with root package name */
    public String f243569e;

    /* renamed from: f, reason: collision with root package name */
    public int f243570f;

    /* renamed from: g, reason: collision with root package name */
    public jv f243571g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243572h = new boolean[5];

    static {
        new q4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q4 parseFrom(byte[] bArr) {
        return (q4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) fVar;
        return oy0.f.a(Long.valueOf(this.f243568d), Long.valueOf(q4Var.f243568d)) && oy0.f.a(this.f243569e, q4Var.f243569e) && oy0.f.a(Integer.valueOf(this.f243570f), Integer.valueOf(q4Var.f243570f)) && oy0.f.a(this.f243571g, q4Var.f243571g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243572h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243568d);
            }
            String str = this.f243569e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243570f);
            }
            jv jvVar = this.f243571g;
            if (jvVar != null && zArr[4]) {
                aVar.i(4, jvVar.computeSize());
                this.f243571g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243568d) : 0;
            String str2 = this.f243569e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f243570f);
            }
            jv jvVar2 = this.f243571g;
            return (jvVar2 == null || !zArr[4]) ? iH : iH + gl5.a.i(4, jvVar2.computeSize());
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
            this.f243568d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243569e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243570f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jv jvVar3 = new jv();
            if (bArr != null && bArr.length > 0) {
                jvVar3.parseFrom(bArr);
            }
            this.f243571g = jvVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
