package ii3;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.maas.utils.MJVideoClassifier;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public class q {

    /* renamed from: g */
    public static final k f270396g = new k(null);

    /* renamed from: h */
    public static final List f270397h = ph5.c0.i("MODEL_VIDEO_IMG_FEAT", "MODEL_VIDEO_CLASSIFICATION", "MODEL_AUDIO_CNN", "MODEL_AUDIO_TASK_IMAGE_FEAT", "MODEL_AUDIO_TASK_FUSION", "MODEL_AUDIO_TASK_AUDIO_FEAT", "MODEL_AUDIO_PREPARE");

    /* renamed from: a */
    public MJVideoClassifier f270398a;

    /* renamed from: b */
    public HandlerThread f270399b;

    /* renamed from: c */
    public kotlinx.coroutines.x0 f270400c;

    /* renamed from: d */
    public q2 f270401d;

    /* renamed from: e */
    public q2 f270402e;

    /* renamed from: f */
    public kotlinx.coroutines.e1 f270403f;

    public final void a() {
        m2.j("MicroMsg.AudioMaasClassifier", "destroy", null);
        q2 q2Var = this.f270402e;
        boolean z16 = false;
        if (q2Var != null && q2Var.a()) {
            z16 = true;
        }
        if (z16 || this.f270398a == null) {
            m2.j("MicroMsg.AudioMaasClassifier", "isReleased to return", null);
            return;
        }
        kotlinx.coroutines.x0 x0Var = this.f270400c;
        this.f270402e = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new m(this, null), 3, null) : null;
        HandlerThread handlerThread = this.f270399b;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    public final q2 b(Bitmap bmpCom, int i16, int i17, long j16) {
        kotlin.jvm.internal.o.g(bmpCom, "bmpCom");
        kotlinx.coroutines.x0 x0Var = this.f270400c;
        if (x0Var != null) {
            return kotlinx.coroutines.l.d(x0Var, null, null, new n(this, bmpCom, i16, i17, j16, null), 3, null);
        }
        return null;
    }

    public List c() {
        return f270396g.b(ph5.b0.c("MODEL_VIDEO_BGM_FEATURE"));
    }

    public String d() {
        return "MODEL_VIDEO_BGM_FEATURE";
    }

    public final void e() {
        m2.j("MicroMsg.AudioMaasClassifier", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        HandlerThread handlerThread = new HandlerThread("Thread_AudioMaasClassifier");
        handlerThread.start();
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(yk5.e.b(new Handler(handlerThread.getLooper()), null, 1, null));
        this.f270400c = x0VarA;
        this.f270399b = handlerThread;
        this.f270401d = kotlinx.coroutines.l.d(x0VarA, null, null, new o(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ii3.p
            if (r0 == 0) goto L13
            r0 = r7
            ii3.p r0 = (ii3.p) r0
            int r1 = r0.f270393f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f270393f = r1
            goto L18
        L13:
            ii3.p r0 = new ii3.p
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f270391d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f270393f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.q2 r7 = r6.f270401d
            r2 = 0
            java.lang.String r4 = "MicroMsg.AudioMaasClassifier"
            if (r7 != 0) goto L42
            java.lang.String r7 = "waitReady >> initJob is null"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r7, r2)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        L42:
            r5 = 0
            if (r7 == 0) goto L4c
            boolean r7 = r7.a()
            if (r7 != r3) goto L4c
            r5 = r3
        L4c:
            if (r5 == 0) goto L63
            java.lang.String r7 = "waitReady to join the init job"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r7, r2)
            kotlinx.coroutines.q2 r7 = r6.f270401d
            if (r7 == 0) goto L63
            r0.f270393f = r3
            kotlinx.coroutines.b3 r7 = (kotlinx.coroutines.b3) r7
            java.lang.Object r7 = r7.S(r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ii3.q.f(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
