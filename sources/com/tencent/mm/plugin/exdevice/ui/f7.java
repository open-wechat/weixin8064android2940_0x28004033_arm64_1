package com.tencent.mm.plugin.exdevice.ui;

import wq4.n70;

/* loaded from: classes7.dex */
public final class f7 implements c75.c {

    /* renamed from: d */
    public final long f93913d;

    /* renamed from: e */
    public final n70 f93914e;

    public f7(SportHistoryUI sportHistoryUI, long j16, n70 record) {
        kotlin.jvm.internal.o.g(record, "record");
        this.f93913d = j16;
        this.f93914e = record;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f93913d;
    }

    @Override // c75.c
    public int h() {
        return 5;
    }
}
