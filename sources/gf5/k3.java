package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class k3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241510d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f241511e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f241512f = new boolean[3];

    static {
        new k3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k3 parseFrom(byte[] bArr) {
        return (k3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k3)) {
            return false;
        }
        k3 k3Var = (k3) fVar;
        return oy0.f.a(this.f241510d, k3Var.f241510d) && oy0.f.a(this.f241511e, k3Var.f241511e);
    }

    public String getIp() {
        return this.f241512f[1] ? this.f241510d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241512f;
        LinkedList linkedList = this.f241511e;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241510d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241510d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            return iJ + gl5.a.g(2, 2, linkedList);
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
            this.f241510d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
        zArr[2] = true;
        return 0;
    }
}
