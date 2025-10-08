package xp3;

import android.widget.TextView;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView;
import java.util.List;

/* loaded from: classes.dex */
public final class e implements o20.e {

    /* renamed from: a */
    public final /* synthetic */ SettingPermissionView f425855a;

    public e(SettingPermissionView settingPermissionView) {
        this.f425855a = settingPermissionView;
    }

    @Override // o20.e
    public final void onLocationAddr(Addr addr) {
        List list = SettingPermissionView.f152122s;
        addr.toString();
        SettingPermissionView settingPermissionView = this.f425855a;
        boolean z16 = settingPermissionView.f152133p;
        if (!settingPermissionView.f152133p) {
            TextView textView = settingPermissionView.f152132o;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = settingPermissionView.f152132o;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = settingPermissionView.f152132o;
        if (textView3 == null) {
            return;
        }
        textView3.setText(addr.f66774e + ' ' + addr.f66775f);
    }
}
