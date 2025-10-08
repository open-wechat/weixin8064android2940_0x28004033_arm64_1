package je;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class g {
    public static final Object a(String logName, di5.a block) {
        String string;
        o.g(logName, "logName");
        o.g(block, "block");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object objInvoke = block.invoke();
        if (objInvoke instanceof f) {
            string = ((f) objInvoke).R();
        } else if (objInvoke == null || (string = objInvoke.toString()) == null) {
            string = "";
        }
        boolean zA = s4.a();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (jElapsedRealtime2 <= 32 || !zA) {
            m2.j("Luggage.Utils.Profile", "runProfiled:log:" + logName + " cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        } else {
            m2.s("Luggage.Utils.Profile", "block main thread and skip " + ((int) (jElapsedRealtime2 / 16)) + " frames! runProfiled:log:" + logName + " cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        }
        return objInvoke;
    }

    public static final String b(String logName, Runnable run) {
        String string;
        o.g(logName, "logName");
        o.g(run, "run");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        run.run();
        if ("" instanceof f) {
            string = ((f) "").R();
        } else {
            string = "".toString();
            if (string == null) {
                string = "";
            }
        }
        boolean zA = s4.a();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (jElapsedRealtime2 <= 32 || !zA) {
            m2.j("Luggage.Utils.Profile", "runProfiled:log:" + logName + " cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        } else {
            m2.s("Luggage.Utils.Profile", "block main thread and skip " + ((int) (jElapsedRealtime2 / 16)) + " frames! runProfiled:log:" + logName + " cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        }
        return "";
    }
}
