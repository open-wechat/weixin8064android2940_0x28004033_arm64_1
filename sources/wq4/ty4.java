package wq4;

/* loaded from: classes7.dex */
public enum ty4 implements com.tencent.mm.protobuf.h {
    E_CMD_UNKNOWN(0),
    E_CMD_CLEAR_MSG(1),
    E_CMD_ENTER_FROMHB(2),
    E_CMD_ENTER_FROMCARD(3),
    E_CMD_ENTER_FROMSEARCH(4),
    E_CMD_ENTER_FROM_QRSCAN(6);


    /* renamed from: d, reason: collision with root package name */
    public final int f411155d;

    ty4(int i16) {
        this.f411155d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f411155d;
    }
}
