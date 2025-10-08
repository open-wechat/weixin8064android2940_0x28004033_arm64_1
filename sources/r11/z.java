package r11;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class z extends t {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f341471f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(f0 f0Var, k0 k0Var) {
        super(f0Var, k0Var);
        this.f341471f = f0Var;
    }

    @Override // r11.j0, gt4.c
    public void a() {
        super.a();
        this.f341471f.H.a(this);
        Message messageObtain = Message.obtain(this.f341471f.f255857e);
        u uVar = u.NONE;
        messageObtain.what = 4;
        long j16 = h.f341411e;
        m2.j(this.f341471f.f255856d, "enter with lifespanMillis:" + j16, null);
        if (j16 > 0) {
            gt4.j jVar = this.f341471f.f255857e;
            if (jVar == null) {
                return;
            }
            jVar.sendMessageDelayed(messageObtain, j16);
            return;
        }
        gt4.j jVar2 = this.f341471f.f255857e;
        if (jVar2 == null) {
            return;
        }
        jVar2.sendMessage(messageObtain);
    }

    @Override // gt4.c
    public void b() {
        gt4.j jVar = this.f341471f.f255857e;
        u uVar = u.NONE;
        jVar.removeMessages(4);
        this.f341471f.H.b(this);
    }

    @Override // r11.t, gt4.c
    public boolean c(Message message) {
        int iOrdinal = u.a(message.what).ordinal();
        f0 f0Var = this.f341471f;
        if (iOrdinal != 3) {
            if (iOrdinal != 5) {
                if (iOrdinal != 18) {
                    return super.c(message);
                }
                f0Var.y(f0Var.f341396m);
            }
            return true;
        }
        if (f0Var.f341406w) {
            e0.a(f0Var.C, 2);
            f0.s(f0Var);
        } else {
            f0Var.y(f0Var.f341398o);
        }
        return true;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "|StateBackgroundTemporaryDuringScreenOff";
    }
}
