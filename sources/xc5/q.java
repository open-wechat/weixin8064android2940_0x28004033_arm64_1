package xc5;

import com.tencent.stubs.logger.Log;

/* loaded from: classes13.dex */
public class q extends g {

    /* renamed from: e, reason: collision with root package name */
    public final e0 f422499e;

    /* renamed from: f, reason: collision with root package name */
    public final int f422500f;

    public q(e0 e0Var, int i16) {
        this.f422499e = e0Var;
        this.f422500f = i16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            this.f422496d = false;
            if (((c) this.f422499e).f422472b) {
                Log.i("CameraTask.DefaultOpenTask", "camera is already opened, do not open again");
            } else {
                Log.i("CameraTask.DefaultOpenTask", "do open camera");
                ((c) this.f422499e).i(this.f422500f);
                ((c) this.f422499e).n(new p(this));
            }
            return null;
        } catch (Exception e16) {
            Log.e("CameraTask.DefaultOpenTask", "open camera failed! %s", e16.getMessage());
            Log.e("CameraTask.DefaultOpenTask", e16, "openCamera exception");
            this.f422496d = true;
            return null;
        }
    }
}
