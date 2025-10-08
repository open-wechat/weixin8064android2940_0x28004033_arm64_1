package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.MMWizardActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f87089d;

    public b(e eVar) {
        this.f87089d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakChatBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ng1.a.h().k().f311128q;
        e eVar = this.f87089d;
        eVar.f87097m = i16;
        int i17 = eVar.f87097m;
        if (2 == i17 || 3 == i17 || 5 == i17 || 6 == i17) {
            int i18 = ng1.a.h().k().f311128q;
            int i19 = eVar.f87098n;
            eVar.getClass();
            WeakReference weakReference = eVar.f438412g;
            Intent intent = new Intent((Context) weakReference.get(), (Class<?>) BakOperatingUI.class);
            intent.putExtra("from_bak_banner", true);
            MMWizardActivity.O6((Context) weakReference.get(), intent);
            ie0.a.h(this, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakChatBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (4 != i17) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakChatBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i26 = ng1.a.h().k().f311128q;
        int i27 = eVar.f87098n;
        eVar.getClass();
        WeakReference weakReference2 = eVar.f438412g;
        Intent intent2 = new Intent((Context) weakReference2.get(), (Class<?>) BakFinishUI.class);
        intent2.putExtra("cmd", 1);
        MMWizardActivity.O6((Context) weakReference2.get(), intent2);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakChatBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
