package de4;

/* loaded from: classes9.dex */
public enum b implements com.tencent.mm.protobuf.h {
    /* JADX INFO: Fake field, exist only in values array */
    CONF_NOTIFY_FROM_UNKNOWN(0),
    CONF_NOTIFY_FROM_DATA_NOTIFY(1),
    CONF_NOTIFY_FROM_NEW_SYNC(2),
    /* JADX INFO: Fake field, exist only in values array */
    CONF_NOTIFY_FROM_PUSHKIT(3),
    CONF_NOTIFY_FROM_BYPASS(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f210625d;

    b(int i16) {
        this.f210625d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210625d;
    }
}
