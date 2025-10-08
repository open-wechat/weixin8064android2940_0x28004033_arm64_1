package com.tencent.mm.vfs;

import com.tencent.mm.vfs.FastList;

/* loaded from: classes10.dex */
public class w1 implements AutoCloseable {

    /* renamed from: d, reason: collision with root package name */
    public long f199907d;

    /* renamed from: e, reason: collision with root package name */
    public final FastList.TagSet[] f199908e;

    public w1(long j16, FastList.TagSet[] tagSetArr, v1 v1Var) {
        this.f199907d = j16;
        this.f199908e = tagSetArr;
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        long j16 = this.f199907d;
        if (j16 != 0) {
            FastList.close(j16);
            this.f199907d = 0L;
        }
    }
}
