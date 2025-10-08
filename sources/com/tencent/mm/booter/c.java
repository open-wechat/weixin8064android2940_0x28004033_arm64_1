package com.tencent.mm.booter;

/* loaded from: classes11.dex */
public class c implements com.tencent.mm.sdk.platformtools.w2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoreService f60399a;

    public c(CoreService coreService) {
        this.f60399a = coreService;
    }

    @Override // com.tencent.mm.sdk.platformtools.w2
    public void cancel() {
        MMReceivers$AlarmReceiver.d(this.f60399a.getApplicationContext());
    }

    @Override // com.tencent.mm.sdk.platformtools.w2
    public void prepare() {
        MMReceivers$AlarmReceiver.b(this.f60399a.getApplicationContext());
    }
}
