package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v1 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final v1 f203581g = new v1();

    /* renamed from: d, reason: collision with root package name */
    public w1 f203582d = w1.f203600m;

    /* renamed from: e, reason: collision with root package name */
    public int f203583e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f203584f = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v1 parseFrom(byte[] bArr) {
        return (v1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) fVar;
        return oy0.f.a(this.f203582d, v1Var.f203582d) && oy0.f.a(Integer.valueOf(this.f203583e), Integer.valueOf(v1Var.f203583e)) && oy0.f.a(this.f203584f, v1Var.f203584f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            w1 w1Var = this.f203582d;
            if (w1Var != null) {
                aVar.i(1, w1Var.computeSize());
                this.f203582d.writeFields(aVar);
            }
            aVar.e(2, this.f203583e);
            String str = this.f203584f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            w1 w1Var2 = this.f203582d;
            int i17 = (w1Var2 != null ? 0 + gl5.a.i(1, w1Var2.computeSize()) : 0) + gl5.a.e(2, this.f203583e);
            String str2 = this.f203584f;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f203583e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f203584f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            w1 w1Var3 = new w1();
            if (bArr != null && bArr.length > 0) {
                w1Var3.parseFrom(bArr);
            }
            this.f203582d = w1Var3;
        }
        return 0;
    }
}
