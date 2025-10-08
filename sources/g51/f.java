package g51;

import com.tencent.mm.xeffect.FaceTracker;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes13.dex */
public class f {

    /* renamed from: d, reason: collision with root package name */
    public static f f236130d;

    /* renamed from: a, reason: collision with root package name */
    public FaceTracker f236131a;

    /* renamed from: b, reason: collision with root package name */
    public final ExecutorService f236132b = Executors.newSingleThreadExecutor();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f236133c = new ArrayList();

    public static synchronized f b() {
        if (f236130d == null) {
            f236130d = new f();
        }
        return f236130d;
    }

    public int a(c cVar) {
        switch (cVar) {
            case ResultOK:
                return 0;
            case ResultNotInit:
                return 1;
            case ResultInited:
                return 2;
            case ResultInitFail:
                return 3;
            case ResultNoLicense:
                return 4;
            case ResultFaceDetectedFail:
                return 5;
            case ResultStopFail:
                return 6;
            case ResultUndefinedError:
                return 7;
            default:
                return -1;
        }
    }
}
