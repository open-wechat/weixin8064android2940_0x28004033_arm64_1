package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class cf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public rf0 f396354d;

    /* renamed from: e, reason: collision with root package name */
    public int f396355e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f396356f = new LinkedList();

    static {
        new cf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cf0 parseFrom(byte[] bArr) {
        return (cf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cf0)) {
            return false;
        }
        cf0 cf0Var = (cf0) fVar;
        return oy0.f.a(this.f396354d, cf0Var.f396354d) && oy0.f.a(Integer.valueOf(this.f396355e), Integer.valueOf(cf0Var.f396355e)) && oy0.f.a(this.f396356f, cf0Var.f396356f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396356f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            rf0 rf0Var = this.f396354d;
            if (rf0Var != null) {
                aVar.i(1, rf0Var.computeSize());
                this.f396354d.writeFields(aVar);
            }
            aVar.e(2, this.f396355e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            rf0 rf0Var2 = this.f396354d;
            return (rf0Var2 != null ? 0 + gl5.a.i(1, rf0Var2.computeSize()) : 0) + gl5.a.e(2, this.f396355e) + gl5.a.g(3, 8, linkedList);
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
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                rf0 rf0Var3 = new rf0();
                if (bArr != null && bArr.length > 0) {
                    rf0Var3.parseFrom(bArr);
                }
                this.f396354d = rf0Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            this.f396355e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            af0 af0Var = new af0();
            if (bArr2 != null && bArr2.length > 0) {
                af0Var.parseFrom(bArr2);
            }
            linkedList.add(af0Var);
        }
        return 0;
    }
}
