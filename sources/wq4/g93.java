package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g93 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399729d;

    /* renamed from: e, reason: collision with root package name */
    public int f399730e;

    /* renamed from: f, reason: collision with root package name */
    public double f399731f;

    /* renamed from: g, reason: collision with root package name */
    public double f399732g;

    /* renamed from: h, reason: collision with root package name */
    public int f399733h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g93)) {
            return false;
        }
        g93 g93Var = (g93) fVar;
        return oy0.f.a(this.BaseRequest, g93Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f399729d), Integer.valueOf(g93Var.f399729d)) && oy0.f.a(Integer.valueOf(this.f399730e), Integer.valueOf(g93Var.f399730e)) && oy0.f.a(Double.valueOf(this.f399731f), Double.valueOf(g93Var.f399731f)) && oy0.f.a(Double.valueOf(this.f399732g), Double.valueOf(g93Var.f399732g)) && oy0.f.a(Integer.valueOf(this.f399733h), Integer.valueOf(g93Var.f399733h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f399729d);
            aVar.e(3, this.f399730e);
            aVar.c(4, this.f399731f);
            aVar.c(5, this.f399732g);
            aVar.e(6, this.f399733h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399729d) + gl5.a.e(3, this.f399730e) + gl5.a.c(4, this.f399731f) + gl5.a.c(5, this.f399732g) + gl5.a.e(6, this.f399733h);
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
        g93 g93Var = (g93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    g93Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                g93Var.f399729d = aVar3.g(iIntValue);
                return 0;
            case 3:
                g93Var.f399730e = aVar3.g(iIntValue);
                return 0;
            case 4:
                g93Var.f399731f = aVar3.e(iIntValue);
                return 0;
            case 5:
                g93Var.f399732g = aVar3.e(iIntValue);
                return 0;
            case 6:
                g93Var.f399733h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
