package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ac extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394613d;

    /* renamed from: e, reason: collision with root package name */
    public int f394614e;

    /* renamed from: f, reason: collision with root package name */
    public ez4 f394615f;

    /* renamed from: g, reason: collision with root package name */
    public String f394616g;

    /* renamed from: h, reason: collision with root package name */
    public String f394617h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ac)) {
            return false;
        }
        ac acVar = (ac) fVar;
        return oy0.f.a(this.f394613d, acVar.f394613d) && oy0.f.a(Integer.valueOf(this.f394614e), Integer.valueOf(acVar.f394614e)) && oy0.f.a(this.f394615f, acVar.f394615f) && oy0.f.a(this.f394616g, acVar.f394616g) && oy0.f.a(this.f394617h, acVar.f394617h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394613d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f394614e);
            ez4 ez4Var = this.f394615f;
            if (ez4Var != null) {
                aVar.i(3, ez4Var.computeSize());
                this.f394615f.writeFields(aVar);
            }
            String str2 = this.f394616g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f394617h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f394613d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f394614e);
            ez4 ez4Var2 = this.f394615f;
            if (ez4Var2 != null) {
                iJ += gl5.a.i(3, ez4Var2.computeSize());
            }
            String str5 = this.f394616g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f394617h;
            return str6 != null ? iJ + gl5.a.j(5, str6) : iJ;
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
        ac acVar = (ac) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            acVar.f394613d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            acVar.f394614e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                acVar.f394616g = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            acVar.f394617h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ez4 ez4Var3 = new ez4();
            if (bArr != null && bArr.length > 0) {
                ez4Var3.parseFrom(bArr);
            }
            acVar.f394615f = ez4Var3;
        }
        return 0;
    }
}
