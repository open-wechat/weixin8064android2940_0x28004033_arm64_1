package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class y85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414993d;

    /* renamed from: e, reason: collision with root package name */
    public int f414994e;

    /* renamed from: f, reason: collision with root package name */
    public int f414995f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f414996g;

    /* renamed from: h, reason: collision with root package name */
    public int f414997h;

    /* renamed from: i, reason: collision with root package name */
    public fr4 f414998i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y85)) {
            return false;
        }
        y85 y85Var = (y85) fVar;
        return oy0.f.a(Integer.valueOf(this.f414993d), Integer.valueOf(y85Var.f414993d)) && oy0.f.a(Integer.valueOf(this.f414994e), Integer.valueOf(y85Var.f414994e)) && oy0.f.a(Integer.valueOf(this.f414995f), Integer.valueOf(y85Var.f414995f)) && oy0.f.a(Boolean.valueOf(this.f414996g), Boolean.valueOf(y85Var.f414996g)) && oy0.f.a(Integer.valueOf(this.f414997h), Integer.valueOf(y85Var.f414997h)) && oy0.f.a(this.f414998i, y85Var.f414998i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414993d);
            aVar.e(2, this.f414994e);
            aVar.e(3, this.f414995f);
            aVar.a(4, this.f414996g);
            aVar.e(5, this.f414997h);
            fr4 fr4Var = this.f414998i;
            if (fr4Var != null) {
                aVar.i(6, fr4Var.computeSize());
                this.f414998i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414993d) + 0 + gl5.a.e(2, this.f414994e) + gl5.a.e(3, this.f414995f) + gl5.a.a(4, this.f414996g) + gl5.a.e(5, this.f414997h);
            fr4 fr4Var2 = this.f414998i;
            return fr4Var2 != null ? iE + gl5.a.i(6, fr4Var2.computeSize()) : iE;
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
        y85 y85Var = (y85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y85Var.f414993d = aVar3.g(iIntValue);
                return 0;
            case 2:
                y85Var.f414994e = aVar3.g(iIntValue);
                return 0;
            case 3:
                y85Var.f414995f = aVar3.g(iIntValue);
                return 0;
            case 4:
                y85Var.f414996g = aVar3.c(iIntValue);
                return 0;
            case 5:
                y85Var.f414997h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fr4 fr4Var3 = new fr4();
                    if (bArr != null && bArr.length > 0) {
                        fr4Var3.parseFrom(bArr);
                    }
                    y85Var.f414998i = fr4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
