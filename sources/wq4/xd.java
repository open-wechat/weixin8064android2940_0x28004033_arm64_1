package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class xd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414212d;

    /* renamed from: e, reason: collision with root package name */
    public int f414213e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f414214f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f414215g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414216h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414217i;

    static {
        new xd();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xd)) {
            return false;
        }
        xd xdVar = (xd) fVar;
        return oy0.f.a(Integer.valueOf(this.f414212d), Integer.valueOf(xdVar.f414212d)) && oy0.f.a(Integer.valueOf(this.f414213e), Integer.valueOf(xdVar.f414213e)) && oy0.f.a(this.f414214f, xdVar.f414214f) && oy0.f.a(Integer.valueOf(this.f414215g), Integer.valueOf(xdVar.f414215g)) && oy0.f.a(this.f414216h, xdVar.f414216h) && oy0.f.a(this.f414217i, xdVar.f414217i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414212d);
            aVar.e(2, this.f414213e);
            aVar.g(3, 1, this.f414214f);
            aVar.e(4, this.f414215g);
            com.tencent.mm.protobuf.g gVar = this.f414216h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f414217i;
            if (gVar2 != null) {
                aVar.b(6, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414212d) + 0 + gl5.a.e(2, this.f414213e) + gl5.a.g(3, 1, this.f414214f) + gl5.a.e(4, this.f414215g);
            com.tencent.mm.protobuf.g gVar3 = this.f414216h;
            if (gVar3 != null) {
                iE += gl5.a.b(5, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f414217i;
            return gVar4 != null ? iE + gl5.a.b(6, gVar4) : iE;
        }
        if (i16 == 2) {
            this.f414214f.clear();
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
        switch (iIntValue) {
            case 1:
                this.f414212d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f414213e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f414214f.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                this.f414215g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f414216h = aVar3.d(iIntValue);
                return 0;
            case 6:
                this.f414217i = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (xd) super.parseFrom(bArr);
    }
}
