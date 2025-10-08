package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j0 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final j0 f203251g = new j0();

    /* renamed from: d, reason: collision with root package name */
    public f0 f203252d = f0.f203146m;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f203253e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f203254f = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j0 parseFrom(byte[] bArr) {
        return (j0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) fVar;
        return oy0.f.a(this.f203252d, j0Var.f203252d) && oy0.f.a(this.f203253e, j0Var.f203253e) && oy0.f.a(this.f203254f, j0Var.f203254f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203253e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f0 f0Var = this.f203252d;
            if (f0Var != null) {
                aVar.i(1, f0Var.computeSize());
                this.f203252d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f203254f;
            if (str != null) {
                aVar.j(6, str);
            }
            return 0;
        }
        if (i16 == 1) {
            f0 f0Var2 = this.f203252d;
            int i17 = (f0Var2 != null ? 0 + gl5.a.i(1, f0Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f203254f;
            return str2 != null ? i17 + gl5.a.j(6, str2) : i17;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                f0 f0Var3 = new f0();
                if (bArr != null && bArr.length > 0) {
                    f0Var3.parseFrom(bArr);
                }
                this.f203252d = f0Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 6) {
                return -1;
            }
            this.f203254f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            i0 i0Var = new i0();
            if (bArr2 != null && bArr2.length > 0) {
                i0Var.parseFrom(bArr2);
            }
            linkedList.add(i0Var);
        }
        return 0;
    }
}
