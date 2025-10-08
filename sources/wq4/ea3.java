package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ea3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398066d;

    /* renamed from: e, reason: collision with root package name */
    public int f398067e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f398068f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f398069g;

    static {
        new ea3();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ea3)) {
            return false;
        }
        ea3 ea3Var = (ea3) fVar;
        return oy0.f.a(this.BaseRequest, ea3Var.BaseRequest) && oy0.f.a(this.f398066d, ea3Var.f398066d) && oy0.f.a(Integer.valueOf(this.f398067e), Integer.valueOf(ea3Var.f398067e)) && oy0.f.a(this.f398068f, ea3Var.f398068f) && oy0.f.a(Integer.valueOf(this.f398069g), Integer.valueOf(ea3Var.f398069g));
    }

    @Override // wq4.df5, wq4.lo3
    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ea3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398068f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f398066d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f398067e);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f398069g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f398066d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f398067e) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f398069g);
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
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                this.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            this.f398066d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f398067e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            this.f398069g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            hn4 hn4Var = new hn4();
            if (bArr2 != null && bArr2.length > 0) {
                hn4Var.parseFrom(bArr2);
            }
            linkedList.add(hn4Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ea3) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }
}
