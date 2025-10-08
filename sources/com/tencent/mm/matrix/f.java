package com.tencent.mm.matrix;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public final class f extends com.tencent.matrix.lifecycle.a {
    @Override // com.tencent.matrix.lifecycle.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j("MicroMsg.HuaweiLeakFixer", "fixHwDamageRectFpsManagerLeak", null);
        oh5.g gVar = i.f64708a;
        try {
            oh5.g gVar2 = i.f64710c;
            Field field = (Field) ((oh5.n) gVar2).getValue();
            oh5.g gVar3 = i.f64709b;
            Context context = (Context) field.get(((oh5.n) gVar3).getValue());
            if (context != null) {
                if (kotlin.jvm.internal.o.b(context, activity) || kotlin.jvm.internal.o.b(context.getClass().getName(), "com.tencent.mm.splash.SplashHackActivity")) {
                    ((Field) ((oh5.n) gVar2).getValue()).set(((oh5.n) gVar3).getValue(), null);
                    m2.j("MicroMsg.HuaweiLeakFixer", "fixed, mContext = " + context, null);
                } else if (context instanceof Activity) {
                    m2.j("MicroMsg.HuaweiLeakFixer", "mContext is Activity, mContext = " + context + ", destroyingActivity = " + activity, null);
                } else {
                    m2.j("MicroMsg.HuaweiLeakFixer", "mContext is not Activity, mContext = " + context, null);
                }
            }
        } catch (ClassNotFoundException e16) {
            vi.j.d("MicroMsg.HuaweiLeakFixer", e16, "", new Object[0]);
        } catch (NoSuchFieldException e17) {
            vi.j.d("MicroMsg.HuaweiLeakFixer", e17, "", new Object[0]);
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.HuaweiLeakFixer", th6, "", new Object[0]);
        }
    }
}
