package vn;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f384794d;

    /* renamed from: e */
    public final /* synthetic */ Camera[] f384795e;

    public e1(int i16, Camera[] cameraArr) {
        this.f384794d = i16;
        this.f384795e = cameraArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int i16 = this.f384794d;
            if (i16 >= 0) {
                Camera[] cameraArr = this.f384795e;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Object obj = new Object();
                Collections.reverse(arrayList);
                cameraArr[0] = (Camera) ie0.a.k(obj, arrayList.toArray(), "com/tencent/mm/compatible/deviceinfo/MMCamera$1", "run", "()V", "android/hardware/Camera", "open", "(I)Landroid/hardware/Camera;");
            } else {
                this.f384795e[0] = (Camera) ie0.a.j(new Object(), "com/tencent/mm/compatible/deviceinfo/MMCamera$1", "run", "()V", "android/hardware/Camera", "open", "()Landroid/hardware/Camera;");
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MMCamera", e16, "syncCreateCamera error in new free thread", new Object[0]);
        }
        Object obj2 = f1.f384797a;
        synchronized (obj2) {
            try {
                obj2.notifyAll();
                m2.j("MicroMsg.MMCamera", "openCamera notifyAll", null);
            } catch (Exception e17) {
                m2.n("MicroMsg.MMCamera", e17, "MMCamera_openLooperNull notify error", new Object[0]);
            }
        }
    }
}
