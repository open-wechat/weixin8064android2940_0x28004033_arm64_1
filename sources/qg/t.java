package qg;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashSet;

/* loaded from: classes11.dex */
public class t implements Handler.Callback {

    /* renamed from: d */
    public r f336683d;

    /* renamed from: e */
    public final m f336684e;

    /* renamed from: f */
    public final Handler f336685f;

    /* renamed from: g */
    public final Context f336686g;

    /* renamed from: h */
    public final f0 f336687h;

    /* renamed from: i */
    public final long f336688i;

    public t(m mVar, Context context, f0 f0Var, long j16) {
        this.f336688i = 0L;
        this.f336684e = mVar;
        if (this.f336685f == null) {
            this.f336685f = new Handler(Looper.getMainLooper(), this);
        }
        this.f336686g = context;
        this.f336687h = f0Var;
        this.f336688i = Math.max(j16, 3000L);
    }

    public void a(s sVar) {
        int size;
        int iOrdinal = this.f336687h.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            Context context = this.f336686g;
            synchronized (this) {
                r rVar = this.f336683d;
                if (rVar != null) {
                    synchronized (rVar) {
                        ((HashSet) rVar.f336677f).remove(sVar);
                        size = ((HashSet) rVar.f336677f).size();
                    }
                    if (size == 0) {
                        vi.j.c("Matrix.WarmUpScheduler", "Unregister idle receiver.", new Object[0]);
                        context.unregisterReceiver(this.f336683d);
                        this.f336683d = null;
                    }
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        m mVar = this.f336684e;
        if (i16 == 1) {
            mVar.f336658d.a(new c(mVar, (CancellationSignal) message.obj), "warm-up");
            return false;
        }
        if (i16 == 2) {
            mVar.f336658d.a(new f(mVar, (CancellationSignal) message.obj), "consuming-up");
            return false;
        }
        if (i16 == 3) {
            mVar.f336658d.a(new e(mVar, (CancellationSignal) message.obj), "clean-up");
            return false;
        }
        if (i16 != 4) {
            return false;
        }
        mVar.f336658d.a(new h(mVar, (CancellationSignal) message.obj), "compute-disk-usage");
        return false;
    }
}
