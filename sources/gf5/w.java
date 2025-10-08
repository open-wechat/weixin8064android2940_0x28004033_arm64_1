package gf5;

/* loaded from: classes8.dex */
public enum w implements com.tencent.mm.protobuf.h {
    NOTIFY_MIG_TO_PC(0),
    NOTIFY_MIG_TO_MOBILE(1),
    NOTIFY_MIG_CLOSE(2),
    NOTIFY_MIG_PAUSE(3),
    NOTIFY_SINGLE_EXPORT_TO_PC(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f245655d;

    w(int i16) {
        this.f245655d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f245655d;
    }
}
