package wq4;

/* loaded from: classes4.dex */
public class oh5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f406577d;

    /* renamed from: e */
    public boolean f406578e;

    public oh5 b(byte[] bArr) {
        hl5.a aVar = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
        for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
            if (!populateBuilderWithField(aVar, this, nextFieldNumber)) {
                aVar.b();
            }
        }
        return this;
    }

    public oh5 c(String str) {
        this.f406577d = str;
        this.f406578e = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oh5)) {
            return false;
        }
        oh5 oh5Var = (oh5) fVar;
        String str = this.f406577d;
        if (str == null && oh5Var.f406577d == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(oh5Var.f406577d);
    }

    @Override // com.tencent.mm.protobuf.f
    public int computeSize() {
        return (this.f406578e ? gl5.a.j(1, this.f406577d) + 0 : 0) + 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public /* bridge */ /* synthetic */ com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        b(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean populateBuilderWithField(hl5.a aVar, com.tencent.mm.protobuf.f fVar, int i16) {
        oh5 oh5Var = (oh5) fVar;
        if (i16 != 1) {
            return false;
        }
        oh5Var.c(aVar.k(i16));
        return true;
    }

    @Override // com.tencent.mm.protobuf.f
    public byte[] toByteArray() {
        return super.toByteArray();
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        return this.f406577d;
    }

    public String toString() {
        return this.f406577d;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f validate() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public void writeFields(ll5.a aVar) {
        if (this.f406578e) {
            aVar.j(1, this.f406577d);
        }
    }
}
