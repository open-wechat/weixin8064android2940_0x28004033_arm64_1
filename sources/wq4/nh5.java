package wq4;

/* loaded from: classes4.dex */
public class nh5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f405658d;

    /* renamed from: e */
    public boolean f405659e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f405660f;

    /* renamed from: g */
    public boolean f405661g;

    public nh5 b(byte[] bArr) {
        hl5.a aVar = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
        for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
            if (!populateBuilderWithField(aVar, this, nextFieldNumber)) {
                aVar.b();
            }
        }
        e();
        return this;
    }

    public nh5 c(com.tencent.mm.protobuf.g gVar) {
        if (gVar == null) {
            d(null);
        }
        this.f405660f = gVar;
        this.f405661g = true;
        this.f405658d = gVar.f181696a.length;
        this.f405659e = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof nh5) && this.f405658d == ((nh5) fVar).f405658d;
    }

    @Override // com.tencent.mm.protobuf.f
    public int computeSize() {
        int iE = gl5.a.e(1, this.f405658d) + 0;
        if (this.f405661g) {
            iE += gl5.a.b(2, this.f405660f);
        }
        return iE + 0;
    }

    public nh5 d(byte[] bArr) {
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(bArr);
        c(gVarB);
        this.f405658d = gVarB.f181696a.length;
        this.f405659e = true;
        return this;
    }

    public nh5 e() {
        if (this.f405659e) {
            return this;
        }
        throw new gl5.b("Not all required fields were included (false = not included in message),  iLen:" + this.f405659e);
    }

    @Override // com.tencent.mm.protobuf.f
    public /* bridge */ /* synthetic */ com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        b(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public final boolean populateBuilderWithField(hl5.a aVar, com.tencent.mm.protobuf.f fVar, int i16) {
        nh5 nh5Var = (nh5) fVar;
        if (i16 == 1) {
            nh5Var.f405658d = aVar.g(i16);
            nh5Var.f405659e = true;
            return true;
        }
        if (i16 != 2) {
            return false;
        }
        nh5Var.c(aVar.d(i16));
        return true;
    }

    @Override // com.tencent.mm.protobuf.f
    public byte[] toByteArray() {
        e();
        return super.toByteArray();
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        return "";
    }

    public String toString() {
        String str = nh5.class.getName().concat("(") + "iLen = " + this.f405658d + "   ";
        if (this.f405661g) {
            str = str + "Buffer = " + this.f405660f + "   ";
        }
        return str + ")";
    }

    @Override // com.tencent.mm.protobuf.f
    public /* bridge */ /* synthetic */ com.tencent.mm.protobuf.f validate() {
        e();
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public void writeFields(ll5.a aVar) {
        aVar.e(1, this.f405658d);
        if (this.f405661g) {
            aVar.b(2, this.f405660f);
        }
    }
}
