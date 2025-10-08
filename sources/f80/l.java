package f80;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import bv4.w;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.a4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import hr4.r0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

@cv4.b
/* loaded from: classes11.dex */
public class l extends w {
    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        a4.a(new k(this));
        if (v9.f182561c) {
            final Context context2 = a3.f181960a;
            boolean z16 = false;
            if (!r0.d(context2)) {
                new hr4.w(context2, "recovery_exercise").e();
                if ((r0.getInt("exercise_flags", 0) & 4) == 4) {
                    hr4.w wVar = new hr4.w(context2, "recovery_exercise");
                    wVar.e();
                    final int i16 = wVar.getInt("exercise_delay", 5);
                    hr4.w wVar2 = new hr4.w(context2, "recovery_exercise");
                    wVar2.e();
                    final int i17 = wVar2.getInt("exercise_times", 3);
                    Bundle bundle = new Bundle();
                    SharedPreferences sharedPreferences = context2.getSharedPreferences("recovery_exercise", 4);
                    if (sharedPreferences == null) {
                        throw new IllegalStateException("Persis#load() has not yet been called");
                    }
                    final String string = bundle.containsKey("exercise_crash_type") ? bundle.getString("exercise_crash_type") : sharedPreferences.getString("exercise_crash_type", "");
                    if (i16 > 0 && i16 < 100 && i17 > 0 && dr4.a.a(string)) {
                        new Handler().postDelayed(new Runnable(context2, i16, i17, string) { // from class: dr4.a$$a

                            /* renamed from: d, reason: collision with root package name */
                            public final /* synthetic */ Context f215678d;

                            /* renamed from: e, reason: collision with root package name */
                            public final /* synthetic */ int f215679e;

                            /* renamed from: f, reason: collision with root package name */
                            public final /* synthetic */ String f215680f;

                            {
                                this.f215679e = i17;
                                this.f215680f = string;
                            }

                            @Override // java.lang.Runnable
                            public final void run() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
                                String[] strArr = {"java", "native", "kill"};
                                String str = this.f215680f;
                                if ("random".equals(str)) {
                                    str = strArr[new Random(System.currentTimeMillis()).nextInt(3)];
                                }
                                int i18 = this.f215679e - 1;
                                Context context3 = this.f215678d;
                                hr4.m.a(context3, i18);
                                if (i18 <= 0) {
                                    a.b(context3);
                                }
                                if ("java".equals(str)) {
                                    throw new RuntimeException("!!Fake JavaCrash for recovery timer practise!!");
                                }
                                if ("native".equals(str)) {
                                    try {
                                        Class<?> cls = Class.forName("dalvik.system.VMDebug");
                                        Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                                        declaredMethod.setAccessible(true);
                                        Method method = (Method) declaredMethod.invoke(cls, AppMeasurement.CRASH_ORIGIN, new Class[0]);
                                        method.setAccessible(true);
                                        method.invoke(null, new Object[0]);
                                        return;
                                    } catch (Exception unused) {
                                        Process.sendSignal(Process.myPid(), 6);
                                        return;
                                    }
                                }
                                if (!"kill".equals(str)) {
                                    if (MMBugReportContents.f50574c.equals(str)) {
                                        new Handler(Looper.getMainLooper()).post(new b());
                                        return;
                                    }
                                    return;
                                }
                                int iMyPid = Process.myPid();
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(Integer.valueOf(iMyPid));
                                Object obj = new Object();
                                Collections.reverse(arrayList);
                                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/recovery/RecoveryExercise", "mockKillProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(obj, "com/tencent/mm/recovery/RecoveryExercise", "mockKillProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                            }
                        }, i16 * 1000);
                        z16 = true;
                    }
                }
            }
            m2.j("RecoveryOnSplashService", "Scheduling recovery exercise = %s", Boolean.valueOf(z16));
        }
    }
}
