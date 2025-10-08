package com.tencent.mm.plugin.zero;

import android.content.Context;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.m2;
import tq4.lf;

@cv4.b(dependencies = {LoadNormsgJNIService.class, s0.class})
/* loaded from: classes11.dex */
public class LoadProtocolJNIService extends bv4.w {

    /* renamed from: com.tencent.mm.plugin.zero.LoadProtocolJNIService$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MMProtocalJni.setClientPackVersion(lf.f366626g);
        }
    }

    /* renamed from: com.tencent.mm.plugin.zero.LoadProtocolJNIService$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MMProtocalJni.setProtocalJniLogLevel(m2.g());
        }
    }

    /* renamed from: com.tencent.mm.plugin.zero.LoadProtocolJNIService$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MMProtocalJni.setIsLite(false);
        }
    }

    private void retryOnce(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable unused) {
            runnable.run();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        eo.d0.o("MMProtocalJni");
        retryOnce(new Runnable() { // from class: com.tencent.mm.plugin.zero.LoadProtocolJNIService.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MMProtocalJni.setClientPackVersion(lf.f366626g);
            }
        });
        retryOnce(new Runnable() { // from class: com.tencent.mm.plugin.zero.LoadProtocolJNIService.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MMProtocalJni.setProtocalJniLogLevel(m2.g());
            }
        });
        retryOnce(new Runnable() { // from class: com.tencent.mm.plugin.zero.LoadProtocolJNIService.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MMProtocalJni.setIsLite(false);
            }
        });
    }
}
