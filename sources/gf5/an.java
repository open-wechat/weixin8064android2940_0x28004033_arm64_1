package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class an extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238355d;

    /* renamed from: e, reason: collision with root package name */
    public jn f238356e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f238357f = new boolean[51];

    static {
        new an();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public an parseFrom(byte[] bArr) {
        return (an) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof an)) {
            return false;
        }
        an anVar = (an) fVar;
        return oy0.f.a(Integer.valueOf(this.f238355d), Integer.valueOf(anVar.f238355d)) && oy0.f.a(this.f238356e, anVar.f238356e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new an();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238357f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238355d);
            }
            jn jnVar = this.f238356e;
            if (jnVar != null && zArr[50]) {
                aVar.i(50, jnVar.computeSize());
                this.f238356e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238355d) : 0;
            jn jnVar2 = this.f238356e;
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
            this.f238355d = aVar3.g(iIntValue);
            zArr[1] = true;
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
            this.f238356e = jnVar3;
        }
        zArr[50] = true;
        return 0;
    }
}
