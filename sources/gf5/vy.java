package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245633d;

    /* renamed from: f, reason: collision with root package name */
    public String f245635f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f245634e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f245636g = new boolean[4];

    static {
        new vy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vy parseFrom(byte[] bArr) {
        return (vy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vy)) {
            return false;
        }
        vy vyVar = (vy) fVar;
        return oy0.f.a(this.f245633d, vyVar.f245633d) && oy0.f.a(this.f245634e, vyVar.f245634e) && oy0.f.a(this.f245635f, vyVar.f245635f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245634e;
        boolean[] zArr = this.f245636g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245633d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f245635f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f245633d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            String str4 = this.f245635f;
            return (str4 == null || !zArr[3]) ? iG : iG + gl5.a.j(3, str4);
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
            this.f245633d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f245635f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jx jxVar = new jx();
            if (bArr != null && bArr.length > 0) {
                jxVar.parseFrom(bArr);
            }
            linkedList.add(jxVar);
        }
        zArr[2] = true;
        return 0;
    }
}
