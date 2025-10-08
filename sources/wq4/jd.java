package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class jd extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final jd f402282m = new jd();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402283d;

    /* renamed from: e, reason: collision with root package name */
    public int f402284e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402285f;

    /* renamed from: g, reason: collision with root package name */
    public int f402286g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402287h;

    /* renamed from: i, reason: collision with root package name */
    public int f402288i;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jd parseFrom(byte[] bArr) {
        return (jd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jd)) {
            return false;
        }
        jd jdVar = (jd) fVar;
        return oy0.f.a(this.f402283d, jdVar.f402283d) && oy0.f.a(Integer.valueOf(this.f402284e), Integer.valueOf(jdVar.f402284e)) && oy0.f.a(this.f402285f, jdVar.f402285f) && oy0.f.a(Integer.valueOf(this.f402286g), Integer.valueOf(jdVar.f402286g)) && oy0.f.a(this.f402287h, jdVar.f402287h) && oy0.f.a(Integer.valueOf(this.f402288i), Integer.valueOf(jdVar.f402288i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f402283d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.e(2, this.f402284e);
            com.tencent.mm.protobuf.g gVar2 = this.f402285f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            aVar.e(4, this.f402286g);
            com.tencent.mm.protobuf.g gVar3 = this.f402287h;
            if (gVar3 != null) {
                aVar.b(5, gVar3);
            }
            aVar.e(6, this.f402288i);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar4 = this.f402283d;
            int iB = (gVar4 != null ? 0 + gl5.a.b(1, gVar4) : 0) + gl5.a.e(2, this.f402284e);
            com.tencent.mm.protobuf.g gVar5 = this.f402285f;
            if (gVar5 != null) {
                iB += gl5.a.b(3, gVar5);
            }
            int iE = iB + gl5.a.e(4, this.f402286g);
            com.tencent.mm.protobuf.g gVar6 = this.f402287h;
            if (gVar6 != null) {
                iE += gl5.a.b(5, gVar6);
            }
            return iE + gl5.a.e(6, this.f402288i);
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
        switch (iIntValue) {
            case 1:
                this.f402283d = aVar3.d(iIntValue);
                return 0;
            case 2:
                this.f402284e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f402285f = aVar3.d(iIntValue);
                return 0;
            case 4:
                this.f402286g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f402287h = aVar3.d(iIntValue);
                return 0;
            case 6:
                this.f402288i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.tencent.mm.protobuf.g gVar = this.f402283d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "SessionKey", gVar, false);
            eVar.d(jSONObject, "Uin", Integer.valueOf(this.f402284e), false);
            eVar.d(jSONObject, "DeviceID", this.f402285f, false);
            eVar.d(jSONObject, "ClientVersion", Integer.valueOf(this.f402286g), false);
            eVar.d(jSONObject, "DeviceType", this.f402287h, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f402288i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
