package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class rl4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409156d;

    /* renamed from: e, reason: collision with root package name */
    public int f409157e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f409158f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f409159g;

    /* renamed from: h, reason: collision with root package name */
    public String f409160h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rl4)) {
            return false;
        }
        rl4 rl4Var = (rl4) fVar;
        return oy0.f.a(this.BaseRequest, rl4Var.BaseRequest) && oy0.f.a(this.f409156d, rl4Var.f409156d) && oy0.f.a(Integer.valueOf(this.f409157e), Integer.valueOf(rl4Var.f409157e)) && oy0.f.a(this.f409158f, rl4Var.f409158f) && oy0.f.a(Integer.valueOf(this.f409159g), Integer.valueOf(rl4Var.f409159g)) && oy0.f.a(this.f409160h, rl4Var.f409160h);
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
            String str = this.f409156d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f409157e);
            aVar.g(4, 1, this.f409158f);
            aVar.e(5, this.f409159g);
            String str2 = this.f409160h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f409156d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f409157e) + gl5.a.g(4, 1, this.f409158f) + gl5.a.e(5, this.f409159g);
            String str4 = this.f409160h;
            return str4 != null ? iE + gl5.a.j(6, str4) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409158f.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        rl4 rl4Var = (rl4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    rl4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                rl4Var.f409156d = aVar3.k(iIntValue);
                return 0;
            case 3:
                rl4Var.f409157e = aVar3.g(iIntValue);
                return 0;
            case 4:
                rl4Var.f409158f.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                rl4Var.f409159g = aVar3.g(iIntValue);
                return 0;
            case 6:
                rl4Var.f409160h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
