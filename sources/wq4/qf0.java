package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408232d;

    /* renamed from: f, reason: collision with root package name */
    public int f408234f;

    /* renamed from: h, reason: collision with root package name */
    public int f408236h;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f408233e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f408235g = new LinkedList();

    static {
        new qf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qf0 parseFrom(byte[] bArr) {
        return (qf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qf0)) {
            return false;
        }
        qf0 qf0Var = (qf0) fVar;
        return oy0.f.a(this.f408232d, qf0Var.f408232d) && oy0.f.a(this.f408233e, qf0Var.f408233e) && oy0.f.a(Integer.valueOf(this.f408234f), Integer.valueOf(qf0Var.f408234f)) && oy0.f.a(this.f408235g, qf0Var.f408235g) && oy0.f.a(Integer.valueOf(this.f408236h), Integer.valueOf(qf0Var.f408236h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408235g;
        LinkedList linkedList2 = this.f408233e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408232d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList2);
            aVar.e(3, this.f408234f);
            aVar.g(4, 1, linkedList);
            aVar.e(5, this.f408236h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f408232d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 1, linkedList2) + gl5.a.e(3, this.f408234f) + gl5.a.g(4, 1, linkedList) + gl5.a.e(5, this.f408236h);
        }
        if (i16 == 2) {
            linkedList2.clear();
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
            this.f408232d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            linkedList2.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            this.f408234f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            linkedList.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f408236h = aVar3.g(iIntValue);
        return 0;
    }
}
