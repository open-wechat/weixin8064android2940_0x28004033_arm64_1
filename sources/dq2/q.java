package dq2;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes10.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f215490d;

    public q(x xVar, boolean z16) {
        this.f215490d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        r4.H("mmkv.wallet").putBoolean("MMKV_KEY_HAS_FACE_ID", this.f215490d);
    }
}
