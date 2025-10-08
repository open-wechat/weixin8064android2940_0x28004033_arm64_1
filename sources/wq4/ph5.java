package wq4;

/* loaded from: classes7.dex */
public class ph5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f407379d;

    /* renamed from: e */
    public boolean f407380e;

    public ph5 b(byte[] bArr) {
        hl5.a aVar = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
        for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
            if (!populateBuilderWithField(aVar, this, nextFieldNumber)) {
                aVar.b();
            }
        }
        c();
        return this;
    }

    public ph5 c() {
        if (this.f407380e) {
            return this;
        }
        throw new gl5.b("Not all required fields were included (false = not included in message),  uiVal:" + this.f407380e);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof ph5) && this.f407379d == ((ph5) fVar).f407379d;
    }

    @Override // com.tencent.mm.protobuf.f
    public int computeSize() {
        return gl5.a.e(1, this.f407379d) + 0 + 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public /* bridge */ /* synthetic */ com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        b(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean populateBuilderWithField(hl5.a aVar, com.tencent.mm.protobuf.f fVar, int i16) {
        ph5 ph5Var = (ph5) fVar;
        if (i16 != 1) {
            return false;
        }
        ph5Var.f407379d = aVar.g(i16);
        ph5Var.f407380e = true;
        return true;
    }

    @Override // com.tencent.mm.protobuf.f
    public byte[] toByteArray() {
        c();
        return super.toByteArray();
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        return Integer.valueOf(this.f407379d);
    }

    public String toString() {
        return (ph5.class.getName().concat("(") + "uiVal = " + this.f407379d + "   ") + ")";
    }

    @Override // com.tencent.mm.protobuf.f
    public /* bridge */ /* synthetic */ com.tencent.mm.protobuf.f validate() {
        c();
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public void writeFields(ll5.a aVar) {
        aVar.e(1, this.f407379d);
    }
}
