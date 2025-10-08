package fd4;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import c8.h0;
import com.tencent.mm.sdk.platformtools.m2;
import fm3.e0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static TextToSpeech f227953c;

    /* renamed from: f, reason: collision with root package name */
    public static e0 f227956f;

    /* renamed from: a, reason: collision with root package name */
    public static final e f227951a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final String f227952b = (vj0.b.Y() + "app_ringtone") + '/';

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f227954d = true;

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f227955e = new AtomicBoolean(false);

    public final void a() {
        m2.j("MicroMsg.VoIPCallingTTSUtil", "destory tts player", null);
        TextToSpeech textToSpeech = f227953c;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        e0 e0Var = f227956f;
        if (e0Var != null) {
            h0 h0Var = e0Var.f231812a;
            if (h0Var != null) {
                h0Var.l();
            }
            h0 h0Var2 = e0Var.f231812a;
            if (h0Var2 != null) {
                h0Var2.release();
            }
        }
        f227956f = null;
        TextToSpeech textToSpeech2 = f227953c;
        if (textToSpeech2 != null) {
            textToSpeech2.shutdown();
        }
        f227953c = null;
    }

    public final void b(Context ctx, TextToSpeech.OnInitListener listener) {
        o.g(ctx, "ctx");
        o.g(listener, "listener");
        if (f227953c == null) {
            f227953c = new TextToSpeech(ctx.getApplicationContext(), listener);
        } else {
            listener.onInit(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r12, java.lang.String r13, fd4.a r14) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fd4.e.c(java.lang.String, java.lang.String, fd4.a):void");
    }
}
