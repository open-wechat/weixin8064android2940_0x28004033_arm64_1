package xc5;

import com.tencent.stubs.logger.Log;

/* loaded from: classes13.dex */
public class s extends i {

    /* renamed from: d, reason: collision with root package name */
    public final e0 f422501d;

    /* renamed from: e, reason: collision with root package name */
    public final int f422502e;

    public s(e0 e0Var, int i16) {
        this.f422501d = e0Var;
        this.f422502e = i16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        e0 e0Var = this.f422501d;
        try {
            Log.i("CameraTask.CameraReOpenTask", "reopen camera");
            ((c) e0Var).a();
            ((c) e0Var).i(this.f422502e);
            ((c) e0Var).n(new r(this));
            return null;
        } catch (Exception e16) {
            Log.e("CameraTask.CameraReOpenTask", "reopen camera failed! %s", e16.getMessage());
            Log.e("CameraTask.CameraReOpenTask", e16, "reOpenCamera exception");
            return null;
        }
    }
}
