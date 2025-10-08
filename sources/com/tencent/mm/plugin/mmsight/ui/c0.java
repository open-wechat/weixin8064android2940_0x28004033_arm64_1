package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMSightRecordButton f140501e;

    public c0(MMSightRecordButton mMSightRecordButton, int i16) {
        this.f140501e = mMSightRecordButton;
        this.f140500d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*android.view.View*/.setVisibility(this.f140500d);
    }
}
