package ak;

import com.tencent.mm.autogen.events.ExtPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.o8;
import dl.p8;

/* loaded from: classes13.dex */
public class g extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public vk.j f4028d;

    /* renamed from: e, reason: collision with root package name */
    public String f4029e;

    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        vk.j jVar;
        ExtPlayerEvent extPlayerEvent = (ExtPlayerEvent) iEvent;
        boolean zK0 = x8.K0(extPlayerEvent.f51552g.f213747b);
        o8 o8Var = extPlayerEvent.f51552g;
        if (zK0 && o8Var.f213746a == 1) {
            m2.e("MicroMsg.ExtPlayerEventListener", "fileName(%s) is null or nil.", o8Var.f213747b);
        } else {
            int i16 = o8Var.f213746a;
            p8 p8Var = extPlayerEvent.f51553h;
            if (i16 == 1) {
                if (this.f4028d == null) {
                    this.f4028d = new vk.j(a3.f181960a, 0);
                } else if (!o8Var.f213747b.equals(this.f4029e)) {
                    if (this.f4028d.b()) {
                        this.f4028d.g(false);
                    }
                    this.f4029e = o8Var.f213747b;
                } else if (this.f4028d.a()) {
                    this.f4028d.d();
                    p8Var.getClass();
                } else if (this.f4028d.b()) {
                    p8Var.getClass();
                }
                vk.j jVar2 = this.f4028d;
                jVar2.f383675p = o8Var.f213750e;
                jVar2.f383674o = o8Var.f213751f;
                jVar2.f(o8Var.f213747b, o8Var.f213749d, o8Var.f213748c, -1);
                p8Var.getClass();
            } else if (i16 == 2) {
                vk.j jVar3 = this.f4028d;
                if (jVar3 != null) {
                    jVar3.g(false);
                }
            } else if (i16 == 4 && (jVar = this.f4028d) != null && jVar.b()) {
                this.f4028d.c(true);
                p8Var.getClass();
            }
        }
        return true;
    }
}
