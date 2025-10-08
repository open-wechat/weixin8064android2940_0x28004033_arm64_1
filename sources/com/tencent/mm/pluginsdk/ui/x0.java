package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorPreviewUI f181627d;

    public x0(FileSelectorPreviewUI fileSelectorPreviewUI) {
        this.f181627d = fileSelectorPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/FileSelectorPreviewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FileSelectorPreviewUI.f179468n;
        StringBuilder sb6 = new StringBuilder("doSend() called dataList:");
        FileSelectorPreviewUI fileSelectorPreviewUI = this.f181627d;
        sb6.append(fileSelectorPreviewUI.f179472h.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorPreviewUI", sb6.toString(), null);
        if (!x8.L0(fileSelectorPreviewUI.f179472h)) {
            fileSelectorPreviewUI.f179473i.putExtra("RESULT_KEY_ACTION_SEND", true);
            fileSelectorPreviewUI.overridePendingTransition(0, 0);
            fileSelectorPreviewUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/FileSelectorPreviewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
