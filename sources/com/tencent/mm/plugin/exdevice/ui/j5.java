package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class j5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f93984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankChampionInfoView f93985e;

    public j5(ExdeviceRankChampionInfoView exdeviceRankChampionInfoView, Context context) {
        this.f93985e = exdeviceRankChampionInfoView;
        this.f93984d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankChampionInfoView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExdeviceRankChampionInfoView exdeviceRankChampionInfoView = this.f93985e;
        if (x8.K0(exdeviceRankChampionInfoView.f93782f)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ExdeviceRankChampionInfoView", "username is null.", null);
            ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankChampionInfoView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent(this.f93984d, (Class<?>) ExdeviceProfileUI.class);
        intent.putExtra(gl.d4.COL_USERNAME, exdeviceRankChampionInfoView.f93782f);
        Context context = this.f93984d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankChampionInfoView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankChampionInfoView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankChampionInfoView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
