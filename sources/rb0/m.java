package rb0;

import com.tencent.mm.autogen.events.LiteAppPackageUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.ui;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes6.dex */
public final class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LiteAppPackageUpdateEvent event = (LiteAppPackageUpdateEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ui uiVar = event.f51817g;
        if (uiVar != null) {
            t tVar = t.f343909a;
            boolean z16 = uiVar.f214252a;
            String str = uiVar.f214253b;
            if (str == null) {
                str = "";
            }
            String str2 = uiVar.f214255d;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = uiVar.f214254c;
            String str4 = str3 != null ? str3 : "";
            if (str.compareTo("wxalite3315c0ca15ac6d9bb2ba2a4d8feb0e5a@pay") == 0 && z16) {
                if (!(str4.length() == 0) && str2.compareTo(t.f343915g) > 0) {
                    kotlinx.coroutines.l.d(y0.a(p1.f293216c), null, null, new q(str4, str2, null), 3, null);
                }
            }
        }
        return false;
    }
}
