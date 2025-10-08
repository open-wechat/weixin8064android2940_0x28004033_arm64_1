package gf5;

/* loaded from: classes8.dex */
public enum h70 implements com.tencent.mm.protobuf.h {
    NOTIFY_CODE_NONE(0),
    NOTIFY_CODE_PREPARE_DONE(1),
    NOTIFY_CODE_START(2),
    NOTIFY_CODE_PAUSE(3),
    NOTIFY_CODE_FINISH(4),
    NOTIFY_CODE_CANCEL(5),
    NOTIFY_CODE_ERROR(6),
    NOTIFY_CODE_UI_PREPARING(7),
    NOTIFY_CODE_CONV_DONE(8),
    NOTIFY_CODE_IMPORTING(9),
    NOTIFY_CODE_CHOOSE_IS_QUICK(10),
    NOTIFY_CODE_WAIT_CHOOSE_SESSION(11),
    NOTIFY_CODE_CHOOSE_SESSION(12),
    NOTIFY_CODE_UI_SHOW_QRCODE(13),
    NOTIFY_CODE_UI_IMMIGRATION_GUIDE(14),
    NOTIFY_CODE_UI_WAIT_PC_RESP(15),
    NOTIFY_CODE_UI_READY(16);


    /* renamed from: d, reason: collision with root package name */
    public final int f240600d;

    h70(int i16) {
        this.f240600d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f240600d;
    }
}
