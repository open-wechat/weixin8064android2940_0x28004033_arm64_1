package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fu6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399407d;

    /* renamed from: e, reason: collision with root package name */
    public String f399408e;

    /* renamed from: f, reason: collision with root package name */
    public eu6 f399409f;

    /* renamed from: g, reason: collision with root package name */
    public String f399410g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fu6)) {
            return false;
        }
        fu6 fu6Var = (fu6) fVar;
        return oy0.f.a(Integer.valueOf(this.f399407d), Integer.valueOf(fu6Var.f399407d)) && oy0.f.a(this.f399408e, fu6Var.f399408e) && oy0.f.a(this.f399409f, fu6Var.f399409f) && oy0.f.a(this.f399410g, fu6Var.f399410g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399407d);
            String str = this.f399408e;
            if (str != null) {
                aVar.j(2, str);
            }
            eu6 eu6Var = this.f399409f;
            if (eu6Var != null) {
                aVar.i(3, eu6Var.computeSize());
                this.f399409f.writeFields(aVar);
            }
            String str2 = this.f399410g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399407d) + 0;
            String str3 = this.f399408e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            eu6 eu6Var2 = this.f399409f;
            if (eu6Var2 != null) {
                iE += gl5.a.i(3, eu6Var2.computeSize());
            }
            String str4 = this.f399410g;
            return str4 != null ? iE + gl5.a.j(4, str4) : iE;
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
        fu6 fu6Var = (fu6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fu6Var.f399407d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fu6Var.f399408e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            fu6Var.f399410g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            eu6 eu6Var3 = new eu6();
            if (bArr != null && bArr.length > 0) {
                eu6Var3.parseFrom(bArr);
            }
            fu6Var.f399409f = eu6Var3;
        }
        return 0;
    }
}
