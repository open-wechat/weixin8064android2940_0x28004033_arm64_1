package tn;

import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final class o implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public static final o f365958d = new o();

    @Override // java.util.concurrent.Callable
    public Object call() throws CameraAccessException {
        m2.j("MicroMsg.PluginCamera", "initCameraNumbers getNumberOfCameras start", null);
        q qVar = q.f365960a;
        q.f365961b = Camera.getNumberOfCameras();
        m2.j("MicroMsg.PluginCamera", "initCameraNumbers getNumberOfCameras Done mCameraNumber is " + q.f365961b, null);
        q qVar2 = q.f365960a;
        qVar2.b();
        qVar2.a();
        r4.G().putInt("cameraNumberCache", q.f365961b);
        r4.G().putInt("camera2NumberInfoCache", q.f365964e);
        r4.G().putString("camera2SupportLevelsCache", q.f365965f);
        return Integer.valueOf(q.f365961b);
    }
}
