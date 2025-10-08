package wq4;

/* loaded from: classes3.dex */
public enum my3 implements com.tencent.mm.protobuf.h {
    /* JADX INFO: Fake field, exist only in values array */
    LIVE_KTV_SING_STATE_UNSING(0),
    /* JADX INFO: Fake field, exist only in values array */
    LIVE_KTV_SING_STATE_BEGIN(1),
    LIVE_KTV_SING_STATE_SINGING(2),
    LIVE_KTV_SING_STATE_END(3),
    LIVE_KTV_SING_STATE_ADVANCE(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f405255d;

    my3(int i16) {
        this.f405255d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f405255d;
    }
}
