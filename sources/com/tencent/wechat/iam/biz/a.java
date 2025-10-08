package com.tencent.wechat.iam.biz;

import com.tencent.wechat.zidl2.DestructorThread;

/* loaded from: classes9.dex */
public class a extends DestructorThread.Destructor {

    /* renamed from: a, reason: collision with root package name */
    public String f202994a;

    /* renamed from: b, reason: collision with root package name */
    public String f202995b;

    /* renamed from: c, reason: collision with root package name */
    public long f202996c;

    public a(Object obj, long j16) {
        super(obj);
    }

    @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
    public void destruct() {
        ZIDL_MvRZB14SLK.ZIDL_MvRZB14SLD(this.f202996c, this.f202994a, this.f202995b);
    }
}
