package xp3;

import bv4.n0;
import com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import ru0.p;

/* loaded from: classes.dex */
public final class d implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ SettingPermissionView f425854d;

    public d(SettingPermissionView settingPermissionView) {
        this.f425854d = settingPermissionView;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            List list = SettingPermissionView.f152122s;
            m2.s("MicroMsg.SettingPermissionView", "getLocation fail", null);
            return false;
        }
        List list2 = SettingPermissionView.f152122s;
        m2.j("MicroMsg.SettingPermissionView", "getLocation suc", null);
        o20.g gVar = (o20.g) n0.c(o20.g.class);
        if (gVar != null) {
            if (p.d() != null) {
                p.d().k(this);
            }
            SettingPermissionView settingPermissionView = this.f425854d;
            ((ru0.g) ((n20.e) gVar).aa()).b(new o20.h(f17, f16, 11, Integer.valueOf(settingPermissionView.hashCode()), true), settingPermissionView.getOnAddr());
        }
        return false;
    }
}
