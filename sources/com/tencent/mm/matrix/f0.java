package com.tencent.mm.matrix;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class f0 extends com.tencent.matrix.lifecycle.a {
    @Override // com.tencent.matrix.lifecycle.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Object obj;
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j("MicroMsg.OppoLeakFixer", "fixOplusCursorFeedbackManagerLeak", null);
        oh5.g gVar = h0.f64707b;
        try {
            Object[] objArr = (Object[]) ((oh5.n) h0.f64707b).getValue();
            int length = objArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    i16 = -1;
                    obj = null;
                    break;
                } else {
                    obj = objArr[i16];
                    if (kotlin.jvm.internal.o.b(obj != null ? obj.getClass().getName() : null, "android.widget.OplusCursorFeedbackManager")) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            if (obj == null) {
                m2.e("MicroMsg.OppoLeakFixer", "OplusCursorFeedbackManager instance not found", null);
            } else {
                if (System.currentTimeMillis() - h0.f64706a < TimeUnit.MINUTES.toMillis(1L)) {
                    m2.j("MicroMsg.OppoLeakFixer", "skip for freq", null);
                    return;
                }
                m2.j("MicroMsg.OppoLeakFixer", "fix Oplus leak", null);
                h0.f64706a = System.currentTimeMillis();
                ((Object[]) ((oh5.n) h0.f64707b).getValue())[i16] = null;
            }
        } catch (ClassNotFoundException e16) {
            vi.j.d("MicroMsg.OppoLeakFixer", e16, "", new Object[0]);
        } catch (NoSuchFieldException e17) {
            vi.j.d("MicroMsg.OppoLeakFixer", e17, "", new Object[0]);
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.OppoLeakFixer", th6, "", new Object[0]);
        }
    }
}
