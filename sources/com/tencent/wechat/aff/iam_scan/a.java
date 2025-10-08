package com.tencent.wechat.aff.iam_scan;

import com.tencent.wechat.zidl2.DestructorThread;

/* loaded from: classes13.dex */
public class a extends DestructorThread.Destructor {

    /* renamed from: a, reason: collision with root package name */
    public String f202774a;

    /* renamed from: b, reason: collision with root package name */
    public String f202775b;

    /* renamed from: c, reason: collision with root package name */
    public long f202776c;

    public a(Object obj, long j16) {
        super(obj);
    }

    @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
    public void destruct() {
        ZIDL_nneooqeyK.ZIDL_nneooqeyD(this.f202776c, this.f202774a, this.f202775b);
    }
}
