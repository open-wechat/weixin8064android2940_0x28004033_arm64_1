package ak;

import com.tencent.mm.autogen.events.ExtRecordEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import dl.q8;
import dl.r8;

/* loaded from: classes9.dex */
public class j extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public wk.p0 f4036d;

    /* renamed from: e, reason: collision with root package name */
    public String f4037e;

    public j() {
        super(0);
        this.f4037e = "";
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        wk.p0 p0Var;
        ExtRecordEvent extRecordEvent = (ExtRecordEvent) iEvent;
        q8 q8Var = extRecordEvent.f51554g;
        int i16 = q8Var.f213905a;
        r8 r8Var = extRecordEvent.f51555h;
        if (i16 == 1) {
            if (this.f4036d == null) {
                this.f4036d = new wk.p0(a3.f181960a, false);
            }
            r8Var.f213982a = this.f4036d.g(q8Var.f213906b, null);
            this.f4037e = this.f4036d.a();
        } else if (i16 == 2 && (p0Var = this.f4036d) != null) {
            r8Var.f213983b = this.f4037e;
            r8Var.f213982a = p0Var.stop();
            int i17 = q8Var.f213905a;
            this.f4037e = "";
        }
        return true;
    }
}
