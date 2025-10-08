package wm0;

import android.hardware.Camera;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class f implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((Camera.Size) obj2).width), Integer.valueOf(((Camera.Size) obj).width));
    }
}
