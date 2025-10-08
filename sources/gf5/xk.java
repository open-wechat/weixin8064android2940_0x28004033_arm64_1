package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246156d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f246157e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f246158f = new boolean[3];

    static {
        new xk();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xk)) {
            return false;
        }
        xk xkVar = (xk) fVar;
        return oy0.f.a(Integer.valueOf(this.f246156d), Integer.valueOf(xkVar.f246156d)) && oy0.f.a(this.f246157e, xkVar.f246157e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246158f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246156d);
            }
            aVar.g(2, 3, this.f246157e);
            return 0;
        }
        if (i16 == 1) {
            return (zArr[1] ? 0 + gl5.a.e(1, this.f246156d) : 0) + gl5.a.g(2, 3, this.f246157e);
        }
        if (i16 == 2) {
            this.f246157e.clear();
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
            this.f246156d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f246157e.add(Long.valueOf(aVar3.i(iIntValue)));
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (xk) super.parseFrom(bArr);
    }
}
