package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class um extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245088d;

    /* renamed from: e, reason: collision with root package name */
    public int f245089e;

    /* renamed from: f, reason: collision with root package name */
    public jn f245090f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f245091g = new boolean[51];

    static {
        new um();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public um parseFrom(byte[] bArr) {
        return (um) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof um)) {
            return false;
        }
        um umVar = (um) fVar;
        return oy0.f.a(Integer.valueOf(this.f245088d), Integer.valueOf(umVar.f245088d)) && oy0.f.a(Integer.valueOf(this.f245089e), Integer.valueOf(umVar.f245089e)) && oy0.f.a(this.f245090f, umVar.f245090f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new um();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245091g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245088d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245089e);
            }
            jn jnVar = this.f245090f;
            if (jnVar != null && zArr[50]) {
                aVar.i(50, jnVar.computeSize());
                this.f245090f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245088d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f245089e);
            }
            jn jnVar2 = this.f245090f;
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
            this.f245088d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245089e = aVar3.g(iIntValue);
            zArr[2] = true;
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
            this.f245090f = jnVar3;
        }
        zArr[50] = true;
        return 0;
    }
}
