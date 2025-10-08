package androidx.camera.camera2.internal;

import androidx.camera.core.SafeCloseImageReaderProxy;

/* loaded from: classes13.dex */
public final /* synthetic */ class ZslControlImpl$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SafeCloseImageReaderProxy f5779d;

    @Override // java.lang.Runnable
    public final void run() {
        this.f5779d.safeClose();
    }
}
