package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes9.dex */
public class SyncLocation extends f {
    private static final SyncLocation DEFAULT_INSTANCE = new SyncLocation();
    public float longitude = 0.0f;
    public float latitude = 0.0f;
    public int lbs_cache_time = 0;

    public static SyncLocation create() {
        return new SyncLocation();
    }

    public static SyncLocation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SyncLocation newBuilder() {
        return new SyncLocation();
    }

    public SyncLocation build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof SyncLocation)) {
            return false;
        }
        SyncLocation syncLocation = (SyncLocation) fVar;
        return oy0.f.a(Float.valueOf(this.longitude), Float.valueOf(syncLocation.longitude)) && oy0.f.a(Float.valueOf(this.latitude), Float.valueOf(syncLocation.latitude)) && oy0.f.a(Integer.valueOf(this.lbs_cache_time), Integer.valueOf(syncLocation.lbs_cache_time));
    }

    public float getLatitude() {
        return this.latitude;
    }

    public int getLbsCacheTime() {
        return this.lbs_cache_time;
    }

    public int getLbs_cache_time() {
        return this.lbs_cache_time;
    }

    public float getLongitude() {
        return this.longitude;
    }

    public SyncLocation mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SyncLocation();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.d(1, this.longitude);
            aVar.d(2, this.latitude);
            aVar.e(3, this.lbs_cache_time);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.longitude) + 0 + gl5.a.d(2, this.latitude) + gl5.a.e(3, this.lbs_cache_time);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
            this.longitude = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.latitude = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.lbs_cache_time = aVar3.g(iIntValue);
        return 0;
    }

    public SyncLocation setLatitude(float f16) {
        this.latitude = f16;
        return this;
    }

    public SyncLocation setLbsCacheTime(int i16) {
        this.lbs_cache_time = i16;
        return this;
    }

    public SyncLocation setLbs_cache_time(int i16) {
        this.lbs_cache_time = i16;
        return this;
    }

    public SyncLocation setLongitude(float f16) {
        this.longitude = f16;
        return this;
    }

    public SyncLocation mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SyncLocation parseFrom(byte[] bArr) {
        return (SyncLocation) super.parseFrom(bArr);
    }
}
