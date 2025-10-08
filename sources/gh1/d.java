package gh1;

import com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService;
import tt.d0;
import tt.f0;
import tt.h0;
import tt.y;
import ut.o1;

/* loaded from: classes7.dex */
public final class d implements y {

    /* renamed from: a */
    public final /* synthetic */ RoamForegroundService f247112a;

    public d(RoamForegroundService roamForegroundService) {
        this.f247112a = roamForegroundService;
    }

    @Override // tt.y
    public void a(d0 d0Var) {
        RoamForegroundService roamForegroundService = this.f247112a;
        if (d0Var != null) {
            if (d0Var.f366882c != f0.f366889f) {
                String str = d0Var.f366883d;
                if (!(str.length() == 0)) {
                    if (d0Var.f366881b == h0.f366901f) {
                        return;
                    }
                    if (((o1) RoamForegroundService.f87300i).f375512f) {
                        roamForegroundService.b(str);
                        return;
                    }
                    if (d0Var.f366885f.length() == 0) {
                        roamForegroundService.b(str + ' ' + d0Var.f366884e + '%');
                        return;
                    }
                    roamForegroundService.b(str + ' ' + d0Var.f366884e + "%, " + d0Var.f366885f);
                    return;
                }
            }
        }
        roamForegroundService.b("");
    }
}
