package qd5;

import com.tencent.rtmp.TXLiveConstants;
import java.security.Signature;

/* loaded from: classes15.dex */
public class x extends ed5.c {

    /* renamed from: a, reason: collision with root package name */
    public final Signature f335796a;

    /* renamed from: b, reason: collision with root package name */
    public long f335797b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f335798c;

    public x(y yVar, Signature signature, o oVar) {
        this.f335798c = yVar;
        this.f335796a = null;
        this.f335796a = signature;
    }

    @Override // ed5.c
    public void a() {
        gd5.h.c("Soter.TaskAuthentication", "soter: called onAuthenticationCancelled", new Object[0]);
        y yVar = this.f335798c;
        if (yVar.f335807k) {
            gd5.h.e("Soter.TaskAuthentication", "soter: during ignore cancel period", new Object[0]);
            return;
        }
        n.a().b(new w(this));
        yVar.b(new ld5.a(TXLiveConstants.PUSH_EVT_ROOM_USERLIST, "user cancelled authentication"));
        yVar.getClass();
    }

    @Override // ed5.c
    public void b(int i16, CharSequence charSequence) {
        gd5.h.b("Soter.TaskAuthentication", "soter: on authentication fatal error: %d, %s", Integer.valueOf(i16), charSequence);
        y yVar = this.f335798c;
        if (i16 != 10308) {
            n.a().b(new r(this, i16, charSequence));
            yVar.b(new ld5.a(1016, charSequence != null ? charSequence.toString() : "unknown error"));
        } else {
            yVar.b(new ld5.a(TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER, charSequence != null ? charSequence.toString() : "unknown error"));
        }
        yVar.getClass();
        gd5.i.a(401, "on authentication fatal error: " + i16 + " " + ((Object) charSequence));
    }

    @Override // ed5.c
    public void c() {
        gd5.h.f("Soter.TaskAuthentication", "soter: authentication failed once", new Object[0]);
        n.a().b(new v(this));
        this.f335798c.getClass();
    }

    @Override // ed5.c
    public void d(int i16, CharSequence charSequence) {
        gd5.h.f("Soter.TaskAuthentication", "soter: on authentication help. you do not need to cancel the authentication: %d, %s", Integer.valueOf(i16), charSequence);
        n.a().b(new s(this, i16, charSequence));
    }

    @Override // ed5.c
    public void e(ed5.d dVar) {
        gd5.h.c("Soter.TaskAuthentication", "soter: authentication succeed. start sign and upload upload signature", new Object[0]);
        n.a().c(new t(this));
        n.a().b(new u(this));
        this.f335798c.getClass();
    }
}
