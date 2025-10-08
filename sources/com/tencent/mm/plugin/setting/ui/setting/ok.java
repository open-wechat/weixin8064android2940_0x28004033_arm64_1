package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class ok implements q35.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSearchAuthUI f151882d;

    public ok(SettingsSearchAuthUI settingsSearchAuthUI) {
        this.f151882d = settingsSearchAuthUI;
    }

    @Override // q35.m
    public boolean G0() {
        SettingsSearchAuthUI settingsSearchAuthUI = this.f151882d;
        Editable text = settingsSearchAuthUI.f151226e.getFtsEditText().getEditText().getText();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "search key down text: %s", text.toString());
        settingsSearchAuthUI.f151229h.setVisibility(8);
        settingsSearchAuthUI.f151226e.getFtsEditText().getEditText().clearFocus();
        settingsSearchAuthUI.hideVKB();
        settingsSearchAuthUI.removeAllOptionMenu();
        if (com.tencent.mm.sdk.platformtools.x8.J0(text)) {
            return true;
        }
        SettingsSearchAuthUI.K6(settingsSearchAuthUI, text.toString().trim());
        return true;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "searchView hasFocus %s", Boolean.valueOf(z16));
        SettingsSearchAuthUI settingsSearchAuthUI = this.f151882d;
        if (z16) {
            settingsSearchAuthUI.showVKB();
        } else {
            settingsSearchAuthUI.hideVKB();
        }
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "clear search text", null);
        int i16 = SettingsSearchAuthUI.A;
        SettingsSearchAuthUI settingsSearchAuthUI = this.f151882d;
        settingsSearchAuthUI.N6();
        SettingsSearchAuthUI.M6(settingsSearchAuthUI);
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "onEditTextChange search totalText %s", str);
        int i16 = SettingsSearchAuthUI.A;
        SettingsSearchAuthUI settingsSearchAuthUI = this.f151882d;
        settingsSearchAuthUI.N6();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SettingsSearchAuthUI.M6(settingsSearchAuthUI);
            return;
        }
        View view = settingsSearchAuthUI.f151227f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showSearchBgView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showSearchBgView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        settingsSearchAuthUI.f151229h.setVisibility(0);
        settingsSearchAuthUI.f151231m.setVisibility(8);
        settingsSearchAuthUI.f151230i.setVisibility(8);
        settingsSearchAuthUI.f151234p.setVisibility(8);
        ((ArrayList) settingsSearchAuthUI.f151232n).clear();
        settingsSearchAuthUI.removeAllOptionMenu();
        String string = settingsSearchAuthUI.getString(R.string.f46521y8);
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(string + " " + str.trim());
        d0Var.b(new ForegroundColorSpan(settingsSearchAuthUI.getResources().getColor(R.color.f35572fp)), string.length(), d0Var.length(), 33);
        settingsSearchAuthUI.f151229h.setText(d0Var);
    }
}
