package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h f386645d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386646e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f386647f;

    /* renamed from: g, reason: collision with root package name */
    public String f386648g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) fVar;
        return oy0.f.a(this.f386645d, o0Var.f386645d) && oy0.f.a(this.f386646e, o0Var.f386646e) && oy0.f.a(this.f386647f, o0Var.f386647f) && oy0.f.a(this.f386648g, o0Var.f386648g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386646e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h hVar = this.f386645d;
            if (hVar != null) {
                aVar.i(1, hVar.computeSize());
                this.f386645d.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            String str = this.f386647f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f386648g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            h hVar2 = this.f386645d;
            int i17 = (hVar2 != null ? 0 + gl5.a.i(1, hVar2.computeSize()) : 0) + gl5.a.g(2, 1, linkedList);
            String str3 = this.f386647f;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f386648g;
            return str4 != null ? i17 + gl5.a.j(4, str4) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        o0 o0Var = (o0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                o0Var.f386646e.add(aVar3.k(iIntValue));
                return 0;
            }
            if (iIntValue == 3) {
                o0Var.f386647f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            o0Var.f386648g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i18);
            h hVar3 = new h();
            if (bArr2 != null && bArr2.length > 0) {
                hVar3.parseFrom(bArr2);
            }
            o0Var.f386645d = hVar3;
        }
        return 0;
    }
}
