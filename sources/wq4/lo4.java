package wq4;

/* loaded from: classes.dex */
public enum lo4 implements com.tencent.mm.protobuf.h {
    OPENIM_ENTERPRISE_AUTHORIZATION_STATUS_UNKNOWN(0),
    /* JADX INFO: Fake field, exist only in values array */
    OPENIM_ENTERPRISE_AUTHORIZATION_STATUS_UNAUTHORIZED(1),
    /* JADX INFO: Fake field, exist only in values array */
    OPENIM_ENTERPRISE_AUTHORIZATION_STATUS_AUTHORIZED(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f404286d;

    lo4(int i16) {
        this.f404286d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f404286d;
    }
}
