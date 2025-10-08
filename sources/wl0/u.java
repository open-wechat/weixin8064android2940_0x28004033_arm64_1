package wl0;

import android.hardware.Camera;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class u implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f393403d;

    public u(float f16) {
        this.f393403d = f16;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Camera.Size size = (Camera.Size) obj;
        Camera.Size size2 = (Camera.Size) obj2;
        float fMax = (Math.max(size.width, size.height) * 1.0f) / Math.min(size.width, size.height);
        float fMax2 = (Math.max(size2.width, size2.height) * 1.0f) / Math.min(size2.width, size2.height);
        float f16 = this.f393403d;
        float fAbs = Math.abs(f16 - fMax) - Math.abs(f16 - fMax2);
        if (fAbs > 0.0f) {
            return 1;
        }
        return fAbs < 0.0f ? -1 : 0;
    }
}
