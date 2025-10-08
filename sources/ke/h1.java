package ke;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineLogic;
import com.tencent.skyline.SkylineRuntime;
import io.flutter.embedding.engine.TaskRunnerJNI;

/* loaded from: classes8.dex */
public final class h1 {

    /* renamed from: a */
    public static final h1 f288621a = new h1();

    /* renamed from: b */
    public static boolean f288622b;

    /* renamed from: c */
    public static SkylineRuntime f288623c;

    /* renamed from: d */
    public static boolean f288624d;

    /* renamed from: e */
    public static int f288625e;

    public final SkylineRuntime a() {
        SkylineRuntime skylineRuntime = new SkylineRuntime();
        skylineRuntime.init();
        if (f288622b) {
            long runtimePtr = skylineRuntime.getRuntimePtr();
            try {
                SkylineLogic.preloadTaskRunner(runtimePtr);
            } catch (Error e16) {
                m2.e("SkylinePreloader", "preloadTaskRunner " + runtimePtr + ' ' + skylineRuntime + " fail: " + e16, null);
            } catch (Exception e17) {
                m2.e("SkylinePreloader", "preloadTaskRunner " + runtimePtr + ' ' + skylineRuntime + " fail: " + e17, null);
            }
            TaskRunnerJNI taskRunner = SkylineLogic.getTaskRunner(runtimePtr);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(runtimePtr);
            sb6.append(' ');
            sb6.append(skylineRuntime);
            sb6.append(" use task_Runner: ");
            sb6.append(taskRunner);
            sb6.append(" - ");
            sb6.append(taskRunner != null ? Long.valueOf(taskRunner.getTaskRunnerAddress()) : null);
            m2.j("SkylinePreloader", sb6.toString(), null);
            if (taskRunner != null) {
                skylineRuntime.initUITaskRunner(taskRunner.getTaskRunnerAddress());
            }
            if (taskRunner != null) {
                taskRunner.post(new g1(skylineRuntime));
            }
        }
        return skylineRuntime;
    }
}
