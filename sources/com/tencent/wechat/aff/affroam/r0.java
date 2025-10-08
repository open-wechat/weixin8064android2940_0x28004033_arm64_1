package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public enum r0 implements com.tencent.mm.protobuf.h {
    AFFROAM_TASK_TYPE_UNKNOWN(0),
    AFFROAM_TASK_TYPE_AUTO_BACKUP(1),
    AFFROAM_TASK_TYPE_BACKUP(2),
    AFFROAM_TASK_TYPE_RESTORE(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f202573d;

    r0(int i16) {
        this.f202573d = i16;
    }

    public static r0 a(int i16) {
        if (i16 == 0) {
            return AFFROAM_TASK_TYPE_UNKNOWN;
        }
        if (i16 == 1) {
            return AFFROAM_TASK_TYPE_AUTO_BACKUP;
        }
        if (i16 == 2) {
            return AFFROAM_TASK_TYPE_BACKUP;
        }
        if (i16 != 3) {
            return null;
        }
        return AFFROAM_TASK_TYPE_RESTORE;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f202573d;
    }
}
