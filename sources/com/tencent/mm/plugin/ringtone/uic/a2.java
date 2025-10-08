package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;
import java.util.Map;
import r53.i3;
import wq4.pw2;

/* loaded from: classes.dex */
public final class a2 extends UIComponent {

    /* renamed from: d */
    public long f149006d;

    /* renamed from: e */
    public final HashMap f149007e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149006d = nt0.w1.j();
        this.f149007e = new HashMap();
    }

    public final void B3() {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(this.f149006d));
        HashMap map = this.f149007e;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = iIntValue;
            pw2Var.f407715e = iIntValue2;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        }
        map.clear();
    }

    public final void C3(boolean z16, long j16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtonePrivacyUIC", "switchChange isOpen:" + z16 + ", itemValue:" + j16 + ", functionId:" + i16, null);
        this.f149006d = z16 ? (~j16) & this.f149006d : j16 | this.f149006d;
        this.f149007e.put(Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 2));
    }
}
