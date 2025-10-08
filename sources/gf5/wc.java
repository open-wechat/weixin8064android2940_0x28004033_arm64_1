package gf5;

/* loaded from: classes2.dex */
public class wc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245798d;

    /* renamed from: e, reason: collision with root package name */
    public String f245799e;

    /* renamed from: f, reason: collision with root package name */
    public float f245800f;

    /* renamed from: g, reason: collision with root package name */
    public float f245801g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245802h = new boolean[5];

    static {
        new wc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wc parseFrom(byte[] bArr) {
        return (wc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wc)) {
            return false;
        }
        wc wcVar = (wc) fVar;
        return oy0.f.a(this.f245798d, wcVar.f245798d) && oy0.f.a(this.f245799e, wcVar.f245799e) && oy0.f.a(Float.valueOf(this.f245800f), Float.valueOf(wcVar.f245800f)) && oy0.f.a(Float.valueOf(this.f245801g), Float.valueOf(wcVar.f245801g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iD = 0;
        boolean[] zArr = this.f245802h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245798d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245799e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.d(3, this.f245800f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f245801g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f245798d;
            if (str3 != null && zArr[1]) {
                iD = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f245799e;
            if (str4 != null && zArr[2]) {
                iD += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f245800f);
            }
            return zArr[4] ? iD + gl5.a.d(4, this.f245801g) : iD;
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
            this.f245798d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245799e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245800f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f245801g = aVar3.f(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
