package com.tencent.mm.service;

import android.content.Intent;
import android.os.Message;
import ee5.b;
import gu4.m;

/* loaded from: classes11.dex */
public abstract class MMIntentService extends MMService {

    /* renamed from: i, reason: collision with root package name */
    public volatile m f182719i;

    public MMIntentService(String str) {
    }

    @Override // com.tencent.mm.service.MMService
    public void d() {
        super.d();
        this.f182719i = new m(this, b.a("close-db-while-crash"));
    }

    @Override // com.tencent.mm.service.MMService
    public void e() {
        this.f182719i.getSerial().f220771b.g();
    }

    @Override // com.tencent.mm.service.MMService
    public void f(Intent intent, int i16) {
        Message messageObtainMessage = this.f182719i.obtainMessage();
        messageObtainMessage.arg1 = i16;
        messageObtainMessage.obj = intent;
        this.f182719i.sendMessage(messageObtainMessage);
    }

    @Override // com.tencent.mm.service.MMService
    public int g(Intent intent, int i16, int i17) {
        f(intent, i17);
        return 2;
    }

    public abstract void j(Intent intent);
}
