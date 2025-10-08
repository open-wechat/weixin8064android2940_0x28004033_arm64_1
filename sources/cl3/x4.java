package cl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerSportUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSportUI f25008d;

    public x4(RepairerSportUI repairerSportUI) {
        this.f25008d = repairerSportUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerSportUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://fm.m.tencent.com/an:mhr/sports/");
        oq4.l.j(this.f25008d, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerSportUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
