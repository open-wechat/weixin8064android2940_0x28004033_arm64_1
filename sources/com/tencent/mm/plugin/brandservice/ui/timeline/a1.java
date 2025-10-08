package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.io.RandomAccessFile;

/* loaded from: classes8.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f88677d = new a1();

    public a1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        String str = w6.i(q7.b("biz_persist"), false) + "/aff_db/biz.db";
        w6.h(str + "-wal");
        w6.h(str + "-shm");
        byte[] bArrO = w6.O("/dev/urandom", 0, 4096);
        RandomAccessFile randomAccessFileC = w6.C(str, true);
        randomAccessFileC.write(bArrO);
        randomAccessFileC.close();
        com.tencent.wechat.mm.biz.c0 c0VarC = cv.a3.f206169a.c();
        if (c0VarC != null) {
            c0VarC.h();
        }
        return oh5.f0.f319900a;
    }
}
