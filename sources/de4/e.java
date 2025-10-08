package de4;

/* loaded from: classes13.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: i */
    public static final e f210660i = new e();

    /* renamed from: d */
    public f f210661d;

    /* renamed from: e */
    public String f210662e;

    /* renamed from: f */
    public boolean f210663f;

    /* renamed from: g */
    public String f210664g;

    /* renamed from: h */
    public final boolean[] f210665h = new boolean[5];

    public f b() {
        return this.f210665h[1] ? this.f210661d : f.SPEAKER;
    }

    public e c(String str) {
        this.f210664g = str;
        this.f210665h[4] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f210661d, eVar.f210661d) && oy0.f.a(this.f210662e, eVar.f210662e) && oy0.f.a(Boolean.valueOf(this.f210663f), Boolean.valueOf(eVar.f210663f)) && oy0.f.a(this.f210664g, eVar.f210664g);
    }

    public e d(boolean z16) {
        this.f210663f = z16;
        this.f210665h[3] = true;
        return this;
    }

    public e e(String str) {
        this.f210662e = str;
        this.f210665h[2] = true;
        return this;
    }

    public e f(f fVar) {
        this.f210661d = fVar;
        this.f210665h[1] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f210665h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f fVar = this.f210661d;
            if (fVar != null && zArr[1]) {
                aVar.e(1, fVar.f210671d);
            }
            String str = this.f210662e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f210663f);
            }
            String str2 = this.f210664g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            f fVar2 = this.f210661d;
            if (fVar2 != null && zArr[1]) {
                iA = 0 + gl5.a.e(1, fVar2.f210671d);
            }
            String str3 = this.f210662e;
            if (str3 != null && zArr[2]) {
                iA += gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f210663f);
            }
            String str4 = this.f210664g;
            return (str4 == null || !zArr[4]) ? iA : iA + gl5.a.j(4, str4);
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
        if (iIntValue == 1) {
            this.f210661d = f.a(aVar3.g(iIntValue));
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f210662e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f210663f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f210664g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (e) super.parseFrom(bArr);
    }
}
