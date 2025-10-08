package xp3;

import android.widget.TextView;
import com.tencent.mm.autogen.mmdata.rpt.UserPrivacySettingClientReportStruct;
import com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView;
import nt0.b2;
import ru0.p;
import vn.w0;
import y45.u1;
import yt4.e1;
import yt4.n0;

/* loaded from: classes.dex */
public final class g implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingPermissionView f425857a;

    public g(SettingPermissionView settingPermissionView) {
        this.f425857a = settingPermissionView;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        p pVarD;
        SettingPermissionView settingPermissionView = this.f425857a;
        settingPermissionView.f152133p = z16;
        ((e1) ((n0) bv4.n0.c(n0.class))).ob(settingPermissionView.getPermission(), settingPermissionView.getBusiness(), z16);
        long j16 = z16 ? 104L : 103L;
        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct = new UserPrivacySettingClientReportStruct();
        userPrivacySettingClientReportStruct.f58602d = j16;
        userPrivacySettingClientReportStruct.f58607i = userPrivacySettingClientReportStruct.b("DeviceID", w0.c(), true);
        userPrivacySettingClientReportStruct.f58608j = userPrivacySettingClientReportStruct.b("CurrentPrivacyFullStatus", ((e1) ((n0) bv4.n0.c(n0.class))).ya(), true);
        userPrivacySettingClientReportStruct.k();
        if (b2.X()) {
            if (((e1) ((n0) bv4.n0.c(n0.class))).Ra(settingPermissionView.getPermission(), settingPermissionView.getBusiness()) && z16) {
                if (((o20.g) bv4.n0.c(o20.g.class)) == null || (pVarD = p.d()) == null) {
                    return;
                }
                pVarD.j(settingPermissionView.f152134q, true, false, false);
                return;
            }
        }
        TextView textView = settingPermissionView.f152132o;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = settingPermissionView.f152132o;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }
}
