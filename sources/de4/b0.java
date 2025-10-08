package de4;

/* loaded from: classes13.dex */
public enum b0 implements com.tencent.mm.protobuf.h {
    NET_TYPE_NULL(0),
    NET_TYPE_2G(1),
    NET_TYPE_3G(3),
    NET_TYPE_WIFI(4),
    NET_TYPE_4G(5),
    NET_TYPE_5G(6),
    NET_TYPE_WIRED(7);


    /* renamed from: d, reason: collision with root package name */
    public final int f210634d;

    b0(int i16) {
        this.f210634d = i16;
    }

    public static b0 a(int i16) {
        if (i16 == 0) {
            return NET_TYPE_NULL;
        }
        if (i16 == 1) {
            return NET_TYPE_2G;
        }
        if (i16 == 3) {
            return NET_TYPE_3G;
        }
        if (i16 == 4) {
            return NET_TYPE_WIFI;
        }
        if (i16 == 5) {
            return NET_TYPE_4G;
        }
        if (i16 == 6) {
            return NET_TYPE_5G;
        }
        if (i16 != 7) {
            return null;
        }
        return NET_TYPE_WIRED;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210634d;
    }
}
