package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FontSizeChangedEvent;

/* loaded from: classes7.dex */
public class gc implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f151608a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingsFontUI f151609b;

    public gc(SettingsFontUI settingsFontUI, float f16) {
        this.f151609b = settingsFontUI;
        this.f151608a = f16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            js4.d.j(0);
            SettingsFontUI settingsFontUI = this.f151609b;
            if (!is4.a.l(settingsFontUI.getContext())) {
                settingsFontUI.f150993m = settingsFontUI.f150992i;
            }
            if (settingsFontUI.f150992i != this.f151608a) {
                settingsFontUI.f150988e = 1;
            } else {
                settingsFontUI.f150988e = 0;
            }
            hp3.e.d(settingsFontUI.getContext(), settingsFontUI.f150992i, settingsFontUI.f150994n);
            settingsFontUI.f150989f = is4.a.o(settingsFontUI.getContext());
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11609, Integer.valueOf(settingsFontUI.f150988e), Integer.valueOf(settingsFontUI.f150989f), 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFontUI", "choose font size kvReport logID:%d , changeFontSize: %d, curFontSize:%d", 11609, Integer.valueOf(settingsFontUI.f150988e), Integer.valueOf(settingsFontUI.f150989f));
            AppCompatActivity context = settingsFontUI.getContext();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FontSizeService", "fontSizeAfter=" + hp3.e.a(context), null);
            int iB = hp3.e.b(context);
            int iG = js4.e.g();
            int iC = hp3.e.c(iB);
            if (iC != iG) {
                js4.e.k(iC);
                Intent intent = new Intent();
                intent.putExtra("Intro_Need_Clear_Top ", true);
                ((com.tencent.mm.app.p7) hp3.g.b()).d(intent, context);
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("Intro_Need_Clear_Top ", true);
            ((com.tencent.mm.app.p7) hp3.g.b()).r(intent2, context);
            FontSizeChangedEvent fontSizeChangedEvent = new FontSizeChangedEvent();
            fontSizeChangedEvent.f51692g.getClass();
            fontSizeChangedEvent.e();
            ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).getClass();
            com.tencent.mm.xwebutil.r0.b("com.tencent.mm.intent.ACTION_KILL_TOOLS_PROCESS");
        }
    }
}
