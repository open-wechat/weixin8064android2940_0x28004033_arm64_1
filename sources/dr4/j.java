package dr4;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Callable;
import rd5.t0;
import rd5.u0;

/* loaded from: classes11.dex */
public class j implements ie0.c {

    /* renamed from: a */
    public final Context f215683a;

    public j(Context context) {
        this.f215683a = context;
    }

    @Override // ie0.c
    public Object a(String str, String str2, String str3, String str4, String str5, final Object obj, final Object[] objArr) {
        if (str4.equals("getRemoteService")) {
            k.f215686a++;
            m2.j("MicroMsg.RecoveryInspector", "BaseGmsClient#getRemoteService, args = " + Arrays.toString(objArr) + ", count = " + k.f215686a, null);
            if (obj instanceof BaseGmsClient) {
                m2.j("MicroMsg.RecoveryInspector", "post", null);
                u0 u0Var = t0.f344539d;
                Callable callable = new Callable() { // from class: dr4.j$$a
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws SecurityException {
                        Object obj2 = obj;
                        Object[] objArr2 = objArr;
                        m2.j("MicroMsg.RecoveryInspector", "working", null);
                        Method[] declaredMethods = BaseGmsClient.class.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length) {
                                break;
                            }
                            Method method = declaredMethods[i16];
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            if (parameterTypes.length == 2 && parameterTypes[0] == IAccountAccessor.class && parameterTypes[1] == Set.class) {
                                m2.j("MicroMsg.RecoveryInspector", "delegate", null);
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                try {
                                    method.invoke(obj2, objArr2);
                                } catch (Throwable th6) {
                                    m2.s("MicroMsg.RecoveryInspector", "invoke err: " + th6.getMessage(), null);
                                }
                                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                                m2.j("MicroMsg.RecoveryInspector", "cost: " + jUptimeMillis2, null);
                                if (jUptimeMillis2 > 60000) {
                                    zn.a.a(1, "GmsLagging", null, null, String.valueOf(k.f215686a), "lagging");
                                }
                            } else {
                                i16++;
                            }
                        }
                        return null;
                    }
                };
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.m(callable, 0L, "gms-invoke");
            }
        }
        return null;
    }
}
