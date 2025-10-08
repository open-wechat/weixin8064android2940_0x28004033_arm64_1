package com.tencent.mm.plugin.vqm;

import com.tencent.wechat.zidl2.DestructorThread;

/* loaded from: classes14.dex */
public class e extends DestructorThread.Destructor {

    /* renamed from: a, reason: collision with root package name */
    public String f167319a;

    /* renamed from: b, reason: collision with root package name */
    public String f167320b;

    /* renamed from: c, reason: collision with root package name */
    public long f167321c;

    public e(Object obj, long j16) {
        super(obj);
    }

    @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
    public void destruct() {
        ZIDL_dPmnyryCK.ZIDL_dPmnyryCD(this.f167321c, this.f167319a, this.f167320b);
    }
}
