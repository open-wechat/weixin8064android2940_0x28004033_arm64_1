package ne;

import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class i0 implements v {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f310586a = new HashMap();

    @Override // ne.v
    public boolean a(int i16, int i17, int i18, int i19) {
        HashMap map = this.f310586a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        SurfaceTexture surfaceTexture = (SurfaceTexture) map.get(sb6.toString());
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i18, i19);
        }
        return surfaceTexture != null;
    }

    @Override // ne.v
    public boolean b(int i16, int i17) {
        HashMap map = this.f310586a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        return map.remove(sb6.toString()) != null;
    }

    @Override // ne.v
    public boolean c(int i16, int i17, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        return false;
    }

    @Override // ne.v
    public SurfaceTexture d(int i16, int i17) {
        re.b bVar = new re.b(0);
        HashMap map = this.f310586a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        map.put(sb6.toString(), bVar);
        return bVar;
    }
}
