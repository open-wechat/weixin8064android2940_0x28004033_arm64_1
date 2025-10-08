package gf5;

import android.util.ArrayMap;

/* loaded from: classes2.dex */
public class wv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f245923d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245924e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f245925f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f245926g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayMap f245927h = new ArrayMap();

    static {
        new wv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wv parseFrom(byte[] bArr) {
        return (wv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wv)) {
            return false;
        }
        wv wvVar = (wv) fVar;
        return oy0.f.a(Boolean.valueOf(this.f245923d), Boolean.valueOf(wvVar.f245923d)) && oy0.f.a(Boolean.valueOf(this.f245924e), Boolean.valueOf(wvVar.f245924e)) && oy0.f.a(Boolean.valueOf(this.f245925f), Boolean.valueOf(wvVar.f245925f)) && oy0.f.a(Boolean.valueOf(this.f245926g), Boolean.valueOf(wvVar.f245926g));
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f245927h.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(1)) {
                aVar.a(1, this.f245923d);
            }
            if (hasFieldNumber(2)) {
                aVar.a(2, this.f245924e);
            }
            if (hasFieldNumber(3)) {
                aVar.a(3, this.f245925f);
            }
            if (hasFieldNumber(101)) {
                aVar.a(101, this.f245926g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = hasFieldNumber(1) ? 0 + gl5.a.a(1, this.f245923d) : 0;
            if (hasFieldNumber(2)) {
                iA += gl5.a.a(2, this.f245924e);
            }
            if (hasFieldNumber(3)) {
                iA += gl5.a.a(3, this.f245925f);
            }
            return hasFieldNumber(101) ? iA + gl5.a.a(101, this.f245926g) : iA;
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
        ArrayMap arrayMap = this.f245927h;
        if (iIntValue == 1) {
            this.f245923d = aVar3.c(iIntValue);
            arrayMap.put(1, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 2) {
            this.f245924e = aVar3.c(iIntValue);
            arrayMap.put(2, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 3) {
            this.f245925f = aVar3.c(iIntValue);
            arrayMap.put(3, Boolean.TRUE);
            return 0;
        }
        if (iIntValue != 101) {
            return -1;
        }
        this.f245926g = aVar3.c(iIntValue);
        arrayMap.put(101, Boolean.TRUE);
        return 0;
    }
}
