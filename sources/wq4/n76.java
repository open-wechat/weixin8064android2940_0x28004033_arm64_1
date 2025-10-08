package wq4;

/* loaded from: classes12.dex */
public enum n76 implements com.tencent.mm.protobuf.h {
    SUCCESS(1),
    RUNNING(0),
    ERROR(3),
    NEED_PASSWORD(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f405469d;

    n76(int i16) {
        this.f405469d = i16;
    }

    public static n76 a(int i16) {
        if (i16 == 0) {
            return RUNNING;
        }
        if (i16 == 1) {
            return SUCCESS;
        }
        if (i16 == 2) {
            return NEED_PASSWORD;
        }
        if (i16 != 3) {
            return null;
        }
        return ERROR;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f405469d;
    }
}
