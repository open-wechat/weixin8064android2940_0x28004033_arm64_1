package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class k4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f163149d;

    public k4(l4 l4Var) {
        this.f163149d = l4Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        l4 l4Var = this.f163149d;
        if (itemId == 0) {
            Intent intent = new Intent(l4Var.f163160d, (Class<?>) TeenModePrivatePwdUI.class);
            intent.putExtra("intent_process", 1);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
            Intent intent2 = new Intent(l4Var.f163160d, (Class<?>) TeenModePrivatePwdUI.class);
            intent2.putExtra("intent_process", 2);
            intent2.putExtra("WizardRootClass", "com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeMain");
            MMWizardActivity.P6(l4Var.f163160d, intent, intent2);
            return;
        }
        if (itemId == 1) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(l4Var.f163160d.getContext());
            r1Var.t(l4Var.f163160d.getString(R.string.jt6));
            r1Var.g(l4Var.f163160d.getString(R.string.f49098jt4));
            r1Var.m(R.string.jt5);
            r1Var.k(l4Var.f163160d.getContext().getResources().getColor(R.color.f36314a31));
            r1Var.b(new j4(this));
            r1Var.o();
            return;
        }
        if (itemId != 2) {
            return;
        }
        Intent intent3 = new Intent(l4Var.f163160d.getContext(), (Class<?>) TeenModePrivatePwdUI.class);
        intent3.putExtra("intent_process", 3);
        intent3.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        SettingsTeenModeMain settingsTeenModeMain = l4Var.f163160d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent3);
        Collections.reverse(arrayList);
        ie0.a.d(settingsTeenModeMain, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$27$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsTeenModeMain.startActivity((Intent) arrayList.get(0));
        ie0.a.f(settingsTeenModeMain, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$27$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ((m44.t1) bv4.n0.c(m44.t1.class)).m(18);
    }
}
