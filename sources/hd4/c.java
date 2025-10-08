package hd4;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.StringWriter;
import kotlin.jvm.internal.o;
import um0.h;
import wd5.f;
import wd5.i;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a */
    public final String f260704a;

    /* renamed from: b */
    public final q3 f260705b;

    /* renamed from: c */
    public final HandlerThread f260706c;

    /* renamed from: d */
    public h f260707d;

    public c(String usage) {
        o.g(usage, "usage");
        this.f260704a = usage;
        int i16 = i.f391268b;
        HandlerThread handlerThreadA = f.a("voip{" + usage + '}', 10);
        this.f260706c = handlerThreadA;
        m2.j("MicroMsg.VoipThread", "init voip render thread " + usage, null);
        handlerThreadA.start();
        q3 q3Var = new q3(handlerThreadA.getLooper());
        this.f260705b = q3Var;
        q3Var.setLogging(false);
        m2.j("MicroMsg.VoipThread", "start: " + handlerThreadA.getName(), null);
    }

    public final boolean a() {
        Message runningMessage;
        q3 q3Var = this.f260705b;
        if (((q3Var == null || (runningMessage = q3Var.getRunningMessage()) == null) ? null : runningMessage.getCallback()) == null) {
            return false;
        }
        StackTraceElement[] stackTrace = this.f260706c.getStackTrace();
        StringWriter stringWriter = new StringWriter();
        o.d(stackTrace);
        for (StackTraceElement stackTraceElement : stackTrace) {
            stringWriter.write(stackTraceElement.toString());
            stringWriter.write("\n");
        }
        stringWriter.flush();
        m2.j("MicroMsg.VoipThread", "voip{" + this.f260704a + "} current run " + stringWriter, null);
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        return true;
    }

    public final void b(Runnable callback) {
        o.g(callback, "callback");
        q3 q3Var = this.f260705b;
        if (q3Var != null) {
            q3Var.post(callback);
        }
    }

    public final void c(final di5.a callback) {
        q3 q3Var;
        o.g(callback, "callback");
        Looper looperMyLooper = Looper.myLooper();
        HandlerThread handlerThread = this.f260706c;
        if (o.b(looperMyLooper, handlerThread.getLooper())) {
            callback.invoke();
        } else {
            if (!handlerThread.isAlive() || (q3Var = this.f260705b) == null) {
                return;
            }
            q3Var.post(new Runnable(callback) { // from class: hd4.b

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f260703d;

                {
                    o.g(callback, "function");
                    this.f260703d = callback;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f260703d.invoke();
                }
            });
        }
    }

    public final void d() {
        m2.j("MicroMsg.VoipThread", "release voip render thread " + this.f260704a, null);
        q3 q3Var = this.f260705b;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        c(new a(this));
    }
}
