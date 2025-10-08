package c.t.m.sapp.c;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.text.SimpleDateFormat;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a */
    public static final byte[] f18867a = new byte[0];

    /* renamed from: b */
    public static e f18868b;

    /* renamed from: d */
    public HandlerThread f18870d;

    /* renamed from: e */
    public a f18871e;

    /* renamed from: f */
    public boolean f18872f;

    /* renamed from: g */
    public Context f18873g;

    /* renamed from: h */
    public j f18874h;

    /* renamed from: c */
    public final String f18869c = "DexAsynchHandler";

    /* renamed from: i */
    public SimpleDateFormat f18875i = new SimpleDateFormat("HHmmss");

    /* renamed from: j */
    public SimpleDateFormat f18876j = new SimpleDateFormat("yyyyMMdd-HHmmss");

    public class a extends Handler {

        /* renamed from: a */
        public StringBuilder f18877a;

        public a(Looper looper) {
            super(looper);
            StringBuilder sb6 = new StringBuilder(1024);
            this.f18877a = sb6;
            sb6.setLength(0);
        }

        public void a(Message message) {
            try {
                if (message.what != 10008) {
                    return;
                }
                q.a(e.this.f18873g);
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            a(message);
        }
    }

    public e(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f18873g = applicationContext;
        this.f18874h = new j(applicationContext);
    }

    public static e b() {
        return f18868b;
    }

    public void a() {
    }

    public void c() {
        try {
            if (this.f18872f) {
                return;
            }
            HandlerThread handlerThread = new HandlerThread("d_thread");
            this.f18870d = handlerThread;
            handlerThread.start();
            a aVar = new a(this.f18870d.getLooper());
            this.f18871e = aVar;
            this.f18872f = true;
            n.a(aVar, 10008, 1000L);
        } catch (Throwable unused) {
            q.a(this.f18873g);
        }
    }

    public void d() {
    }

    public void a(String str, String str2) {
    }

    public static e a(Context context) {
        if (f18868b == null) {
            synchronized (e.class) {
                if (f18868b == null) {
                    f18868b = new e(context);
                }
            }
        }
        return f18868b;
    }
}
