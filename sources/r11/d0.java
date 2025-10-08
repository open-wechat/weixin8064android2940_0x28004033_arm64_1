package r11;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d0 extends c0 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f341391f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, k0 k0Var) {
        super(f0Var, k0Var);
        this.f341391f = f0Var;
    }

    @Override // r11.c0, r11.j0, gt4.c
    public void a() {
        super.a();
        gt4.j jVar = this.f341391f.f255857e;
        u uVar = u.NONE;
        jVar.removeMessages(11);
        this.f341391f.H.a(this);
    }

    @Override // r11.c0, gt4.c
    public void b() {
        super.b();
        this.f341391f.H.b(this);
    }

    @Override // r11.c0, gt4.c
    public boolean c(Message message) {
        int iOrdinal = u.a(message.what).ordinal();
        if (iOrdinal != 5) {
            f0 f0Var = this.f341391f;
            if (iOrdinal != 7) {
                if (iOrdinal == 18) {
                    if (f0Var.f341406w) {
                        e0.b(f0Var.C, 2);
                        d();
                    } else {
                        f0Var.y(f0Var.f341397n);
                    }
                    return true;
                }
                if (iOrdinal != 22) {
                    return super.c(message);
                }
                if (f0Var.f341406w) {
                    e0.b(f0Var.C, 4);
                    d();
                }
                return true;
            }
            m2.s(f0Var.f255856d, "ignore ON_SUSPEND_TIMEOUT", null);
        }
        return true;
    }

    @Override // r11.c0
    public void d() {
        f0 f0Var = this.f341391f;
        if (f0Var.C.f341393a != 0) {
            return;
        }
        f0Var.y(f0Var.f341397n);
    }

    @Override // r11.c0, gt4.c, gt4.a
    public String getName() {
        return "|StateSuspendKeepAlive";
    }
}
