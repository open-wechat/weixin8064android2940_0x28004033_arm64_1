package fu;

import bv4.n0;
import com.tencent.mm.autogen.events.CheckHotPatchAlertEvent;
import com.tencent.mm.autogen.events.CheckTinkerUpdateEvent;
import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.o2;
import rg0.j1;
import tq4.lf;

/* loaded from: classes9.dex */
public class y extends com.tencent.mm.sdk.event.n {
    public y() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (!j1.a()) {
            return false;
        }
        if (!(iEvent instanceof CheckHotPatchAlertEvent)) {
            if (iEvent instanceof DynamicConfigUpdatedEvent) {
                ((hy2.a0) n0.c(hy2.a0.class)).getClass();
                ky2.z.b(a3.f181960a);
                kg5.b.e().c(a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).getInt("check_tinker_update_interval", 12));
                return false;
            }
            if (iEvent instanceof CheckTinkerUpdateEvent) {
                ((hy2.a0) n0.c(hy2.a0.class)).getClass();
                ((CheckTinkerUpdateEvent) iEvent).f51403g.getClass();
                j1.d().g(new iy2.e("", "", null, false));
            }
            return false;
        }
        hy2.a0 a0Var = (hy2.a0) n0.c(hy2.a0.class);
        CheckHotPatchAlertEvent checkHotPatchAlertEvent = (CheckHotPatchAlertEvent) iEvent;
        if (a0Var.f265620d) {
            String string = a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).getString("tinker_patch_msg_key", "");
            String string2 = a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).getString("tinker_patch_version_key", "");
            m2.j("Tinker.SubCoreHotpatch", "v1:%s, v2:%s, wording:%s", String.format("0x%08X", Integer.valueOf(lf.f366626g)), string2, string);
            if (!x8.K0(string) && String.format("0x%08X", Integer.valueOf(lf.f366626g)).equalsIgnoreCase(string2)) {
                o2 o2Var = checkHotPatchAlertEvent.f51396g;
                o2Var.f213737a = true;
                o2Var.f213738b = string;
                hy2.a.b(2);
                a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).edit().putString("tinker_patch_version_key", "").apply();
                a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).edit().putString("tinker_patch_msg_key", "").apply();
            }
            a0Var.f265620d = false;
        }
        return false;
    }
}
