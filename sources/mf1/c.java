package mf1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f304731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f304732e;

    public c(boolean z16, boolean z17) {
        this.f304731d = z16;
        this.f304732e = z17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.BaseAudioManager", "isBluetoothScoOn: %s isBluetoothA2dpOn: %s, isBluetoothCanUse: %s", Boolean.valueOf(this.f304731d), Boolean.valueOf(this.f304732e), Boolean.valueOf(pf1.c.f326869a.b()));
    }
}
