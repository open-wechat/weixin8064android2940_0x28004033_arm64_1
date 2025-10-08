package u34;

import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes15.dex */
public class a0 extends r34.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f369586d;

    public a0(f0 f0Var) {
        this.f369586d = f0Var;
    }

    @Override // r34.e, com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL
    public void keep_OnError(int i16) {
        m2.e("MicroMsg.TalkRoomServer", "engineCallback OnError: %d", Integer.valueOf(i16));
        v vVarFa = l.fa();
        long j16 = vVarFa.A;
        if (j16 != 0) {
            boolean z16 = x8.f182599a;
            vVarFa.f369673c = SystemClock.elapsedRealtime() - j16;
        }
        l.fa().f369674d = 1;
        this.f369586d.f369612x.b("component OnError " + i16, 99, i16);
        new q3(Looper.getMainLooper()).post(new z(this));
    }

    @Override // r34.e, com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL
    public void keep_OnOpenSuccess() {
        m2.j("MicroMsg.TalkRoomServer", "OnOpenSuccess", null);
        f0 f0Var = this.f369586d;
        int i16 = f0Var.f369597f;
        if (i16 != 1) {
            m2.s("MicroMsg.TalkRoomServer", "has exit the talkroom state:%d", Integer.valueOf(i16));
            return;
        }
        v vVarFa = l.fa();
        long j16 = vVarFa.A;
        if (j16 != 0) {
            boolean z16 = x8.f182599a;
            vVarFa.f369673c = SystemClock.elapsedRealtime() - j16;
        }
        new q3(Looper.getMainLooper()).post(new y(this));
        f0Var.g();
        t0 t0Var = f0Var.f369612x;
        t0Var.getClass();
        k0 k0Var = new k0(t0Var);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            k0Var.run();
        } else {
            t0Var.f369670b.post(k0Var);
        }
    }
}
