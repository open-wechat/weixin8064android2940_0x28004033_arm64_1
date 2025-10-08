package de4;

/* loaded from: classes13.dex */
public enum t implements com.tencent.mm.protobuf.h {
    MP_ROOM_TYPE_UNKNOWN(0),
    MP_ROOM_TYPE_VOICE(1),
    MP_ROOM_TYPE_VIDEO(2),
    MP_ROOM_TYPE_MULTI_TALK(3),
    MP_ROOM_TYPE_TRANS_MUTLTI(4),
    MP_ROOM_TYPE_OPENVOICE(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f210766d;

    t(int i16) {
        this.f210766d = i16;
    }

    public static t a(int i16) {
        if (i16 == 0) {
            return MP_ROOM_TYPE_UNKNOWN;
        }
        if (i16 == 1) {
            return MP_ROOM_TYPE_VOICE;
        }
        if (i16 == 2) {
            return MP_ROOM_TYPE_VIDEO;
        }
        if (i16 == 3) {
            return MP_ROOM_TYPE_MULTI_TALK;
        }
        if (i16 == 4) {
            return MP_ROOM_TYPE_TRANS_MUTLTI;
        }
        if (i16 != 5) {
            return null;
        }
        return MP_ROOM_TYPE_OPENVOICE;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210766d;
    }
}
