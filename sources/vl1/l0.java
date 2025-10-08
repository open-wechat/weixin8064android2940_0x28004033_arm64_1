package vl1;

import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class l0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f384253d;

    public l0(long j16) {
        this.f384253d = j16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            m0.f384260b.f424677d.r().execSQL("DELETE FROM WxFileIndexLinkify WHERE id = ?", new Object[]{Long.valueOf(this.f384253d)});
            return Boolean.TRUE;
        } catch (Throwable th6) {
            throw new RuntimeException("deleteLinkifyById failed : " + th6.getMessage());
        }
    }
}
