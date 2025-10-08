package com.tencent.mm.plugin.voipmp.platform;

import com.tencent.wechat.zidl2.DestructorThread;

/* loaded from: classes13.dex */
public class i extends DestructorThread.Destructor {

    /* renamed from: a, reason: collision with root package name */
    public String f167277a;

    /* renamed from: b, reason: collision with root package name */
    public String f167278b;

    /* renamed from: c, reason: collision with root package name */
    public long f167279c;

    public i(Object obj, long j16) {
        super(obj);
    }

    @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
    public void destruct() {
        ZIDL_DVO6HrxwK.ZIDL_DVO6HrxwD(this.f167279c, this.f167277a, this.f167278b);
    }
}
