package com.tencent.mm.plugin.voip.ui;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f166919d;

    /* renamed from: e */
    public final /* synthetic */ int f166920e;

    /* renamed from: f */
    public final /* synthetic */ boolean f166921f;

    /* renamed from: g */
    public final /* synthetic */ MMSuperAlert f166922g;

    public j(MMSuperAlert mMSuperAlert, int i16, int i17, boolean z16) {
        this.f166922g = mMSuperAlert;
        this.f166919d = i16;
        this.f166920e = i17;
        this.f166921f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSuperAlert mMSuperAlert = this.f166922g;
        int i16 = this.f166919d;
        String string = i16 == 0 ? "" : mMSuperAlert.getString(i16);
        int i17 = this.f166920e;
        tw4.e1.G(this.f166922g, string, i17 != 0 ? mMSuperAlert.getString(i17) : "", this.f166921f, new h(this), new i(this));
    }
}
