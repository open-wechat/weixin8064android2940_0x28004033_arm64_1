package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class mg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ og f195993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f195994e;

    public mg(og ogVar, Context context) {
        this.f195993d = ogVar;
        this.f195994e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/ScreenProfileReadyPluginUI$applyClickEvent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        og ogVar = this.f195993d;
        int i16 = ogVar.f196288d;
        Context context = this.f195994e;
        if (i16 == 3) {
            com.tencent.mm.plugin.multitalk.model.e3.sa().f141365q1.removeObserver(ogVar.f196297m);
            androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.multitalk.model.e3.sa().f141365q1;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            j0Var.observe((MMActivity) context, ogVar.f196297m);
        } else if (i16 == 4) {
            Intent intent = new Intent();
            intent.putExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, ogVar.f196286b);
            intent.putExtra("fileExt", ogVar.f196287c);
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).setResult(-1, intent);
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        }
        ie0.a.h(this, "com/tencent/mm/ui/ScreenProfileReadyPluginUI$applyClickEvent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
