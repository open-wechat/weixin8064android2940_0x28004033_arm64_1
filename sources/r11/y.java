package r11;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class y extends t {

    /* renamed from: f, reason: collision with root package name */
    public boolean f341469f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f341470g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f0 f0Var, k0 k0Var) {
        super(f0Var, k0Var);
        this.f341470g = f0Var;
    }

    @Override // r11.j0, gt4.c
    public void a() {
        boolean z16;
        super.a();
        if (this.f341470g.f341408y.get()) {
            m2.e(this.f341470g.f341404u, "invokeEnterMethods: %s, sm stopped", "|BackgroundTemporary");
            return;
        }
        if (this.f341470g.f341405v.i0() == null) {
            m2.e(this.f341470g.f341404u, "invokeEnterMethods: %s, NULL sysConfig, transitionTo StateSuspend", "|BackgroundTemporary");
            f0 f0Var = this.f341470g;
            if (f0Var.f341406w) {
                f0.s(f0Var);
                return;
            } else {
                f0Var.y(f0Var.f341397n);
                return;
            }
        }
        if (this.f341470g.f341405v.i0().f258275p == Integer.MAX_VALUE) {
            return;
        }
        Message messageC = this.f341470g.c();
        if (messageC == null) {
            z16 = false;
        } else {
            u uVar = u.NONE;
            if (5 != messageC.what) {
                Object obj = messageC.obj;
                if (obj instanceof Message) {
                    Message message = (Message) obj;
                    if (5 == message.what) {
                        message.recycle();
                    }
                }
                z16 = false;
            }
            z16 = true;
        }
        m2.j(this.f341470g.f341404u, "invokeEnterMethods %s, awakenInBackground:%b", "|BackgroundTemporary", Boolean.valueOf(z16));
        Message messageObtain = Message.obtain(this.f341470g.f255857e);
        u uVar2 = u.NONE;
        messageObtain.what = 4;
        Bundle bundle = new Bundle(1);
        bundle.putBoolean("awakenInBackground", z16);
        messageObtain.obj = bundle;
        this.f341470g.f255857e.sendMessageDelayed(messageObtain, this.f341470g.f341405v.i0().f258275p * 1000);
    }

    @Override // gt4.c
    public void b() {
        gt4.j jVar = this.f341470g.f255857e;
        u uVar = u.NONE;
        jVar.removeMessages(4);
        this.f341469f = false;
        this.f341470g.H.b(this);
    }

    @Override // r11.t, gt4.c
    public boolean c(Message message) {
        int iOrdinal = u.a(message.what).ordinal();
        if (iOrdinal != 3) {
            if (iOrdinal != 6) {
                if (iOrdinal != 18) {
                    return super.c(message);
                }
                this.f341469f = false;
                this.f341470g.H.b(this);
                return true;
            }
            this.f341469f = true;
            this.f341470g.H.a(this);
            m2.j(this.f341470g.f255856d, "BackgroundTemporary process ON_SYSTEM_SCREEN_OFF, no suicide", null);
            m2.j(this.f341470g.f341404u, "BackgroundTemporary process ON_SYSTEM_SCREEN_OFF", null);
            f0 f0Var = this.f341470g;
            f0Var.y(f0Var.f341399p);
            return true;
        }
        if (this.f341470g.f341405v.d0().u()) {
            f0 f0Var2 = this.f341470g;
            m2.j(f0Var2.f341404u, "%s process TO_SUSPEND_FROM_BACKGROUND, transfer to onSuspendTimeout directly due to HeadlessPage, appId:%s", "|BackgroundTemporary", f0Var2.f341405v.f70470m);
            this.f341470g.x();
            return true;
        }
        f0 f0Var3 = this.f341470g;
        if (f0Var3.f341406w) {
            if (this.f341469f) {
                e0.a(f0Var3.C, 2);
            }
            f0.s(this.f341470g);
        } else if (this.f341469f) {
            f0Var3.y(f0Var3.f341398o);
        } else {
            f0Var3.y(f0Var3.f341397n);
        }
        return true;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "|BackgroundTemporary";
    }
}
