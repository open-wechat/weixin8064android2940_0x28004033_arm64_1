package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243724d;

    /* renamed from: e, reason: collision with root package name */
    public al f243725e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f243726f = new boolean[3];

    static {
        new qk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qk parseFrom(byte[] bArr) {
        return (qk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qk)) {
            return false;
        }
        qk qkVar = (qk) fVar;
        return oy0.f.a(this.f243724d, qkVar.f243724d) && oy0.f.a(this.f243725e, qkVar.f243725e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243726f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243724d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            al alVar = this.f243725e;
            if (alVar != null && zArr[2]) {
                aVar.i(2, alVar.computeSize());
                this.f243725e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243724d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            al alVar2 = this.f243725e;
            return (alVar2 == null || !zArr[2]) ? iJ : iJ + gl5.a.i(2, alVar2.computeSize());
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
            this.f243724d = aVar3.k(iIntValue);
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
            al alVar3 = new al();
            if (bArr != null && bArr.length > 0) {
                alVar3.parseFrom(bArr);
            }
            this.f243725e = alVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
